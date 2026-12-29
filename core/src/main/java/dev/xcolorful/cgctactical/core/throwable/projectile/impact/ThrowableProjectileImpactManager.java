package dev.xcolorful.cgctactical.core.throwable.projectile.impact;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.impact.IThrowableProjectileImpactManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsRuntime;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import dev.xcolorful.cgctactical.core.init.registry.ModSounds;
import dev.xcolorful.cgctactical.core.resource.data.data.ThrowableData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.cloud.CloudImpactManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.ExplodeImpactManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.stun.StunImpactManager;
import dev.xcolorful.customgun.core.util.EntityUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@NeedHumanReview(comments = "这类先就这样晾着，代码不好读")
@PureAiGenerated(comments = "bounce提取到rumtime api、作为ThrowableProjectileImpactManager protected方法，待定")
public class ThrowableProjectileImpactManager implements IThrowableProjectileImpactManager {
    public static final ThrowableProjectileImpactManager INSTANCE = new ThrowableProjectileImpactManager();

    protected ThrowableProjectileImpactManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProjectileImpactManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProjectileImpactRuntime--------

    @Override
    public void preImpactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                              IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        if (tickContext.logicalSide.isClient()) return;
        // ----仅逻辑服务端执行----

        // 引信耗尽 -> 触发具体效果
        if (iThrowableProjectile.getLifetimeTicks(throwableProjectile) <= 1) {
            this.releaseImpact(iThrowableProjectile, throwableProjectile);
            iThrowableProjectile.impactEffect(tickContext, iThrowableProjectile, throwableProjectile);
            throwableProjectile.discard();
        }
    }

    @Override
    public void impactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                           IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        // Entity impact
        List<IThrowableProjectilePhysicsRuntime.EntityHitResult> entityHitResults = tickContext.entityHitResults;
        if (tickContext.logicalSide.isServer()) {
            // ----仅逻辑服务端执行----
            if (entityHitResults != null && !entityHitResults.isEmpty()) {
                @Nullable Entity owner = throwableProjectile instanceof Projectile projectile ? projectile.getOwner() : null;
                for (IThrowableProjectilePhysicsRuntime.EntityHitResult entityHitResult : entityHitResults) {
                    Entity entity = entityHitResult.entity();
                    if (entity == owner || entity == throwableProjectile.getVehicle()) continue;
                    if (throwableProjectile.getDeltaMovement().length() > 0.1) {
                        EntityUtils.hurt(entity,
                                throwableProjectile.damageSources().thrown(throwableProjectile, owner),
                                iThrowableProjectile.getHitDamage(throwableProjectile));
                    }
                }
            }
        }

        // Block impact
        BlockHitResult blockHitResult = tickContext.blockHitResult;
        if (blockHitResult != null && blockHitResult.getType() != HitResult.Type.MISS) {
            boolean brokeOnGround = iThrowableProjectile.getBrokeOnGround(throwableProjectile)
                    /*
                    只砸方块上表面
                    目前燃烧瓶没有砸到侧面就立即往下判定火的地面点，让自由落体砸地
                     */
                    && blockHitResult.getDirection() == Direction.UP;
            if (!iThrowableProjectile.getShouldBounce(throwableProjectile) || brokeOnGround) {
                // 落地 -> 触发具体效果
                throwableProjectile.setDeltaMovement(Vec3.ZERO);
                if (tickContext.logicalSide.isServer()) {
                    // ----仅逻辑服务端执行----
                    throwableProjectile.setPos(blockHitResult.getLocation());
                    this.releaseImpact(iThrowableProjectile, throwableProjectile);
                    iThrowableProjectile.impactEffect(tickContext, iThrowableProjectile, throwableProjectile);
                }
                throwableProjectile.discard();
                return;
            }

            // 弹跳
            this.bounce(tickContext, throwableProjectile, blockHitResult, iThrowableProjectile);
        }
    }

    @Override
    public boolean onVanillaHurt(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile,
                                 DamageSource damageSource, float amount) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return false;

        ThrowableData throwableData = indexInstance.getThrowableData();
        if (throwableData.getExplodeData() != null) {
            return ExplodeImpactManager.INSTANCE.onVanillaHurt(iThrowableProjectile, throwableProjectile, damageSource, amount);
        }
        return false;
    }

    @Override
    public void releaseImpact(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return;

        // TODO 等 CGC manager_group 确定了个统一的方式再考虑下面这个写法要不要去掉
        // 默认组由基类按投掷物数据类型手动分派到各效果子管理器
        ThrowableData throwableData = indexInstance.getThrowableData();
        if (throwableData.getExplodeData() != null) {
            ExplodeImpactManager.INSTANCE.releaseImpact(iThrowableProjectile, throwableProjectile);
        } else if (throwableData.getCloudData() != null) {
            CloudImpactManager.INSTANCE.releaseImpact(iThrowableProjectile, throwableProjectile);
        } else if (throwableData.getStunData() != null) {
            StunImpactManager.INSTANCE.releaseImpact(iThrowableProjectile, throwableProjectile);
        }
        // 无上述数据 -> 烟雾行为（tick 40 释放粒子与音效），无需在此触发
    }

    protected void bounce(IThrowableProjectileProcessRuntime.TickContext tickContext,
                          Entity throwableProjectile, BlockHitResult blockHitResult,
                          IThrowableProjectile iThrowableProjectile) {
        Direction direction = blockHitResult.getDirection();
        Vec3 hit = blockHitResult.getLocation();
        Vec3 originalMovement = tickContext.deltaMovement;
        Vec3 reflected = bounceVector(direction, originalMovement, iThrowableProjectile, throwableProjectile);
        Vec3 restMovement = tickContext.startPos.add(originalMovement).subtract(hit);
        Vec3 reflectedRest = bounceVector(direction, restMovement, iThrowableProjectile, throwableProjectile);

        tickContext.deltaMovement = reflected;
        tickContext.endPos = hit.add(reflectedRest);

        if (tickContext.logicalSide.isServer()) {
            // ----仅逻辑服务端执行----
            Level level = throwableProjectile.level();
            BlockPos resultPos = blockHitResult.getBlockPos();
            BlockState state = level.getBlockState(resultPos);
            double speed = throwableProjectile.getDeltaMovement().length();
            if (speed > 0.1) {
                var event =
                        // [1.20.1, 26.4)
                        state.getSoundType().getStepSound();
                        // [26.4, )
//                        state.getSounds(level, resultPos, null).stepSound().orElse(null);
                Vec3 hitPos = blockHitResult.getLocation();

                // TODO 未来可能要统一提取play sound方式
                if (event != null) {
                level.playSound(null, hitPos.x, hitPos.y, hitPos.z,
                        event, SoundSource.AMBIENT, 2.0F, 1.0F);
                }
                level.playSound(null, hitPos.x, hitPos.y, hitPos.z,
                        ModSounds.GRENADE_BOUNCE.get(), SoundSource.AMBIENT, 2.0F, 1.0F);
            }
            if (throwableProjectile instanceof Projectile projectile) {
                state.onProjectileHit(level, state, blockHitResult, projectile);
            }
        }
    }

    private static Vec3 bounceVector(Direction direction, Vec3 movement,
                                     IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        double factor = iThrowableProjectile.getBounceFactor(throwableProjectile);
        float gravity = iThrowableProjectile.getGravity(throwableProjectile);
        return switch (direction.getAxis()) {
            case X -> movement.multiply(-factor / 1.5, factor, factor);
            case Y -> {
                Vec3 newVec = movement.multiply(factor, -factor / 2.5, factor);
                if (newVec.y() < gravity) {
                    newVec = newVec.multiply(1, 0, 1);
                }
                yield newVec;
            }
            case Z -> movement.multiply(factor, factor, -factor / 1.5);
        };
    }
}
