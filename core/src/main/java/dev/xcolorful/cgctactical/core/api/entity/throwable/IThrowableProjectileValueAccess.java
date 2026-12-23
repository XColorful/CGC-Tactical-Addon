package dev.xcolorful.cgctactical.core.api.entity.throwable;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.AvailableSince("1.21.6")
public interface IThrowableProjectileValueAccess {

    @Nullable String getManagerGroupTag(ValueInput throwableProjectileCustomDataTag);
    void setManagerGroupTag(ValueOutput throwableProjectileCustomDataTag, String managerGroupTag);

    @NotNull ResourceLocation getThrowableLocation(ValueInput throwableProjectileCustomDataTag);
    void setThrowableLocation(ValueOutput throwableProjectileCustomDataTag, ResourceLocation throwableLocation);

    @NotNull ResourceLocation getThrowableDisplayLocation(ValueInput throwableProjectileCustomDataTag);
    void setThrowableDisplayLocation(ValueOutput throwableProjectileCustomDataTag, ResourceLocation throwableDisplayLocation);

    boolean hasExtraDataTag(ValueInput throwableProjectileCustomDataTag);
    @Nullable CompoundTag getExtraDataTag(ValueInput throwableProjectileCustomDataTag);
    void setExtraDataTag(ValueOutput throwableProjectileCustomDataTag, CompoundTag extraDataTag);

    int getLifetimeTicks(ValueInput throwableProjectileCustomDataTag);
    void setLifetimeTicks(ValueOutput throwableProjectileCustomDataTag, int lifetimeTicks);

    float getGravity(ValueInput throwableProjectileCustomDataTag);
    void setGravity(ValueOutput throwableProjectileCustomDataTag, float gravity);

    boolean getShouldBounce(ValueInput throwableProjectileCustomDataTag);
    void setShouldBounce(ValueOutput throwableProjectileCustomDataTag, boolean shouldBounce);

    boolean getBrokeOnGround(ValueInput throwableProjectileCustomDataTag);
    void setBrokeOnGround(ValueOutput throwableProjectileCustomDataTag, boolean brokeOnGround);

    float getBounceFactor(ValueInput throwableProjectileCustomDataTag);
    void setBounceFactor(ValueOutput throwableProjectileCustomDataTag, float bounceFactor);

    float getHitDamage(ValueInput throwableProjectileCustomDataTag);
    void setHitDamage(ValueOutput throwableProjectileCustomDataTag, float hitDamage);

    float getInitialSpeed(ValueInput throwableProjectileCustomDataTag);
    void setInitialSpeed(ValueOutput throwableProjectileCustomDataTag, float initialSpeed);

    boolean hasExtraStateTag(ValueInput throwableProjectileCustomDataTag);
    @Nullable CompoundTag getExtraStateTag(ValueInput throwableProjectileCustomDataTag);
    void setExtraStateTag(ValueOutput throwableProjectileCustomDataTag, CompoundTag extraStateTag);
}
