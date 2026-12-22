package dev.xcolorful.cgctactical.core.api.entity.throwable;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

public interface IThrowableProjectileStateAccess {

    int getLifetimeTicks(Entity throwableProjectile);
    void setLifetimeTicks(Entity throwableProjectile, int lifetimeTicks);

    float getGravity(Entity throwableProjectile);
    void setGravity(Entity throwableProjectile, float gravity);

    boolean getShouldBounce(Entity throwableProjectile);
    void setShouldBounce(Entity throwableProjectile, boolean shouldBounce);

    boolean getBrokeOnGround(Entity throwableProjectile);
    void setBrokeOnGround(Entity throwableProjectile, boolean brokeOnGround);

    float getBounceFactor(Entity throwableProjectile);
    void setBounceFactor(Entity throwableProjectile, float bounceFactor);

    float getHitDamage(Entity throwableProjectile);
    void setHitDamage(Entity throwableProjectile, float hitDamage);

    float getInitialSpeed(Entity throwableProjectile);
    void setInitialSpeed(Entity throwableProjectile, float initialSpeed);

    boolean hasExtraStateTag(Entity throwableProjectile);
    @Nullable CompoundTag getExtraStateTag(Entity throwableProjectile);
    void setExtraStateTag(Entity throwableProjectile, CompoundTag extraStateTag);
}
