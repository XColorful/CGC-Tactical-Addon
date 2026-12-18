package dev.xcolorful.cgctactical.core.api.throwable.impact;

import dev.xcolorful.cgctactical.core.api.entity.CombatantProperty;
import dev.xcolorful.cgctactical.core.api.entity.ILivingCombatant;
import dev.xcolorful.cgctactical.core.api.item.IThrowable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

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
