package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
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
    @NotNull Identifier getThrowableLocation(Entity throwableProjectile);
    void setThrowableLocation(Entity throwableProjectile, Identifier throwableLocation);

    /**
     * 获取NBT指定的ThrowableDisplay，如无则返回 {@link ResourceTag#NULL_LOCATION}
     */
    @NotNull Identifier getThrowableDisplayLocation(Entity throwableProjectile);
    void setThrowableDisplayLocation(Entity throwableProjectile, Identifier throwableDisplayLocation);

    boolean hasExtraDataTag(Entity throwableProjectile);
    @Nullable CompoundTag getExtraDataTag(Entity throwableProjectile);
    void setExtraDataTag(Entity throwableProjectile, CompoundTag extraDataTag);
}
