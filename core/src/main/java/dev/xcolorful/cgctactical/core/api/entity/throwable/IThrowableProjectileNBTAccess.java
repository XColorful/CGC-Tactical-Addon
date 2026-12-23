package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IThrowableProjectileNBTAccess extends IThrowableProjectileValueAccess {

    @Nullable String getManagerGroupTag(CompoundTag throwableProjectileCustomDataTag);
    void setManagerGroupTag(CompoundTag throwableProjectileCustomDataTag, String managerGroupTag);

    /**
     * 获取投掷物资源位置，如不存在则返回 {@link ResourceTag#NULL_LOCATION}
     */
    @NotNull ResourceLocation getThrowableLocation(CompoundTag throwableProjectileCustomDataTag);
    void setThrowableLocation(CompoundTag throwableProjectileCustomDataTag, ResourceLocation throwableLocation);

    /**
     * 获取NBT指定的ThrowableDisplay，如无则返回 {@link ResourceTag#NULL_LOCATION}
     */
    @NotNull ResourceLocation getThrowableDisplayLocation(CompoundTag throwableProjectileCustomDataTag);
    void setThrowableDisplayLocation(CompoundTag throwableProjectileCustomDataTag, ResourceLocation throwableDisplayLocation);

    boolean hasExtraDataTag(CompoundTag throwableProjectileCustomDataTag);
    @Nullable CompoundTag getExtraDataTag(CompoundTag throwableProjectileCustomDataTag);
    void setExtraDataTag(CompoundTag throwableProjectileCustomDataTag, CompoundTag extraDataTag);

    // --------IThrowableProjectileStateAccess--------

    int getLifetimeTicks(CompoundTag throwableProjectileCustomDataTag);
    void setLifetimeTicks(CompoundTag throwableProjectileCustomDataTag, int lifetimeTicks);

    float getGravity(CompoundTag throwableProjectileCustomDataTag);
    void setGravity(CompoundTag throwableProjectileCustomDataTag, float gravity);

    boolean getShouldBounce(CompoundTag throwableProjectileCustomDataTag);
    void setShouldBounce(CompoundTag throwableProjectileCustomDataTag, boolean shouldBounce);

    boolean getBrokeOnGround(CompoundTag throwableProjectileCustomDataTag);
    void setBrokeOnGround(CompoundTag throwableProjectileCustomDataTag, boolean brokeOnGround);

    float getBounceFactor(CompoundTag throwableProjectileCustomDataTag);
    void setBounceFactor(CompoundTag throwableProjectileCustomDataTag, float bounceFactor);

    float getHitDamage(CompoundTag throwableProjectileCustomDataTag);
    void setHitDamage(CompoundTag throwableProjectileCustomDataTag, float hitDamage);

    float getInitialSpeed(CompoundTag throwableProjectileCustomDataTag);
    void setInitialSpeed(CompoundTag throwableProjectileCustomDataTag, float initialSpeed);

    boolean hasExtraStateTag(CompoundTag throwableProjectileCustomDataTag);
    @Nullable CompoundTag getExtraStateTag(CompoundTag throwableProjectileCustomDataTag);
    void setExtraStateTag(CompoundTag throwableProjectileCustomDataTag, CompoundTag extraStateTag);

    // --------ValueInput / ValueOutput--------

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
