package dev.xcolorful.cgctactical.core.throwable.process;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.entity.CombatantProperty;
import dev.xcolorful.cgctactical.core.api.entity.ILivingCombatant;
import dev.xcolorful.cgctactical.core.api.item.IThrowable;
import dev.xcolorful.cgctactical.core.api.resource.ResourceApi;
import dev.xcolorful.cgctactical.core.api.throwable.process.IThrowableProcessManager;
import dev.xcolorful.cgctactical.core.resource.data.data.ThrowableData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ThrowableProcessManager implements IThrowableProcessManager {
    public static final ThrowableProcessManager INSTANCE = new ThrowableProcessManager();

    protected ThrowableProcessManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProcessManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProcessRuntime--------

    @Override
    public void tickUse(CombatantProperty combatantProperty,
                        @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                        ILivingCombatant iLivingCombatant, LivingEntity livingCombatant) {
        var throwableLocation = iThrowable.getThrowableLocation(throwableItem);
        @Nullable ThrowableIndexInstance throwableIndexInstance = ResourceApi.getThrowableIndexInstance(throwableLocation);
        if (throwableIndexInstance == null) return;

        ThrowableData throwableData = throwableIndexInstance.getThrowableData();
        if (!throwableData.isCookable()) return;
        int cookTime = throwableData.getPrepareTime() + throwableData.getEntityData().getLifeTime();
        if (livingCombatant.getTicksUsingItem() < cookTime) return;
        if (livingCombatant.level().isClientSide()) return;

        iThrowable.throwItem(combatantProperty, iThrowable, throwableItem, iLivingCombatant, livingCombatant);
        livingCombatant.stopUsingItem();
    }
}
