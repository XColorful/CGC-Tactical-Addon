package dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.config.GrenadeConfig;
import dev.xcolorful.cgctactical.core.developer.PlannedRefactor;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._ExplodeData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.ThrowableProjectileImpactManager;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

public class ExplodeImpactManager extends ThrowableProjectileImpactManager {
    public static final ExplodeImpactManager INSTANCE = new ExplodeImpactManager();

    /**
     * TODO 待移到pojo
     */
    private static final int TRIGGER_ON_EXPLODE_LIFETIME_TICKS = 3;

    protected ExplodeImpactManager() {
    }

    @NeedHumanReview(comments = "投掷物碰撞爆炸逻辑待定")
    @PureAiGenerated(comments = "对应 LRTactical GrenadeEntity#hurt 的 trigger_on_explode")
    @Override
    public boolean onVanillaHurt(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile,
                                 DamageSource damageSource, float amount) {
//        if (throwableProjectile.level().isClientSide()) return false; // 默认调用方处理好这个问题，hurt本身就等于1.21.4的hurtServer，客户端模拟行为的方法会专门筛client
        if (
                // 投掷物本身已经被清了
                throwableProjectile.isRemoved()
                // 没撞上爆炸物
                || !damageSource.is(DamageTypeTags.IS_EXPLOSION) && PlannedRefactor.THROWABLE_EARLY_EXPLODE
        ) return false;

        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return false;
        @Nullable _ExplodeData explodeData = indexInstance.getThrowableData().getExplodeData();
        if (explodeData == null || !explodeData.isTriggerOnExplode()) return false;

        iThrowableProjectile.setLifetimeTicks(throwableProjectile, TRIGGER_ON_EXPLODE_LIFETIME_TICKS);
        return true;
    }

    @Override
    public void releaseImpact(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return;

        @Nullable _ExplodeData explodeData = indexInstance.getThrowableData().getExplodeData();
        if (explodeData == null) return;

        this.explode(throwableProjectile, explodeData);
    }

    private void explode(Entity throwableProjectile, _ExplodeData explodeData) {
        if (throwableProjectile.level().isClientSide()) return;

        Explosion.BlockInteraction blockInteraction = explodeData.getEnableWorldDestruction()
                && GrenadeConfig.GRENADE_EXPLOSION_BLOCK_DAMAGE.get()
                ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.KEEP;

        CustomExplosion explosion = new CustomExplosion(throwableProjectile.level(), throwableProjectile,
                explodeData.getExplodeDamage(), explodeData.getExplodeScale(), blockInteraction);
        explosion.setScreenShakeAmplitude(explodeData.getScreenShakeAmplitude());
        explosion.setScreenShakeTime(explodeData.getScreenShakeTime());
        explosion.setDestroyMultiplier(explodeData.getDestroyMultiplier());

        if (onExplosionStart(throwableProjectile.level(), explosion)) {
            return;
        }
        explosion.explode();
        explosion.finalizeExplosion(true);

        if (throwableProjectile.level() instanceof ServerLevel serverLevel) {
            double x = throwableProjectile.getX();
            double y = throwableProjectile.getY();
            double z = throwableProjectile.getZ();
            serverLevel.sendParticles(ParticleTypes.FLASH, x, y + 0.5, z, 50, 0.2, 0.2, 0.2, 20);
            serverLevel.sendParticles(ParticleTypes.EXPLOSION_EMITTER, x, y + 1, z, 5, 0.7, 0.7, 0.7, 1);
        }
    }

    @ApiStatus.Internal
    public static boolean onExplosionStart(Level level, Explosion explosion) {
        // mixin注入点
        return false;
    }
}
