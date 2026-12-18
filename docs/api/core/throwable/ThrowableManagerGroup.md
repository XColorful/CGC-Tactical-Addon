```java
package dev.xcolorful.cgctactical.core.api.throwable;

public record ThrowableManagerGroup(String managerGroupTag,
                                    @NotNull IThrowableImpactManager throwableImpactManager,
                                    @NotNull IThrowableProcessManager throwableProcessManager) {
}
```
