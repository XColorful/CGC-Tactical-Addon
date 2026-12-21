package dev.xcolorful.cgctactical.core.throwable.projectile.effect;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.effect.IThrowableProjectileEffectManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import net.minecraft.world.entity.Entity;

@NeedHumanReview
@PureAiGenerated
public class ThrowableProjectileEffectManager implements IThrowableProjectileEffectManager {
    public static final ThrowableProjectileEffectManager INSTANCE = new ThrowableProjectileEffectManager();

    protected ThrowableProjectileEffectManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProjectileEffectManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProjectileEffectRuntime--------

    @Override
    public void impactEffect(IThrowableProjectileProcessRuntime.TickContext tickContext,
                             IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        if (tickContext.logicalSide.isClient()) return;
        // ----仅逻辑服务端执行----

        // TODO 撞击粒子/音效
    }

    @Override
    public void moveEffect(IThrowableProjectileProcessRuntime.TickContext tickContext,
                           IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        if (tickContext.logicalSide.isServer()) return;
        // ----仅逻辑客户端执行----

        // TODO 尾迹/烟雾粒子
    }
}
