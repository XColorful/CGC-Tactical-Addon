package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.entity.ThrowableProjectileProperty;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import dev.xcolorful.customgun.core.util.NBTUtils;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.AvailableSince("1.21.6")
public interface ThrowableProjectileValueAccessor extends IThrowableProjectileValueAccess {

    // --------IThrowableProjectileValueAccess--------

    @Override
    default @Nullable String getManagerGroupTag(ValueInput input) {
        return NBTUtils.Value.getString(input, ThrowableProjectileProperty.MANAGER_GROUP.getTagName());
    }
    @Override
    default void setManagerGroupTag(ValueOutput output, String managerGroupTag) {
        NBTUtils.Value.setString(output, ThrowableProjectileProperty.MANAGER_GROUP.getTagName(), managerGroupTag);
    }

    @Override
    default @NotNull ResourceLocation getThrowableLocation(ValueInput input) {
        var throwableLocation = NBTUtils.Value.getResourceLocation(input, ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName());
        return throwableLocation != null ? throwableLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableLocation(ValueOutput output, ResourceLocation throwableLocation) {
        NBTUtils.Value.setResourceLocation(output, ThrowableProjectileProperty.THROWABLE_LOCATION.getTagName(), throwableLocation);
    }

    @Override
    default @NotNull ResourceLocation getThrowableDisplayLocation(ValueInput input) {
        var throwableDisplayLocation = NBTUtils.Value.getResourceLocation(input, ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName());
        return throwableDisplayLocation != null ? throwableDisplayLocation : ResourceTag.NULL_LOCATION;
    }
    @Override
    default void setThrowableDisplayLocation(ValueOutput output, ResourceLocation throwableDisplayLocation) {
        NBTUtils.Value.setResourceLocation(output, ThrowableProjectileProperty.THROWABLE_DISPLAY_LOCATION.getTagName(), throwableDisplayLocation);
    }

    @Override
    default boolean hasExtraDataTag(ValueInput input) {
        return NBTUtils.Value.hasKey(input, ThrowableProjectileProperty.EXTRA_DATA.getTagName());
    }
    @Override
    default @Nullable CompoundTag getExtraDataTag(ValueInput input) {
        return NBTUtils.Value.getCompoundTag(input, ThrowableProjectileProperty.EXTRA_DATA.getTagName());
    }
    @Override
    default void setExtraDataTag(ValueOutput output, CompoundTag extraDataTag) {
        NBTUtils.Value.setCompoundTag(output, ThrowableProjectileProperty.EXTRA_DATA.getTagName(), extraDataTag);
    }

    // --------IThrowableProjectileStateAccess--------

    @Override
    default int getLifetimeTicks(ValueInput input) {
        return NBTUtils.Value.getInt(input, ThrowableProjectileProperty.LIFETIME_TICKS.getTagName());
    }
    @Override
    default void setLifetimeTicks(ValueOutput output, int lifetimeTicks) {
        NBTUtils.Value.setInt(output, ThrowableProjectileProperty.LIFETIME_TICKS.getTagName(), lifetimeTicks);
    }

    @Override
    default float getGravity(ValueInput input) {
        return NBTUtils.Value.getFloat(input, ThrowableProjectileProperty.GRAVITY.getTagName());
    }
    @Override
    default void setGravity(ValueOutput output, float gravity) {
        NBTUtils.Value.setFloat(output, ThrowableProjectileProperty.GRAVITY.getTagName(), gravity);
    }

    @Override
    default boolean getShouldBounce(ValueInput input) {
        return NBTUtils.Value.getBoolean(input, ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName());
    }
    @Override
    default void setShouldBounce(ValueOutput output, boolean shouldBounce) {
        NBTUtils.Value.setBoolean(output, ThrowableProjectileProperty.SHOULD_BOUNCE.getTagName(), shouldBounce);
    }

    @Override
    default boolean getBrokeOnGround(ValueInput input) {
        return NBTUtils.Value.getBoolean(input, ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName());
    }
    @Override
    default void setBrokeOnGround(ValueOutput output, boolean brokeOnGround) {
        NBTUtils.Value.setBoolean(output, ThrowableProjectileProperty.BROKE_ON_GROUND.getTagName(), brokeOnGround);
    }

    @Override
    default float getBounceFactor(ValueInput input) {
        return NBTUtils.Value.getFloat(input, ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName());
    }
    @Override
    default void setBounceFactor(ValueOutput output, float bounceFactor) {
        NBTUtils.Value.setFloat(output, ThrowableProjectileProperty.BOUNCE_FACTOR.getTagName(), bounceFactor);
    }

    @Override
    default float getHitDamage(ValueInput input) {
        return NBTUtils.Value.getFloat(input, ThrowableProjectileProperty.HIT_DAMAGE.getTagName());
    }
    @Override
    default void setHitDamage(ValueOutput output, float hitDamage) {
        NBTUtils.Value.setFloat(output, ThrowableProjectileProperty.HIT_DAMAGE.getTagName(), hitDamage);
    }

    @Override
    default float getInitialSpeed(ValueInput input) {
        return NBTUtils.Value.getFloat(input, ThrowableProjectileProperty.INITIAL_SPEED.getTagName());
    }
    @Override
    default void setInitialSpeed(ValueOutput output, float initialSpeed) {
        NBTUtils.Value.setFloat(output, ThrowableProjectileProperty.INITIAL_SPEED.getTagName(), initialSpeed);
    }

    @Override
    default boolean hasExtraStateTag(ValueInput input) {
        return NBTUtils.Value.hasKey(input, ThrowableProjectileProperty.EXTRA_STATE.getTagName());
    }
    @Override
    default @Nullable CompoundTag getExtraStateTag(ValueInput input) {
        return NBTUtils.Value.getCompoundTag(input, ThrowableProjectileProperty.EXTRA_STATE.getTagName());
    }
    @Override
    default void setExtraStateTag(ValueOutput output, CompoundTag extraStateTag) {
        NBTUtils.Value.setCompoundTag(output, ThrowableProjectileProperty.EXTRA_STATE.getTagName(), extraStateTag);
    }
}
