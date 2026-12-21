package dev.xcolorful.cgctactical.core.item.throwable;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.entity.CombatantProperty;
import dev.xcolorful.cgctactical.core.api.entity.ILivingCombatant;
import dev.xcolorful.cgctactical.core.api.entity.combatant.ILivingCombatantGetter;
import dev.xcolorful.cgctactical.core.api.item.IThrowable;
import dev.xcolorful.cgctactical.core.api.item.throwable.ThrowableDataAccessor;
import dev.xcolorful.cgctactical.core.api.minecraft.item.ItemType;
import dev.xcolorful.cgctactical.core.api.resource.ResourceApi;
import dev.xcolorful.cgctactical.core.gui.tooltip.throwable.ThrowableTooltip;
import dev.xcolorful.cgctactical.core.init.registry.ModItems;
import dev.xcolorful.cgctactical.core.resource.data.index.ThrowableIndex;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class ThrowableItem extends Item implements IThrowable, ThrowableDataAccessor {

    protected ThrowableItem(Properties properties) {
        super(properties);
    }
    public ThrowableItem() {
        this(ModItems.CUSTOM_ITEM_PROPERTY.apply(ItemType.THROWABLE.getRegistryLocation()));
    }

    // --------Item--------

    @Override
    public @NotNull Component getName(@NotNull ItemStack throwableItem) {
        var throwableLocation = this.getThrowableLocation(throwableItem);
        @Nullable ThrowableIndexInstance throwableIndexInstance = ResourceApi.getThrowableIndexInstance(throwableLocation);
        if (throwableIndexInstance == null) return super.getName(throwableItem);

        ThrowableIndex throwableIndex = throwableIndexInstance.getPojo();
        return Component.translatable(throwableIndex.getNameLang());
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> // InteractionResult
    use(@NotNull Level level,
        @NotNull Player player,
        @NotNull InteractionHand hand) {

        if (hand == InteractionHand.OFF_HAND) {
            // [1.20.1, 1.21.4)
            return InteractionResultHolder.fail(player.getItemInHand(hand));

            // [1.21.4, )
//            return InteractionResult.FAIL;
        }

        ItemStack throwableItem = player.getItemInHand(hand);
        ILivingCombatant iLivingCombatant = ILivingCombatantGetter.cgctactical$fromLivingEntity(player);
        int cooldown = iLivingCombatant.cgctactical$getItemCooldown(throwableItem);
        if (cooldown <= 0) {
            player.startUsingItem(hand);
        }

        // [1.20.1, 1.21.4)
        return InteractionResultHolder.consume(throwableItem);

        // [1.21.4, )
//        return InteractionResult.CONSUME;
    }
    @Override
    public void onUseTick(@NotNull Level level,
                          @NotNull LivingEntity livingEntity, @NotNull ItemStack throwableItem,
                          int ticksRemaining) {
        ILivingCombatant iLivingCombatant = ILivingCombatantGetter.cgctactical$fromLivingEntity(livingEntity);
        this.tickUse(iLivingCombatant.cgctactical$getCombatantProperty(),
                this, throwableItem, iLivingCombatant, livingEntity);
    }
    @Override
    public void releaseUsing(@NotNull ItemStack throwableItem,
                             @NotNull Level level,
                             @NotNull LivingEntity livingEntity,
                             int remainingTime) {
        ILivingCombatant iLivingCombatant = ILivingCombatantGetter.cgctactical$fromLivingEntity(livingEntity);
        this.releaseUsing(iLivingCombatant.cgctactical$getCombatantProperty(),
                this, throwableItem, iLivingCombatant, livingEntity);

        // [1.21.4, )
//        return true;
    }

    @Override
    public int getUseDuration(@NotNull ItemStack throwableItem) {
        return 20 * 999;
    }

    /**
     * 获取供客户端使用的 Tooltip 信息
     */
    @Override
    public @NotNull Optional<TooltipComponent> getTooltipImage(@NotNull ItemStack throwableItem) {
        return Optional.ofNullable(ThrowableTooltip.fromItem(throwableItem));
    }

    @Override
    public @NotNull UseAnim getUseAnimation(@NotNull ItemStack throwableItem) {
        return UseAnim.BOW;
    }

    // --------IThrowableRuntime--------

    // ----IThrowableImpactRuntime----
    @Override public void releaseUsing(CombatantProperty combatantProperty, @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem, ILivingCombatant iLivingCombatant, LivingEntity livingCombatant) {
        CgcTactical.getThrowableManager().getManagerGroup(this.getManagerGroupTag(throwableItem))
                .throwableImpactManager()
                .releaseUsing(combatantProperty, iThrowable, throwableItem, iLivingCombatant, livingCombatant);
    }
    @Override public void throwItem(CombatantProperty combatantProperty, @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem, ILivingCombatant iLivingCombatant, LivingEntity livingCombatant) {
        CgcTactical.getThrowableManager().getManagerGroup(this.getManagerGroupTag(throwableItem))
                .throwableImpactManager()
                .throwItem(combatantProperty, iThrowable, throwableItem, iLivingCombatant, livingCombatant);
    }
    // ----IThrowableProcessRuntime----
    @Override public void tickUse(CombatantProperty combatantProperty, @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem, ILivingCombatant iLivingCombatant, LivingEntity livingCombatant) {
        CgcTactical.getThrowableManager().getManagerGroup(this.getManagerGroupTag(throwableItem))
                .throwableProcessManager()
                .tickUse(combatantProperty, iThrowable, throwableItem, iLivingCombatant, livingCombatant);
    }
}
