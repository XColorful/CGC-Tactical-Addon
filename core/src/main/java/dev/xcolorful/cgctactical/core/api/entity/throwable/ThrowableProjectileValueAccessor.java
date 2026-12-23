package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.entity.ThrowableProjectileProperty;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.AvailableSince("1.21.6")
public interface ThrowableProjectileValueAccessor extends IThrowableProjectileValueAccess {

    @Override
    default @Nullable String getManagerGroupTag(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getString(ThrowableProjectileProperty.MANAGER_GROUP.getTagName()).orElse(null);
    }
    @Override
    default void setManagerGroupTag(ValueOutput throwableProjectileCustomDataTag, String managerGroupTag) {
        if (managerGroupTag != null) {
            throwableProjectileCustomDataTag.putString(ThrowableProjectileProperty.MANAGER_GROUP.getTagName(), managerGroupTag);
        } else {
            throwableProjectileCustomDataTag.discard(ThrowableProjectileProperty.MANAGER_GROUP.getTagName());
        }
    }

    @Override
    default @NotNull ResourceLocation getThrowableLocation(ValueInput throwableProjectileCustomDataTag) {
        var throwableLocation = throwableProjectileCustomDataTag.read(ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName(), ResourceLocation.CODEC).orElse(null);
        return throwableLocation != null ? throwableLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableLocation(ValueOutput throwableProjectileCustomDataTag, ResourceLocation throwableLocation) {
        throwableProjectileCustomDataTag.store(ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName(), ResourceLocation.CODEC, throwableLocation);
    }

    @Override
    default @NotNull ResourceLocation getThrowableDisplayLocation(ValueInput throwableProjectileCustomDataTag) {
        var throwableDisplayLocation = throwableProjectileCustomDataTag.read(ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName(), ResourceLocation.CODEC).orElse(null);
        return throwableDisplayLocation != null ? throwableDisplayLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableDisplayLocation(ValueOutput throwableProjectileCustomDataTag, ResourceLocation throwableDisplayLocation) {
        throwableProjectileCustomDataTag.store(ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName(), ResourceLocation.CODEC, throwableDisplayLocation);
    }

    @Override
    default boolean hasExtraDataTag(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.read(ThrowableProjectileProperty.EXTRA_DATA.getTagName(), CompoundTag.CODEC).isPresent();
    }
    @Override
    default @Nullable CompoundTag getExtraDataTag(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.read(ThrowableProjectileProperty.EXTRA_DATA.getTagName(), CompoundTag.CODEC).orElse(null);
    }
    @Override
    default void setExtraDataTag(ValueOutput throwableProjectileCustomDataTag, CompoundTag extraDataTag) {
        throwableProjectileCustomDataTag.store(ThrowableProjectileProperty.EXTRA_DATA.getTagName(), CompoundTag.CODEC, extraDataTag);
    }

    @Override
    default int getLifetimeTicks(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getInt(ThrowableProjectileProperty.LIFETIME_TICKS.getTagName()).orElse(0);
    }
    @Override
    default void setLifetimeTicks(ValueOutput throwableProjectileCustomDataTag, int lifetimeTicks) {
        throwableProjectileCustomDataTag.putInt(ThrowableProjectileProperty.LIFETIME_TICKS.getTagName(), lifetimeTicks);
    }

    @Override
    default float getGravity(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getFloatOr(ThrowableProjectileProperty.GRAVITY.getTagName(), 0.0F);
    }
    @Override
    default void setGravity(ValueOutput throwableProjectileCustomDataTag, float gravity) {
        throwableProjectileCustomDataTag.putFloat(ThrowableProjectileProperty.GRAVITY.getTagName(), gravity);
    }

    @Override
    default boolean getShouldBounce(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getBooleanOr(ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName(), false);
    }
    @Override
    default void setShouldBounce(ValueOutput throwableProjectileCustomDataTag, boolean shouldBounce) {
        throwableProjectileCustomDataTag.putBoolean(ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName(), shouldBounce);
    }

    @Override
    default boolean getBrokeOnGround(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getBooleanOr(ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName(), false);
    }
    @Override
    default void setBrokeOnGround(ValueOutput throwableProjectileCustomDataTag, boolean brokeOnGround) {
        throwableProjectileCustomDataTag.putBoolean(ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName(), brokeOnGround);
    }

    @Override
    default float getBounceFactor(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getFloatOr(ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName(), 0.0F);
    }
    @Override
    default void setBounceFactor(ValueOutput throwableProjectileCustomDataTag, float bounceFactor) {
        throwableProjectileCustomDataTag.putFloat(ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName(), bounceFactor);
    }

    @Override
    default float getHitDamage(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getFloatOr(ThrowableProjectileProperty.HIT_DAMAGE.getTagName(), 0.0F);
    }
    @Override
    default void setHitDamage(ValueOutput throwableProjectileCustomDataTag, float hitDamage) {
        throwableProjectileCustomDataTag.putFloat(ThrowableProjectileProperty.HIT_DAMAGE.getTagName(), hitDamage);
    }

    @Override
    default float getInitialSpeed(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.getFloatOr(ThrowableProjectileProperty.INITIAL_SPEED.getTagName(), 0.0F);
    }
    @Override
    default void setInitialSpeed(ValueOutput throwableProjectileCustomDataTag, float initialSpeed) {
        throwableProjectileCustomDataTag.putFloat(ThrowableProjectileProperty.INITIAL_SPEED.getTagName(), initialSpeed);
    }

    @Override
    default boolean hasExtraStateTag(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.read(ThrowableProjectileProperty.EXTRA_STATE.getTagName(), CompoundTag.CODEC).isPresent();
    }
    @Override
    default @Nullable CompoundTag getExtraStateTag(ValueInput throwableProjectileCustomDataTag) {
        return throwableProjectileCustomDataTag.read(ThrowableProjectileProperty.EXTRA_STATE.getTagName(), CompoundTag.CODEC).orElse(null);
    }
    @Override
    default void setExtraStateTag(ValueOutput throwableProjectileCustomDataTag, CompoundTag extraStateTag) {
        throwableProjectileCustomDataTag.store(ThrowableProjectileProperty.EXTRA_STATE.getTagName(), CompoundTag.CODEC, extraStateTag);
    }
}
