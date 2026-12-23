package dev.xcolorful.cgctactical.core.throwable.projectile.impact.cloud;

import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.entity.throwable.EffectCloudEntity;
import dev.xcolorful.cgctactical.core.network.message.world.S2CMessageSplashParticle;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._CloudData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable.cloud._EffectData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.ThrowableProjectileImpactManager;
import dev.xcolorful.cgctactical.core.util.SendUtils;
import dev.xcolorful.customgun.CustomGun;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CloudImpactManager extends ThrowableProjectileImpactManager {
    public static final CloudImpactManager INSTANCE = new CloudImpactManager();

    protected CloudImpactManager() {
    }

    @Override
    public void releaseImpact(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return;

        @Nullable _CloudData cloudData = indexInstance.getThrowableData().getCloudData();
        if (cloudData == null) return;

        this.cloud(throwableProjectile, cloudData);
    }

    // --------cloud--------

    private void cloud(Entity throwableProjectile, _CloudData cloudData) {
        if (throwableProjectile.level().isClientSide()) return;

        if (cloudData.isAreaCloud()) {
            this.spawnEffectCloud(throwableProjectile, cloudData);
        } else {
            this.applySplash(throwableProjectile, cloudData);
        }
    }

    private void spawnEffectCloud(Entity throwableProjectile, _CloudData cloudData) {
        EffectCloudEntity cloud = new EffectCloudEntity(throwableProjectile.level(),
                throwableProjectile.getX(), throwableProjectile.getY(), throwableProjectile.getZ());
        cloud.setRadius(cloudData.getRadius());
        cloud.setRadiusPerTick(cloudData.getRadiusPerTick());
        cloud.setDuration(cloudData.getDuration());
        cloud.setWaitTime(cloudData.getWaitTime());
        @Nullable ParticleOptions particle = toParticleOptions(cloudData.getParticlesLocation());
        if (particle != null) cloud.setCustomParticle(particle);
        cloud.setIgnite(cloudData.isIgnite());
        cloud.setIgniteTime(cloudData.getIgniteTime());
        cloud.setExtinguishBySmoke(cloudData.isExtinguishBySmoke());
        for (_EffectData effect : cloudData.getEffects()) {
            @Nullable MobEffectInstance instance = toMobEffectInstance(effect);
            if (instance != null) cloud.addEffect(instance);
        }
        @Nullable Entity owner = _getOwner(throwableProjectile);
        if (owner instanceof LivingEntity livingEntity) {
            cloud.setOwner(livingEntity);
        }
        throwableProjectile.level().addFreshEntity(cloud);
    }

    private void applySplash(Entity throwableProjectile, _CloudData cloudData) {
        List<LivingEntity> entities = throwableProjectile.level().getEntitiesOfClass(LivingEntity.class,
                throwableProjectile.getBoundingBox().inflate(cloudData.getRadius(), 2.0, cloudData.getRadius()));
        if (!entities.isEmpty()) {
            @Nullable Entity owner = _getOwner(throwableProjectile);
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

        int color = PotionContents.getColorOptional(toMobEffectInstances(cloudData)).orElse(-13083194);
        SendUtils.sendMessageToNearbyPlayers(throwableProjectile,
                new S2CMessageSplashParticle(throwableProjectile.blockPosition(), color));
    }

    private void applySplashEffects(Entity throwableProjectile, LivingEntity entity, double d, Entity source, _CloudData cloudData) {
        for (_EffectData effectData : cloudData.getEffects()) {
            @Nullable Holder<MobEffect> mobEffectHolder = CustomGun.getMcRegistry().getMobEffect_orHolder(effectData.getEffectLocation());
            if (mobEffectHolder == null) continue;
            MobEffect mobEffect = mobEffectHolder.value();
            MobEffectInstance effect = new MobEffectInstance(mobEffectHolder, effectData.getDuration(), effectData.getAmplifier(),
                    false, effectData.isVisible(), effectData.isShowIcon());

            if (mobEffect.isInstantenous()) {
                mobEffect.applyInstantenousEffect((ServerLevel) throwableProjectile.level(), throwableProjectile, _getOwner(throwableProjectile), entity, effect.getAmplifier(), d);
            } else {
                int adjustedDuration = effect.mapDuration(duration -> (int) (d * duration + 0.5D));
                MobEffectInstance adjustedEffect = new MobEffectInstance(mobEffectHolder, adjustedDuration,
                        effect.getAmplifier(), effect.isAmbient(), effect.isVisible());
                if (!adjustedEffect.endsWithin(20)) {
                    entity.addEffect(adjustedEffect, source);
                }
            }
        }
        if (cloudData.isIgnite() && !entity.fireImmune()) {
            entity.igniteForSeconds(cloudData.getIgniteTime());
        }
    }

    // --------数据解析--------

    @Nullable
    protected static MobEffectInstance toMobEffectInstance(_EffectData effectData) {
        @Nullable Holder<MobEffect> mobEffect = CustomGun.getMcRegistry().getMobEffect_orHolder(effectData.getEffectLocation());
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

    private static @Nullable Entity _getOwner(Entity throwableProjectile) {
        return throwableProjectile instanceof Projectile projectile ? projectile.getOwner() : null;
    }
}
