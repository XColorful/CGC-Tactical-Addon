package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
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
}
