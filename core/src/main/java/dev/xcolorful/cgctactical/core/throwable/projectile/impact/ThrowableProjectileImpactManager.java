package dev.xcolorful.cgctactical.core.throwable.projectile.impact;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.impact.IThrowableProjectileImpactManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsRuntime;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import dev.xcolorful.cgctactical.core.config.GrenadeConfig;
import dev.xcolorful.cgctactical.core.entity.throwable.SpEffectCloudEntity;
import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import dev.xcolorful.cgctactical.core.init.registry.ModEffects;
import dev.xcolorful.cgctactical.core.init.registry.ModSounds;
import dev.xcolorful.cgctactical.core.network.message.world.S2CMessageSplashParticle;
import dev.xcolorful.cgctactical.core.resource.data.data.ThrowableData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._CloudData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._ExplodeData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._StunData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable.cloud._EffectData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable.stun._BlindData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.cgctactical.core.util.CustomExplosion;
import dev.xcolorful.cgctactical.core.util.SendUtils;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.util.RayTraceUtils;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

@NeedHumanReview(todo = {"Entity#hurt改用EntityUtils",
        "2. triggerEffect提到API，各个效果拆到子目录下manager"},
        comments = {"2. 都继承ThrowableProjectileImpactManager，只重载方法",
                "getOwner这种纯语法提取应为private+下划线开头，放在类最下面"})
@PureAiGenerated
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
            this.triggerEffect(iThrowableProjectile, throwableProjectile);
            throwableProjectile.discard();
        }
    }

    @Override
    public void impactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                           IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        if (tickContext.logicalSide.isClient()) return;
        // ----仅逻辑服务端执行----

        // Entity impact
        List<IThrowableProjectilePhysicsRuntime.EntityHitResult> entityHitResults = tickContext.entityHitResults;
        if (entityHitResults != null && !entityHitResults.isEmpty()) {
            for (IThrowableProjectilePhysicsRuntime.EntityHitResult entityHitResult : entityHitResults) {
                Entity entity = entityHitResult.entity();
                if (entity instanceof LivingEntity livingEntity
                        && throwableProjectile.getDeltaMovement().length() > 0.1) {
                    livingEntity.hurt(
                            throwableProjectile.damageSources().thrown(throwableProjectile,
                                    throwableProjectile instanceof Projectile projectile ? projectile.getOwner() : null),
                            iThrowableProjectile.getHitDamage(throwableProjectile));
                }
            }
        }

        // Block impact
        BlockHitResult blockHitResult = tickContext.blockHitResult;
        if (blockHitResult != null && blockHitResult.getType() != HitResult.Type.MISS) {
            boolean brokeOnGround = iThrowableProjectile.getBrokeOnGround(throwableProjectile)
                    && blockHitResult.getDirection() == Direction.UP;
            if (!iThrowableProjectile.getShouldBounce(throwableProjectile) || brokeOnGround) {
                // 落地 -> 触发具体效果
                throwableProjectile.setDeltaMovement(Vec3.ZERO);
                this.triggerEffect(iThrowableProjectile, throwableProjectile);
                throwableProjectile.discard();
                return;
            }

            // 弹跳
            this.bounce(throwableProjectile, blockHitResult, iThrowableProjectile);
        }
    }

    protected void bounce(Entity throwableProjectile, BlockHitResult blockHitResult,
                          IThrowableProjectile iThrowableProjectile) {
        double factor = iThrowableProjectile.getBounceFactor(throwableProjectile);
        float gravity = iThrowableProjectile.getGravity(throwableProjectile);
        Direction direction = blockHitResult.getDirection();
        Vec3 deltaMovement = throwableProjectile.getDeltaMovement();
        Vec3 reflected = switch (direction.getAxis()) {
            case X -> deltaMovement.multiply(-factor / 1.5, factor, factor);
            case Y -> {
                Vec3 newVec = deltaMovement.multiply(factor, -factor / 2.5, factor);
                if (newVec.y() < gravity) {
                    newVec = newVec.multiply(1, 0, 1);
                }
                yield newVec;
            }
            case Z -> deltaMovement.multiply(factor, factor, -factor / 1.5);
        };
        throwableProjectile.setDeltaMovement(reflected);

        double speed = throwableProjectile.getDeltaMovement().length();
        if (speed > 0.1) {
            Level level = throwableProjectile.level();
            Vec3 hitPos = blockHitResult.getLocation();
            level.playSound(null, hitPos.x, hitPos.y, hitPos.z,
                    level.getBlockState(blockHitResult.getBlockPos()).getSoundType().getStepSound(),
                    SoundSource.AMBIENT, 2.0F, 1.0F);
            level.playSound(null, hitPos.x, hitPos.y, hitPos.z,
                    ModSounds.GRENADE_BOUNCE.get(), SoundSource.AMBIENT, 2.0F, 1.0F);
        }
    }

    /**
     * 生命周期结束或落地时触发具体效果，由 {@code manager_group} 选中的子管理器实现
     */
    protected void triggerEffect(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return;

        ThrowableData throwableData = indexInstance.getThrowableData();
        @Nullable _ExplodeData explodeData = throwableData.getExplodeData();
        @Nullable _CloudData cloudData = throwableData.getCloudData();
        @Nullable _StunData stunData = throwableData.getStunData();

        if (explodeData != null) {
            this.explode(throwableProjectile, explodeData);
        } else if (cloudData != null) {
            this.cloud(throwableProjectile, cloudData);
        } else if (stunData != null) {
            this.stun(throwableProjectile, stunData);
        }
        // 无上述数据 -> 烟雾行为（tick 40 释放粒子与音效），无需在此触发
    }

    // --------explode--------

    protected void explode(Entity throwableProjectile, _ExplodeData explodeData) {
        if (throwableProjectile.level().isClientSide()) return;

        Explosion.BlockInteraction blockInteraction = explodeData.getEnableWorldDestruction()
                && GrenadeConfig.GRENADE_EXPLOSION_BLOCK_DAMAGE.get()
                ? Explosion.BlockInteraction.DESTROY : Explosion.BlockInteraction.KEEP;

        CustomExplosion explosion = new CustomExplosion(throwableProjectile.level(), throwableProjectile,
                explodeData.getExplodeDamage(), explodeData.getExplodeScale(), blockInteraction);
        explosion.setScreenShakeAmplitude(explodeData.getScreenShakeAmplitude());
        explosion.setScreenShakeTime(explodeData.getScreenShakeTime());
        explosion.setDestroyMultiplier(explodeData.getDestroyMultiplier());

        if (ForgeEventFactory.onExplosionStart(throwableProjectile.level(), explosion)) {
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

    // --------cloud--------

    protected void cloud(Entity throwableProjectile, _CloudData cloudData) {
        if (throwableProjectile.level().isClientSide()) return;

        if (cloudData.isAreaCloud()) {
            this.spawnEffectCloud(throwableProjectile, cloudData);
        } else {
            this.applySplash(throwableProjectile, cloudData);
        }
    }

    protected void spawnEffectCloud(Entity throwableProjectile, _CloudData cloudData) {
        SpEffectCloudEntity cloud = new SpEffectCloudEntity(throwableProjectile.level(),
                throwableProjectile.getX(), throwableProjectile.getY(), throwableProjectile.getZ());
        cloud.setRadius(cloudData.getRadius());
        cloud.setRadiusPerTick(cloudData.getRadiusPerTick());
        cloud.setDuration(cloudData.getDuration());
        cloud.setWaitTime(cloudData.getWaitTime());
        @Nullable ParticleOptions particle = toParticleOptions(cloudData.getParticlesLocation());
        if (particle != null) cloud.setParticle(particle);
        cloud.setIgnite(cloudData.isIgnite());
        cloud.setIgniteTime(cloudData.getIgniteTime());
        cloud.setExtinguishBySmoke(cloudData.isExtinguishBySmoke());
        for (_EffectData effect : cloudData.getEffects()) {
            @Nullable MobEffectInstance instance = toMobEffectInstance(effect);
            if (instance != null) cloud.addEffect(instance);
        }
        @Nullable Entity owner = getOwner(throwableProjectile);
        if (owner instanceof LivingEntity livingEntity) {
            cloud.setOwner(livingEntity);
        }
        throwableProjectile.level().addFreshEntity(cloud);
    }

    protected void applySplash(Entity throwableProjectile, _CloudData cloudData) {
        List<LivingEntity> entities = throwableProjectile.level().getEntitiesOfClass(LivingEntity.class,
                throwableProjectile.getBoundingBox().inflate(cloudData.getRadius(), 2.0, cloudData.getRadius()));
        if (!entities.isEmpty()) {
            @Nullable Entity owner = getOwner(throwableProjectile);
            Entity source = owner != null ? owner : throwableProjectile;
            for (LivingEntity entity : entities) {
                if (!entity.isAffectedByPotions()) continue;
                double distanceSqr = throwableProjectile.distanceToSqr(entity);
                if (distanceSqr < 16.0) {
                    double d = 1.0 - Math.sqrt(distanceSqr) / cloudData.getRadius();
                    this.applySplashEffects(throwableProjectile, entity, d, source, cloudData);
                }
            }
        }

        int color = net.minecraft.world.item.alchemy.PotionUtils.getColor(toMobEffectInstances(cloudData));
        SendUtils.sendMessageToNearbyPlayers(throwableProjectile,
                new S2CMessageSplashParticle(throwableProjectile.blockPosition(), color));
    }

    protected void applySplashEffects(Entity throwableProjectile, LivingEntity entity, double d, Entity source, _CloudData cloudData) {
        for (_EffectData effectData : cloudData.getEffects()) {
            @Nullable MobEffect mobEffect = CustomGun.getMcRegistry().getMobEffect(effectData.getEffectLocation());
            if (mobEffect == null) continue;
            MobEffectInstance effect = new MobEffectInstance(mobEffect, effectData.getDuration(), effectData.getAmplifier(),
                    false, effectData.isVisible(), effectData.isShowIcon());

            if (mobEffect.isInstantenous()) {
                mobEffect.applyInstantenousEffect(throwableProjectile, getOwner(throwableProjectile), entity, effect.getAmplifier(), d);
            } else {
                int adjustedDuration = effect.mapDuration(duration -> (int) (d * duration + 0.5D));
                MobEffectInstance adjustedEffect = new MobEffectInstance(mobEffect, adjustedDuration,
                        effect.getAmplifier(), effect.isAmbient(), effect.isVisible());
                if (!adjustedEffect.endsWithin(20)) {
                    entity.addEffect(adjustedEffect, source);
                }
            }
        }
        if (cloudData.isIgnite() && !entity.fireImmune()) {
            entity.setSecondsOnFire(cloudData.getIgniteTime());
        }
    }

    // --------stun--------

    protected void stun(Entity throwableProjectile, _StunData stunData) {
        if (throwableProjectile.level().isClientSide()) return;

        Level level = throwableProjectile.level();
        Vec3 origin = throwableProjectile.position().add(0.0, 1.0, 0.0);
        double radius = stunData.getRadius();
        AABB aabb = throwableProjectile.getBoundingBox().inflate(radius);
        for (Entity entity : level.getEntities(throwableProjectile, aabb, EntitySelector.NO_SPECTATORS)) {
            if (entity instanceof LivingEntity living) {
                this.applyStunTo(throwableProjectile, living, stunData, origin);
            }
        }
    }

    protected void applyStunTo(Entity starter, LivingEntity target, _StunData stunData, Vec3 origin) {
        Vec3 eyes = target.getEyePosition(1.0F);
        Vec3 d1 = origin.subtract(eyes);
        double distance = d1.length();
        if (distance > stunData.getRadius()) return;

        double angle = Math.toDegrees(Math.acos(target.getViewVector(1.0F).dot(d1.normalize())));
        _BlindData blindData = stunData.getBlind();
        if (angle > 0 && angle < blindData.getMaxAngle()) {
            if (this.hasLineOfSight(starter, target.level(), eyes, origin)) {
                int durationBlinded = this.calcBlindDuration(stunData, distance, angle);
                if (durationBlinded > 0) {
                    target.addEffect(new MobEffectInstance(ModEffects.BLIND.get(), durationBlinded, 0, false, false));
                }
            }
        }

        int durationDeafened = this.calcDeafenedDuration(stunData, distance);
        if (durationDeafened > 0) {
            target.addEffect(new MobEffectInstance(ModEffects.DEAFENED.get(), durationDeafened, 0, false, false));
        }
    }

    protected int calcBlindDuration(_StunData stunData, double distance, double angle) {
        _BlindData blindData = stunData.getBlind();
        int mx = blindData.getMaxDuration();
        int mn = blindData.getMinDuration();
        int durationBlinded = (int) Math.round(mx - (mx - mn) * (distance / stunData.getRadius()));
        double maxAngle = blindData.getMaxAngle();
        double factor = blindData.getViewAngleFactor();
        return (int) (durationBlinded * (1.0 - angle * (1.0 - factor) / maxAngle));
    }

    protected int calcDeafenedDuration(_StunData stunData, double distance) {
        int mx = stunData.getDeafened().getMaxDuration();
        int mn = stunData.getDeafened().getMinDuration();
        return (int) Math.round(mx - (mx - mn) * (distance / stunData.getRadius()));
    }

    protected boolean hasLineOfSight(Entity starter, Level level, Vec3 from, Vec3 to) {
        ClipContext context = new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, starter);
        BlockHitResult result = RayTraceUtils.BlockTrace.rayTraceBlocksWithFilter(
                level, from, to,
                (blockState, blockPos) -> context.getBlockShape(blockState, level, blockPos),
                (fluidState, blockPos) -> context.getFluidShape(fluidState, level, blockPos),
                blockState -> false);
        return result.getType() == HitResult.Type.MISS;
    }

    // --------数据解析--------

    @Nullable
    protected static Entity getOwner(Entity throwableProjectile) {
        return throwableProjectile instanceof Projectile projectile ? projectile.getOwner() : null;
    }

    @Nullable
    protected static MobEffectInstance toMobEffectInstance(_EffectData effectData) {
        @Nullable MobEffect mobEffect = CustomGun.getMcRegistry().getMobEffect(effectData.getEffectLocation());
        if (mobEffect == null) return null;
        return new MobEffectInstance(mobEffect, effectData.getDuration(), effectData.getAmplifier(),
                false, effectData.isVisible(), effectData.isShowIcon());
    }

    @Nullable
    protected static List<MobEffectInstance> toMobEffectInstances(_CloudData cloudData) {
        List<MobEffectInstance> instances = new ArrayList<>();
        for (_EffectData effect : cloudData.getEffects()) {
            @Nullable MobEffectInstance instance = toMobEffectInstance(effect);
            if (instance != null) instances.add(instance);
        }
        return instances;
    }

    @Nullable
    protected static ParticleOptions toParticleOptions(@Nullable ResourceLocation location) {
        if (location == null) return null;
        @Nullable ParticleType<?> type = CustomGun.getMcRegistry().getParticleType(location);
        if (type instanceof SimpleParticleType simpleParticleType) return simpleParticleType;
        return null;
    }
}
