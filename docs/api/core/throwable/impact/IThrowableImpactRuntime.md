```java
package dev.xcolorful.cgctactical.core.api.throwable.impact;

public interface IThrowableImpactRuntime {

    /**
     * 松开使用投掷物时调用，对应原版 {@code Item#releaseUsing}
     */
    void releaseUsing(CombatantProperty combatantProperty,
                      @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                      ILivingCombatant iLivingCombatant, LivingEntity livingCombatant);

    /**
     * 投掷投掷物时调用
     */
    void throwItem(CombatantProperty combatantProperty,
                   @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                   ILivingCombatant iLivingCombatant, LivingEntity livingCombatant);
}
```
