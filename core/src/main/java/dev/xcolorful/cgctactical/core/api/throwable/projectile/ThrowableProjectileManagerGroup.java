package dev.xcolorful.cgctactical.core.api.throwable.projectile;

import dev.xcolorful.cgctactical.core.api.throwable.projectile.effect.IThrowableProjectileEffectManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.impact.IThrowableProjectileImpactManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessManager;
import org.jetbrains.annotations.NotNull;

public record ThrowableProjectileManagerGroup(String managerGroupTag,
                                              @NotNull IThrowableProjectileEffectManager projectileEffectManager,
                                              @NotNull IThrowableProjectileImpactManager projectileImpactManager,
                                              @NotNull IThrowableProjectilePhysicsManager projectilePhysicsManager,
                                              @NotNull IThrowableProjectileProcessManager projectileProcessManager) {
}
