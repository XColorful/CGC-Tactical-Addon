package dev.xcolorful.cgctactical.core.throwable.impact;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.entity.CombatantProperty;
import dev.xcolorful.cgctactical.core.api.entity.ILivingCombatant;
import dev.xcolorful.cgctactical.core.api.item.IThrowable;
import dev.xcolorful.cgctactical.core.api.resource.ResourceApi;
import dev.xcolorful.cgctactical.core.api.throwable.impact.IThrowableImpactManager;
import dev.xcolorful.cgctactical.core.config.SyncConfig;
import dev.xcolorful.cgctactical.core.developer.PlannedRefactor;
import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import dev.xcolorful.cgctactical.core.init.registry.ModEntities;
import dev.xcolorful.cgctactical.core.resource.data.data.ThrowableData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ThrowableImpactManager implements IThrowableImpactManager {
    public static final ThrowableImpactManager INSTANCE = new ThrowableImpactManager();

    protected ThrowableImpactManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableImpactManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableImpactRuntime--------

    @Override
    public void releaseUsing(CombatantProperty combatantProperty,
                             @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                             ILivingCombatant iLivingCombatant, LivingEntity livingCombatant) {
        var throwableLocation = iThrowable.getThrowableLocation(throwableItem);
        @Nullable ThrowableIndexInstance throwableIndexInstance = ResourceApi.getThrowableIndexInstance(throwableLocation);
        if (throwableIndexInstance == null) return;

        ThrowableData throwableData = throwableIndexInstance.getThrowableData();
        if (livingCombatant.getTicksUsingItem() < throwableData.getPrepareTime()) return;
        if (livingCombatant.level().isClientSide()) return;

        this.throwItem(combatantProperty, iThrowable, throwableItem, iLivingCombatant, livingCombatant);
    }
    @Override
    @dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview
    public void throwItem(CombatantProperty combatantProperty,
                          @NotNull IThrowable iThrowable, @NotNull ItemStack throwableItem,
                          ILivingCombatant iLivingCombatant, LivingEntity livingCombatant) {
        var throwableLocation = iThrowable.getThrowableLocation(throwableItem);
        @Nullable ThrowableIndexInstance throwableIndexInstance = ResourceApi.getThrowableIndexInstance(throwableLocation);
        if (throwableIndexInstance == null) return;

        ThrowableData throwableData = throwableIndexInstance.getThrowableData();
        @NotNull var throwableDisplayLocation = iThrowable.getThrowableDisplayLocation(throwableItem);

        // 生成投掷物实体并加入世界
        ThrowableProjectile throwableProjectile = ThrowableProjectile.create(
                ModEntities.THROWABLE_PROJECTILE.get(),
                livingCombatant.level(),
                null,
                livingCombatant,
                throwableLocation, throwableDisplayLocation);

        float initialSpeed = throwableData.getInitialSpeed();
        if (livingCombatant.isCrouching()) {
            initialSpeed *= (float) (double) SyncConfig.CROUCHING_INIT_SPEED_PERCENT.get();
        }
        throwableProjectile.shootFromRotation(livingCombatant, throwableProjectile,
                livingCombatant.getXRot(), livingCombatant.getYRot(),
                initialSpeed, Vec2.ZERO);

        // 温雷扣减引信时长
        if (throwableData.isCookable()) {
            int newLife = throwableProjectile.getLifetimeTicks(throwableProjectile)
                    - (livingCombatant.getTicksUsingItem() - throwableData.getPrepareTime());
            throwableProjectile.setLifetimeTicks(throwableProjectile, Math.max(newLife, 0));
        }

        livingCombatant.level().addFreshEntity(throwableProjectile);

        @Nullable var cooldownCategory = throwableData.getCooldownCategoryLocation();
        if (cooldownCategory != null) {
            iLivingCombatant.cgctactical$setItemCooldown(cooldownCategory, throwableData.getCooldown());
        }
        if (PlannedRefactor.THROWABLE_COUNT) {}
        throwableItem.shrink(1);
    }
}
