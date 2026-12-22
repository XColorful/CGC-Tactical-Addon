package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IThrowableProjectileDataAccess extends IThrowableProjectileNBTAccess,
        IThrowableProjectileStateAccess {

    @Nullable String getManagerGroupTag(Entity throwableProjectile);
    void setManagerGroupTag(Entity throwableProjectile, @Nullable String managerGroupTag);

    /**
     * 获取投掷物资源位置，如不存在则返回 {@link ResourceTag#NULL_LOCATION}
     */
    @NotNull ResourceLocation getThrowableLocation(Entity throwableProjectile);
    void setThrowableLocation(Entity throwableProjectile, ResourceLocation throwableLocation);

    /**
     * 获取NBT指定的ThrowableDisplay，如无则返回 {@link ResourceTag#NULL_LOCATION}
     */
    @NotNull ResourceLocation getThrowableDisplayLocation(Entity throwableProjectile);
    void setThrowableDisplayLocation(Entity throwableProjectile, ResourceLocation throwableDisplayLocation);

    boolean hasExtraDataTag(Entity throwableProjectile);
    @Nullable CompoundTag getExtraDataTag(Entity throwableProjectile);
    void setExtraDataTag(Entity throwableProjectile, CompoundTag extraDataTag);
}
