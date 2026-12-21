package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.IThrowableProjectileRuntime;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@NeedHumanReview
@PureAiGenerated
public interface IThrowableProjectile extends IThrowableProjectileRuntime,
        IThrowableProjectileDataAccess {

    /**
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
