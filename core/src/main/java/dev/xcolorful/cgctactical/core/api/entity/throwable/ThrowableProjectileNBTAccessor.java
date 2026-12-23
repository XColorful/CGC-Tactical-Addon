package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.entity.ThrowableProjectileProperty;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import dev.xcolorful.customgun.core.util.NBTUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ThrowableProjectileNBTAccessor extends ThrowableProjectileValueAccessor, IThrowableProjectileNBTAccess {

    ThrowableProjectileNBTAccessor INSTANCE = new ThrowableProjectileNBTAccessor() {};

    // --------IThrowableProjectileNBTAccess--------

    @Override
    default @Nullable String getManagerGroupTag(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getString(throwableProjectileCustomDataTag, ThrowableProjectileProperty.MANAGER_GROUP.getTagName());
    }
    @Override
    default void setManagerGroupTag(CompoundTag throwableProjectileCustomDataTag, String managerGroupTag) {
        NBTUtils.setString(throwableProjectileCustomDataTag, ThrowableProjectileProperty.MANAGER_GROUP.getTagName(), managerGroupTag);
    }

    @Override
    default @NotNull ResourceLocation getThrowableLocation(CompoundTag throwableProjectileCustomDataTag) {
        var throwableLocation = NBTUtils.getResourceLocation(throwableProjectileCustomDataTag, ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName());
        return throwableLocation != null ? throwableLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableLocation(CompoundTag throwableProjectileCustomDataTag, ResourceLocation throwableLocation) {
        NBTUtils.setResourceLocation(throwableProjectileCustomDataTag, ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName(), throwableLocation);
    }

    @Override
    default @NotNull ResourceLocation getThrowableDisplayLocation(CompoundTag throwableProjectileCustomDataTag) {
        var throwableDisplayLocation = NBTUtils.getResourceLocation(throwableProjectileCustomDataTag, ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName());
        return throwableDisplayLocation != null ? throwableDisplayLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableDisplayLocation(CompoundTag throwableProjectileCustomDataTag, ResourceLocation throwableDisplayLocation) {
        NBTUtils.setResourceLocation(throwableProjectileCustomDataTag, ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName(), throwableDisplayLocation);
    }

    @Override
    default boolean hasExtraDataTag(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.hasKey(throwableProjectileCustomDataTag, ThrowableProjectileProperty.EXTRA_DATA.getTagName());
    }
    @Override
    default @Nullable CompoundTag getExtraDataTag(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getCompoundTag(throwableProjectileCustomDataTag, ThrowableProjectileProperty.EXTRA_DATA.getTagName());
    }
    @Override
    default void setExtraDataTag(CompoundTag throwableProjectileCustomDataTag, CompoundTag extraDataTag) {
        NBTUtils.setCompoundTag(throwableProjectileCustomDataTag, ThrowableProjectileProperty.EXTRA_DATA.getTagName(), extraDataTag);
    }

    // --------IThrowableProjectileStateAccess--------

    @Override
    default int getLifetimeTicks(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getInt(throwableProjectileCustomDataTag, ThrowableProjectileProperty.LIFETIME_TICKS.getTagName());
    }
    @Override
    default void setLifetimeTicks(CompoundTag throwableProjectileCustomDataTag, int lifetimeTicks) {
        NBTUtils.setInt(throwableProjectileCustomDataTag, ThrowableProjectileProperty.LIFETIME_TICKS.getTagName(), lifetimeTicks);
    }

    @Override
    default float getGravity(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.GRAVITY.getTagName());
    }
    @Override
    default void setGravity(CompoundTag throwableProjectileCustomDataTag, float gravity) {
        NBTUtils.setFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.GRAVITY.getTagName(), gravity);
    }

    @Override
    default boolean getShouldBounce(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getBoolean(throwableProjectileCustomDataTag, ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName());
    }
    @Override
    default void setShouldBounce(CompoundTag throwableProjectileCustomDataTag, boolean shouldBounce) {
        NBTUtils.setBoolean(throwableProjectileCustomDataTag, ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName(), shouldBounce);
    }

    @Override
    default boolean getBrokeOnGround(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getBoolean(throwableProjectileCustomDataTag, ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName());
    }
    @Override
    default void setBrokeOnGround(CompoundTag throwableProjectileCustomDataTag, boolean brokeOnGround) {
        NBTUtils.setBoolean(throwableProjectileCustomDataTag, ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName(), brokeOnGround);
    }

    @Override
    default float getBounceFactor(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName());
    }
    @Override
    default void setBounceFactor(CompoundTag throwableProjectileCustomDataTag, float bounceFactor) {
        NBTUtils.setFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName(), bounceFactor);
    }

    @Override
    default float getHitDamage(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.HIT_DAMAGE.getTagName());
    }
    @Override
    default void setHitDamage(CompoundTag throwableProjectileCustomDataTag, float hitDamage) {
        NBTUtils.setFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.HIT_DAMAGE.getTagName(), hitDamage);
    }

    @Override
    default float getInitialSpeed(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.INITIAL_SPEED.getTagName());
    }
    @Override
    default void setInitialSpeed(CompoundTag throwableProjectileCustomDataTag, float initialSpeed) {
        NBTUtils.setFloat(throwableProjectileCustomDataTag, ThrowableProjectileProperty.INITIAL_SPEED.getTagName(), initialSpeed);
    }

    @Override
    default boolean hasExtraStateTag(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.hasKey(throwableProjectileCustomDataTag, ThrowableProjectileProperty.EXTRA_STATE.getTagName());
    }
    @Override
    default @Nullable CompoundTag getExtraStateTag(CompoundTag throwableProjectileCustomDataTag) {
        return NBTUtils.getCompoundTag(throwableProjectileCustomDataTag, ThrowableProjectileProperty.EXTRA_STATE.getTagName());
    }
    @Override
    default void setExtraStateTag(CompoundTag throwableProjectileCustomDataTag, CompoundTag extraStateTag) {
        NBTUtils.setCompoundTag(throwableProjectileCustomDataTag, ThrowableProjectileProperty.EXTRA_STATE.getTagName(), extraStateTag);
    }

    // --------ValueInput / ValueOutput--------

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
