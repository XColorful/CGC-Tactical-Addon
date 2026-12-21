package dev.xcolorful.cgctactical.core.api.throwable.projectile.effect;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import net.minecraft.world.entity.Entity;

public interface IThrowableProjectileEffectRuntime {

    void impactEffect(IThrowableProjectileProcessRuntime.TickContext tickContext,
                      IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    void moveEffect(IThrowableProjectileProcessRuntime.TickContext tickContext,
                    IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);
}
