package dev.xcolorful.cgctactical.core.api.throwable;

import dev.xcolorful.cgctactical.core.api.item.IThrowable;
import dev.xcolorful.cgctactical.core.api.throwable.impact.IThrowableImpactManager;
import dev.xcolorful.cgctactical.core.api.throwable.process.IThrowableProcessManager;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public interface IThrowableMainManager extends IThrowableSubManager {

    boolean registerRuntimeGroup(ThrowableManagerGroup throwableManagerGroup);

    @NotNull ThrowableManagerGroup getManagerGroup(String managerGroupTag);

    // --------便利方法--------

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
