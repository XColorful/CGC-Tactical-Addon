```java
package dev.xcolorful.cgctactical.core.api.throwable;

public interface IThrowableMainManager extends IThrowableSubManager {
    boolean registerRuntimeGroup(ThrowableManagerGroup throwableManagerGroup);
    @NotNull ThrowableManagerGroup getManagerGroup(String managerGroupTag);

    default @NotNull ThrowableManagerGroup getManagerGroup(IThrowable iThrowable, ItemStack throwableItem) {
        return this.getManagerGroup(iThrowable.getManagerGroupTag(throwableItem));
    }
    default IThrowableImpactManager getThrowableImpactManager(IThrowable iThrowable, ItemStack throwableItem) {
        return this.getManagerGroup(iThrowable.getManagerGroupTag(throwableItem)).throwableImpactManager();
    }
    default IThrowableProcessManager getThrowableProcessManager(IThrowable iThrowable, ItemStack throwableItem) {
        return this.getManagerGroup(iThrowable.getManagerGroupTag(throwableItem)).throwableProcessManager();
    }
}
```
