package dev.xcolorful.cgctactical.core.api.throwable.projectile.impact;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;

public interface IThrowableProjectileImpactRuntime {

    void preImpactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                       IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    void impactTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                    IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    /**
     * 投掷物受击时调用
     *
     * @return true 表示拦截本次伤害并交由投掷物自身处理；false 则继续默认受击流程
     */
    @NeedHumanReview
    @PureAiGenerated
    boolean onHurt(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile,
                   DamageSource damageSource, float amount);

    /**
     * 释放投掷物效果
     * <ul>
     *     <li>在生命周期结束时调用该方法</li>
     *     <li>如需在运动过程中释放的效果，应挂在 tick 过程并自行内建方法，目前不作为统一的 runtime 方法</li>
     * </ul>
     */
    void releaseImpact(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);
}
