package dev.xcolorful.cgctactical.core.throwable.projectile.process;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessManager;
import net.minecraft.world.entity.Entity;

@NeedHumanReview
@PureAiGenerated
public class ThrowableProjectileProcessManager implements IThrowableProjectileProcessManager {
    public static final ThrowableProjectileProcessManager INSTANCE = new ThrowableProjectileProcessManager();

    protected ThrowableProjectileProcessManager() {}
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProjectileProcessManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProjectileProcessManager

    @Override
    public void processTick(TickContext tickContext,
                            IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        // 预Impact
        iThrowableProjectile.preImpactTick(tickContext, iThrowableProjectile, throwableProjectile);
        if (throwableProjectile.isRemoved()) return;

        // 移动时Impact
        iThrowableProjectile.physicTick(tickContext, iThrowableProjectile, throwableProjectile);
        iThrowableProjectile.impactTick(tickContext, iThrowableProjectile, throwableProjectile);
        if (throwableProjectile.isRemoved()) return;

        // 移动 (执行)
        iThrowableProjectile.physicMove(tickContext, iThrowableProjectile, throwableProjectile);

        // 生命周期
        int lifetimeTicks = iThrowableProjectile.getLifetimeTicks(throwableProjectile) - 1;
        if (lifetimeTicks > 0) {
            if (tickContext.logicalSide.isServer()) {
                iThrowableProjectile.setLifetimeTicks(throwableProjectile, lifetimeTicks);
            }
        } else {
            throwableProjectile.discard();
        }
    }
}
