package dev.xcolorful.cgctactical.core.api.entity;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectileDataAccess;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.IThrowableProjectileRuntime;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.customgun.core.api.entity.ILivingShooter;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
文档译名：投射物 (XiaoColorful译); 否决译名：投掷物实体
 */
public interface IThrowableProjectile extends IThrowableProjectileRuntime,
        IThrowableProjectileDataAccess {

    /**
     * <ul>
     *     <li>虽然 {@link ILivingCombatant} 跟 {@link ILivingShooter} 都挂在 {@link LivingEntity} 级别，但是两接口本身不耦合</li>
     *     <li>因此默认实现还是取眼睛位置</li>
     * </ul>
     * @return 投掷物出生位置
     */
    default @NotNull Vec3 getProjectileSpawnPos(@Nullable LivingEntity livingThrower) {
        if (livingThrower != null) {
            return livingThrower.getEyePosition();
        }
        return Vec3.ZERO;
    }

    // --------Getter & Setter--------

    @Nullable ThrowableIndexInstance getThrowableIndexInstanceCache();
    void setThrowableIndexInstanceCache(@Nullable ThrowableIndexInstance cache);
}
