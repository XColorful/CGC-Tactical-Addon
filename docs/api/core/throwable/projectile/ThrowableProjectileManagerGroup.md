```java
package dev.xcolorful.cgctactical.core.api.throwable.projectile;

public record ThrowableProjectileManagerGroup(String managerGroupTag,
                                              @NotNull IThrowableProjectileEffectManager projectileEffectManager,
                                              @NotNull IThrowableProjectileImpactManager projectileImpactManager,
                                              @NotNull IThrowableProjectilePhysicsManager projectilePhysicsManager,
                                              @NotNull IThrowableProjectileProcessManager projectileProcessManager) {
}
```
