package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

public interface IThrowableProjectileGetter {

    static @Nullable IThrowableProjectile fromEntity(@Nullable Entity throwableProjectile) {
        if (throwableProjectile == null) return null;
        return throwableProjectile instanceof IThrowableProjectile iThrowableProjectile ? iThrowableProjectile : null;
    }
    static @Nullable IThrowableProjectile fromThrowableProjectile(ThrowableProjectile throwableProjectile) {
        return throwableProjectile;
    }
}
