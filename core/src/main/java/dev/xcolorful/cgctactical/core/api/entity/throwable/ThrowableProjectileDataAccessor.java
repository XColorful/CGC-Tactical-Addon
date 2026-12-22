package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.entity.ThrowableProjectileProperty;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import dev.xcolorful.customgun.core.util.NBTUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ThrowableProjectileDataAccessor extends ThrowableProjectileNBTAccessor, IThrowableProjectileDataAccess {

    // --------IThrowableProjectileDataAccess--------

    @Override
    default @Nullable String getManagerGroupTag(Entity throwableProjectile) {
        return NBTUtils.getString(throwableProjectile, ThrowableProjectileProperty.MANAGER_GROUP.getTagName());
    }
    @Override
    default void setManagerGroupTag(Entity throwableProjectile, @Nullable String managerGroupTag) {
        NBTUtils.setString(throwableProjectile, ThrowableProjectileProperty.MANAGER_GROUP.getTagName(), managerGroupTag);
    }

    @Override
    default @NotNull ResourceLocation getThrowableLocation(Entity throwableProjectile) {
        var throwableLocation = NBTUtils.getResourceLocation(throwableProjectile, ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName());
        return throwableLocation != null ? throwableLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableLocation(Entity throwableProjectile, ResourceLocation throwableLocation) {
        NBTUtils.setResourceLocation(throwableProjectile, ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName(), throwableLocation);
    }

    @Override
    default @NotNull ResourceLocation getThrowableDisplayLocation(Entity throwableProjectile) {
        var throwableDisplayLocation = NBTUtils.getResourceLocation(throwableProjectile, ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName());
        return throwableDisplayLocation != null ? throwableDisplayLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableDisplayLocation(Entity throwableProjectile, ResourceLocation throwableDisplayLocation) {
        NBTUtils.setResourceLocation(throwableProjectile, ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName(), throwableDisplayLocation);
    }

    @Override
    default boolean hasExtraDataTag(Entity throwableProjectile) {
        return NBTUtils.hasKey(throwableProjectile, ThrowableProjectileProperty.EXTRA_DATA.getTagName());
    }
    @Override
    default @Nullable CompoundTag getExtraDataTag(Entity throwableProjectile) {
        return NBTUtils.getCompoundTag(throwableProjectile, ThrowableProjectileProperty.EXTRA_DATA.getTagName());
    }
    @Override
    default void setExtraDataTag(Entity throwableProjectile, CompoundTag extraDataTag) {
        NBTUtils.setCompoundTag(throwableProjectile, ThrowableProjectileProperty.EXTRA_DATA.getTagName(), extraDataTag);
    }

    // --------IThrowableProjectileStateAccess--------

    @Override
    default int getLifetimeTicks(Entity throwableProjectile) {
        return NBTUtils.getInt(throwableProjectile, ThrowableProjectileProperty.LIFETIME_TICKS.getTagName());
    }
    @Override
    default void setLifetimeTicks(Entity throwableProjectile, int lifetimeTicks) {
        NBTUtils.setInt(throwableProjectile, ThrowableProjectileProperty.LIFETIME_TICKS.getTagName(), lifetimeTicks);
    }

    @Override
    default float getGravity(Entity throwableProjectile) {
        return NBTUtils.getFloat(throwableProjectile, ThrowableProjectileProperty.GRAVITY.getTagName());
    }
    @Override
    default void setGravity(Entity throwableProjectile, float gravity) {
        NBTUtils.setFloat(throwableProjectile, ThrowableProjectileProperty.GRAVITY.getTagName(), gravity);
    }

    @Override
    default boolean getShouldBounce(Entity throwableProjectile) {
        return NBTUtils.getBoolean(throwableProjectile, ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName());
    }
    @Override
    default void setShouldBounce(Entity throwableProjectile, boolean shouldBounce) {
        NBTUtils.setBoolean(throwableProjectile, ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName(), shouldBounce);
    }

    @Override
    default boolean getBrokeOnGround(Entity throwableProjectile) {
        return NBTUtils.getBoolean(throwableProjectile, ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName());
    }
    @Override
    default void setBrokeOnGround(Entity throwableProjectile, boolean brokeOnGround) {
        NBTUtils.setBoolean(throwableProjectile, ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName(), brokeOnGround);
    }

    @Override
    default float getBounceFactor(Entity throwableProjectile) {
        return NBTUtils.getFloat(throwableProjectile, ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName());
    }
    @Override
    default void setBounceFactor(Entity throwableProjectile, float bounceFactor) {
        NBTUtils.setFloat(throwableProjectile, ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName(), bounceFactor);
    }

    @Override
    default float getHitDamage(Entity throwableProjectile) {
        return NBTUtils.getFloat(throwableProjectile, ThrowableProjectileProperty.HIT_DAMAGE.getTagName());
    }
    @Override
    default void setHitDamage(Entity throwableProjectile, float hitDamage) {
        NBTUtils.setFloat(throwableProjectile, ThrowableProjectileProperty.HIT_DAMAGE.getTagName(), hitDamage);
    }

    @Override
    default float getInitialSpeed(Entity throwableProjectile) {
        return NBTUtils.getFloat(throwableProjectile, ThrowableProjectileProperty.INITIAL_SPEED.getTagName());
    }
    @Override
    default void setInitialSpeed(Entity throwableProjectile, float initialSpeed) {
        NBTUtils.setFloat(throwableProjectile, ThrowableProjectileProperty.INITIAL_SPEED.getTagName(), initialSpeed);
    }

    @Override
    default boolean hasExtraStateTag(Entity throwableProjectile) {
        return NBTUtils.hasKey(throwableProjectile, ThrowableProjectileProperty.EXTRA_STATE.getTagName());
    }
    @Override
    default @Nullable CompoundTag getExtraStateTag(Entity throwableProjectile) {
        return NBTUtils.getCompoundTag(throwableProjectile, ThrowableProjectileProperty.EXTRA_STATE.getTagName());
    }
    @Override
    default void setExtraStateTag(Entity throwableProjectile, CompoundTag extraStateTag) {
        NBTUtils.setCompoundTag(throwableProjectile, ThrowableProjectileProperty.EXTRA_STATE.getTagName(), extraStateTag);
    }
}
