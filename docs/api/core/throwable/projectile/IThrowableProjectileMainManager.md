```java
package dev.xcolorful.cgctactical.core.api.throwable.projectile;

public interface IThrowableProjectileMainManager extends IThrowableProjectileSubManager {
    boolean registerRuntimeGroup(ThrowableProjectileManagerGroup throwableProjectileManagerGroup);
    @NotNull ThrowableProjectileManagerGroup getProjectileManagerGroup(String managerGroupTag);
}
```
