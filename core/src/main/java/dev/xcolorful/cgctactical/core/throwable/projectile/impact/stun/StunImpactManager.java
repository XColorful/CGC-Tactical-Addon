package dev.xcolorful.cgctactical.core.throwable.projectile.impact.stun;

import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.init.registry.ModEffects;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._StunData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable.stun._BlindData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.ThrowableProjectileImpactManager;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.util.RayTraceUtils;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class StunImpactManager extends ThrowableProjectileImpactManager {
    public static final StunImpactManager INSTANCE = new StunImpactManager();

    protected StunImpactManager() {
    }

    @Override
    public void releaseImpact(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        @Nullable ThrowableIndexInstance indexInstance = iThrowableProjectile.getThrowableIndexInstanceCache();
        if (indexInstance == null) return;

        @Nullable _StunData stunData = indexInstance.getThrowableData().getStunData();
        if (stunData == null) return;

        this.stun(throwableProjectile, stunData);
    }

    // --------stun--------

    private void stun(Entity throwableProjectile, _StunData stunData) {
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

    private void applyStunTo(Entity starter, LivingEntity target, _StunData stunData, Vec3 origin) {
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
                    Holder<MobEffect> blind = CustomGun.getMcRegistry().getMobEffect_orHolder(ModEffects.BLIND.getRegistryName());
                    target.addEffect(new MobEffectInstance(blind, durationBlinded, 0, false, false));
                }
            }
        }

        int durationDeafened = this.calcDeafenedDuration(stunData, distance);
        if (durationDeafened > 0) {
            Holder<MobEffect> deafened = CustomGun.getMcRegistry().getMobEffect_orHolder(ModEffects.DEAFENED.getRegistryName());
            target.addEffect(new MobEffectInstance(deafened, durationDeafened, 0, false, false));
        }
    }

    private int calcBlindDuration(_StunData stunData, double distance, double angle) {
        _BlindData blindData = stunData.getBlind();
        int mx = blindData.getMaxDuration();
        int mn = blindData.getMinDuration();
        int durationBlinded = (int) Math.round(mx - (mx - mn) * (distance / stunData.getRadius()));
        double maxAngle = blindData.getMaxAngle();
        double factor = blindData.getViewAngleFactor();
        return (int) (durationBlinded * (1.0 - angle * (1.0 - factor) / maxAngle));
    }

    private int calcDeafenedDuration(_StunData stunData, double distance) {
        int mx = stunData.getDeafened().getMaxDuration();
        int mn = stunData.getDeafened().getMinDuration();
        return (int) Math.round(mx - (mx - mn) * (distance / stunData.getRadius()));
    }

    private boolean hasLineOfSight(Entity starter, Level level, Vec3 from, Vec3 to) {
        ClipContext context = new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, starter);
        BlockHitResult result = RayTraceUtils.BlockTrace.rayTraceBlocksWithFilter(
                level, from, to,
                (blockState, blockPos) -> context.getBlockShape(blockState, level, blockPos),
                (fluidState, blockPos) -> context.getFluidShape(fluidState, level, blockPos),
                blockState -> false);
        return result.getType() == HitResult.Type.MISS;
    }
}
