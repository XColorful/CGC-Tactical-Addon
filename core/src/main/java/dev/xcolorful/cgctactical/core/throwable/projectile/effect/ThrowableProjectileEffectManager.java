package dev.xcolorful.cgctactical.core.throwable.projectile.effect;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.item.tactical.TacticalCategory;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.effect.IThrowableProjectileEffectManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import dev.xcolorful.cgctactical.core.init.registry.ModParticles;
import dev.xcolorful.cgctactical.core.network.message.resource.S2CMessageResourceSound;
import dev.xcolorful.cgctactical.core.resource.data.data.ThrowableData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._EntityData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.cgctactical.core.util.SendUtils;
import net.minecraft.commands.arguments.ParticleArgument;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

@NeedHumanReview
@PureAiGenerated
public class ThrowableProjectileEffectManager implements IThrowableProjectileEffectManager {
    public static final ThrowableProjectileEffectManager INSTANCE = new ThrowableProjectileEffectManager();

    private static final int SMOKE_RELEASE_TICK = 40;
    private static final int SMOKE_PARTICLE_COUNT = 16;
    private static final String SOUND_KEY_DEATH = "death";
    private static final String SOUND_KEY_RELEASE = "release";
    private static final float SOUND_VOLUME = 16.0F;
    private static final float SOUND_PITCH = 1.0F;

    protected ThrowableProjectileEffectManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProjectileEffectManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProjectileEffectRuntime--------

    @Override
    public void impactEffect(IThrowableProjectileProcessRuntime.TickContext tickContext,
                             IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        if (tickContext.logicalSide.isClient()) return;
        // ----仅逻辑服务端执行----

        this.playThrowableSound(iThrowableProjectile, throwableProjectile, SOUND_KEY_DEATH);
    }

    @Override
    public void moveEffect(IThrowableProjectileProcessRuntime.TickContext tickContext,
                           IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return;

        ThrowableData throwableData = indexInstance.getThrowableData();
        boolean smokeType = (
                // 无 explode / cloud / stun 数据时按烟雾行为处理
                throwableData.getExplodeData() == null
                && throwableData.getCloudData() == null
                && throwableData.getStunData() == null
        );

        if (tickContext.logicalSide.isServer()) {
            // ----仅逻辑服务端执行----

            if (smokeType && throwableProjectile.tickCount == SMOKE_RELEASE_TICK) {
                this.playThrowableSound(iThrowableProjectile, throwableProjectile, SOUND_KEY_RELEASE);
            }
            return;
        }
        // ----仅逻辑客户端执行----

        this.spawnTailParticle(throwableProjectile, throwableData.getEntityData());
        if (smokeType && throwableProjectile.tickCount >= SMOKE_RELEASE_TICK) {
            this.spawnSmokeParticles(throwableProjectile);
        }
    }

    // --------粒子--------

    private void spawnTailParticle(Entity throwableProjectile, _EntityData entityData) {
        @Nullable var tailParticlesLocation = entityData.getTailParticlesLocation();
        if (tailParticlesLocation == null) return;
        // null 表示不生成尾迹粒子

        @Nullable ParticleOptions tailParticle = toParticleOptions(tailParticlesLocation);
        if (tailParticle == null) tailParticle = ParticleTypes.SMOKE;

        throwableProjectile.level().addParticle(tailParticle, true,
                throwableProjectile.getX(), throwableProjectile.getY() + 0.35D, throwableProjectile.getZ(),
                0.0D, 0.01D, 0.0D);
    }

    private void spawnSmokeParticles(Entity throwableProjectile) {
        double x = throwableProjectile.getX();
        double y = throwableProjectile.getY();
        double z = throwableProjectile.getZ();
        RandomSource random = throwableProjectile.level().getRandom();
        for (int i = 0; i < SMOKE_PARTICLE_COUNT; i++) {
            double offsetX = random.triangle(0, 5.5);
            double offsetY = random.triangle(0, 4.5);
            double offsetZ = random.triangle(0, 5.5);
            throwableProjectile.level().addParticle(ModParticles.SMOKE_CLOUD.get(),
                    /*
                    已经 overrideLimiter
                    不带这个参数就不用移植 addAlwaysVisibleParticle
                     */
//                    true,
                    x + offsetX, y + offsetY, z + offsetZ,
                    0.0D, 0.0D, 0.0D);
        }
    }

    protected static @Nullable ParticleOptions toParticleOptions(@Nullable ResourceLocation location) {
        if (location == null) return null;
        try {
            return ParticleArgument.readParticle(new StringReader(location.toString()), BuiltInRegistries.PARTICLE_TYPE.asLookup());
        } catch (CommandSyntaxException e) {
            CgcTactical.LOGGER.debug("ThrowableProjectileEffectManager: ParticleArgument.readParticle({}) failed", location, e);
            return null;
        }
    }

    // --------音效--------

    private void playThrowableSound(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile, String sound) {
        var throwableDisplayLocation = iThrowableProjectile.getThrowableDisplayLocation(throwableProjectile);
        SendUtils.sendMessageToNearbyPlayers(throwableProjectile, new S2CMessageResourceSound(
                TacticalCategory.THROWABLE,
                throwableDisplayLocation,
                sound,
                throwableProjectile.position(),
                SOUND_VOLUME,
                SOUND_PITCH));
    }
}
