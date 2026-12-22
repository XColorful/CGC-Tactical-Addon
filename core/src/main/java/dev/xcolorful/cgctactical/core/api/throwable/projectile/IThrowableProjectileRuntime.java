package dev.xcolorful.cgctactical.core.api.throwable.projectile;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectileDataAccess;
import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectileStateAccess;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.effect.IThrowableProjectileEffectRuntime;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.impact.IThrowableProjectileImpactRuntime;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsRuntime;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public interface IThrowableProjectileRuntime extends
        IThrowableProjectileEffectRuntime,
        IThrowableProjectileImpactRuntime,
        IThrowableProjectilePhysicsRuntime,
        IThrowableProjectileProcessRuntime {

    /**
     * {@link IThrowableProjectileDataAccess}
     */
    final class DataCache {
        public @Nullable String managerGroupTag;
        public @Nullable ResourceLocation throwableLocation;
        public @Nullable ResourceLocation throwableDisplayLocation;
        public @Nullable CompoundTag extraDataTag;
        public DataCache() {
        }
    }
    /**
     * {@link IThrowableProjectileStateAccess}
     */
    final class StateCache {
        public int lifetimeTicks = 0;
        public float gravity = 0;
        public boolean shouldBounce = true;
        public boolean brokeOnGround = false;
        public float bounceFactor = 0.75f;
        public float hitDamage = 1.0f;
        public float initialSpeed = 0;
        public @Nullable CompoundTag extraStateTag;
        public StateCache() {
        }
    }
}
