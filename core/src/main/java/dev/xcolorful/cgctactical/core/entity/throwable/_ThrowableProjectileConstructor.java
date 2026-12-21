package dev.xcolorful.cgctactical.core.entity.throwable;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.resource.data.data.ThrowableData;
import dev.xcolorful.cgctactical.core.resource.data.data.throwable._EntityData;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@NeedHumanReview
@PureAiGenerated
public class _ThrowableProjectileConstructor {

    /**
     * 构造各成员变量初值 (原模组构造函数那一大坨东西)
     */
    @ApiStatus.Internal
    protected static void constructInitData(ThrowableProjectile _this) {
        @Nullable ThrowableIndexInstance throwableIndexInstance = _this.getThrowableIndexInstanceCache();
        if (throwableIndexInstance == null) {
            return;
        }

        // ----初值设置----

        ThrowableData throwableData = throwableIndexInstance.getThrowableData();
        _EntityData entityData = throwableData.getEntityData();
        _this.stateCache.lifetimeTicks = entityData.getLifeTime();
        _this.stateCache.gravity = entityData.getGravity();
        _this.stateCache.shouldBounce = entityData.isShouldBounce();
        _this.stateCache.brokeOnGround = entityData.isBrokeOnGround();
        _this.stateCache.bounceFactor = entityData.getBounceFactor();
        _this.stateCache.hitDamage = entityData.getHitDamage();
        _this.stateCache.initialSpeed = throwableData.getInitialSpeed();
    }
}
