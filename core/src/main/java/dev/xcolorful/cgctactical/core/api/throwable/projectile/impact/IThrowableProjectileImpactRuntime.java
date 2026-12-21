package dev.xcolorful.cgctactical.core.api.throwable.projectile.impact;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import net.minecraft.world.entity.Entity;

public interface IThrowableProjectileImpactRuntime {

    void preImpactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                       IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    void impactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                    IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);
}
