```java
package dev.xcolorful.cgctactical.core.api.throwable.process;

public interface IThrowableProcessRuntime {

    /**
     * 使用投掷物时每个 tick 调用，对应原版 {@code Item#onUseTick}
     */
    void tickUse(CombatantProperty combatantProperty,
                 @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                 ILivingCombatant iLivingCombatant, LivingEntity livingCombatant);
}
```
