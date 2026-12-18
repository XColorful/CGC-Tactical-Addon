package dev.xcolorful.cgctactical.neoforge.mixin.item;

import dev.xcolorful.cgctactical.core.api.item.ITacticalItem;
import dev.xcolorful.cgctactical.core.api.item.tactical.ITacticalItemGetter;
import dev.xcolorful.cgctactical.core.item.throwable.ThrowableItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ThrowableItem.class)
public abstract class ThrowableItemMixin extends Item {

    public ThrowableItemMixin(Item.Properties properties) {
        super(properties);
    }

    // --------IItemExtension--------

    @Deprecated(since = "1.21.1neoforge")
//    @Override
    public int getMaxStackSize(ItemStack throwableItem) {
        @Nullable ITacticalItem iTacticalItem = ITacticalItemGetter.fromItemStack(throwableItem);
        if (iTacticalItem == null) return 1;

        return iTacticalItem.getTacticalMaxStackSize(throwableItem);
    }
}
