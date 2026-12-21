package dev.xcolorful.cgctactical.core.api.throwable.projectile.physics;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public interface IThrowableProjectilePhysicsRuntime extends IThrowableProjectilePhysicsExtension {

    void physicTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                    IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    void physicMove(IThrowableProjectileProcessRuntime.TickContext tickContext,
                    IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    record EntityHitResult(Entity entity,
                           Vec3 hitPos) {
    }
}
