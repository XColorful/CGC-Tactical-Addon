package dev.xcolorful.cgctactical.core.api.throwable.projectile.process;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.ThrowableProjectileManagerGroup;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsRuntime;
import dev.xcolorful.customgun.core.api.common.McLogicalSide;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public interface IThrowableProjectileProcessRuntime {

    void processTick(TickContext tickContext,
                     IThrowableProjectile iThrowableProjectile, Entity throwableProjectile);

    final class TickContext {
        public final ThrowableProjectileManagerGroup group;
        public final McLogicalSide logicalSide;
        // ----physicTick----
        public Vec3 startPos;
        public Vec3 deltaMovement;
        public Vec3 endPos;
        public BlockHitResult blockHitResult;
        public List<IThrowableProjectilePhysicsRuntime.EntityHitResult> entityHitResults;

        public TickContext(ThrowableProjectileManagerGroup group, McLogicalSide logicalSide) {
            this.group = group;
            this.logicalSide = logicalSide;
        }
    }
}
