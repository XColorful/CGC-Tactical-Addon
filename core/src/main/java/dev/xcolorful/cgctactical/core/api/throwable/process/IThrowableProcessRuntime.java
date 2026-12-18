package dev.xcolorful.cgctactical.core.api.throwable.process;

import dev.xcolorful.cgctactical.core.api.entity.CombatantProperty;
import dev.xcolorful.cgctactical.core.api.entity.ILivingCombatant;
import dev.xcolorful.cgctactical.core.api.item.IThrowable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface IThrowableProcessRuntime {

    /**
     * 使用投掷物时每个 tick 调用，对应原版 {@code Item#onUseTick}
     */
    void tickUse(CombatantProperty combatantProperty,
                 @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                 ILivingCombatant iLivingCombatant, LivingEntity livingCombatant);
}
