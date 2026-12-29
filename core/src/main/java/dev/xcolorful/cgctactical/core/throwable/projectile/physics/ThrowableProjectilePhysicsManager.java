package dev.xcolorful.cgctactical.core.throwable.projectile.physics;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.physics.IThrowableProjectilePhysicsRuntime;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import dev.xcolorful.customgun.core.util.Mth;
import dev.xcolorful.customgun.core.util.RayTraceUtils;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class ThrowableProjectilePhysicsManager implements IThrowableProjectilePhysicsManager {
    public static final ThrowableProjectilePhysicsManager INSTANCE = new ThrowableProjectilePhysicsManager();

    /**
     * 构造投掷方向时使用的前向基准分量
     * <p>
     * 该值用于平衡散布偏移与前向方向的比例，不代表实际飞行距离
     * 在方向向量归一化后，仅影响散布角度大小
     */
    public static final double SPREAD_FORWARD_DISTANCE = 8.0D;

    protected ThrowableProjectilePhysicsManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProjectilePhysicsManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProjectilePhysicsRuntime--------

    @Override
    public void physicTick(IThrowableProjectileProcessRuntime.TickContext tickContext,
                           IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.startPos = throwableProjectile.position();
        tickContext.deltaMovement = throwableProjectile.getDeltaMovement();
        tickContext.endPos = tickContext.startPos.add(tickContext.deltaMovement);

        // ----Block射线检测----

        ClipContext context = new ClipContext(tickContext.startPos, tickContext.endPos, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, throwableProjectile);
        BlockHitResult blockHitResult = RayTraceUtils.BlockTrace.rayTraceBlocksWithFilter(
                throwableProjectile.level(),
                context.getFrom(),
                context.getTo(),
                (blockState, blockPos) -> context.getBlockShape(blockState, throwableProjectile.level(), blockPos),
                (fluidState, blockPos) -> context.getFluidShape(fluidState, throwableProjectile.level(), blockPos),
                blockState -> false
        );
        if (blockHitResult.getType() != HitResult.Type.MISS) {
            tickContext.endPos = blockHitResult.getLocation();
        }
        tickContext.blockHitResult = blockHitResult;

        // ----Entity射线检测----

        Entity owner = throwableProjectile instanceof Projectile projectile ? projectile.getOwner() : null;
        Entity vehicle = throwableProjectile.getVehicle();
        tickContext.entityHitResults = RayTraceUtils.EntityTrace.rayTraceEntities(
                throwableProjectile,
                owner,
                tickContext.startPos,
                tickContext.endPos,
                1.0,
                entity -> entity != null
                        && entity.isAlive()
                        && entity.isPickable()
                        && !entity.isSpectator()
                        && !entity.equals(owner)
                        && !entity.equals(vehicle),
                (entity, hitPos) -> new IThrowableProjectilePhysicsRuntime.EntityHitResult(entity, hitPos)
        );
    }

    @Override
    public void physicMove(IThrowableProjectileProcessRuntime.TickContext tickContext,
                           IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        if (throwableProjectile instanceof ThrowableProjectile projectile) {
            projectile.checkInsideBlocks();
        }
        Vec3 thisTickMovement = tickContext.deltaMovement;

        Entity _this = throwableProjectile;
        double x = thisTickMovement.x;
        double y = thisTickMovement.y;
        double z = thisTickMovement.z;
        double distance = thisTickMovement.horizontalDistance();
        throwableProjectile.setYRot((float) Math.toDegrees(Mth.atan2(x, z)));
        _this.setXRot((float) Math.toDegrees(Mth.atan2(y, distance)));
        // 初始朝向设置
        if (_this.xRotO == 0.0F && _this.yRotO == 0.0F) {
            _this.yRotO = _this.getYRot();
            _this.xRotO = _this.getXRot();
        }
        // 运动时的旋转（不包含自转）
        _this.setXRot(ThrowableProjectile.lerpRotation(_this.xRotO, _this.getXRot()));
        _this.setYRot(ThrowableProjectile.lerpRotation(_this.yRotO, _this.getYRot()));
        // 位置更新（endPos 已由 physicTick / impactTick 结算碰撞与弹跳）
        double nextPosX = tickContext.endPos.x;
        double nextPosY = tickContext.endPos.y;
        double nextPosZ = tickContext.endPos.z;
        // 阻力
        float drag = 0.99F;
        if (_this.isInWater()) {
            Level level = _this.level();
            for (int i = 0; i < 4; i++) {
                level.addParticle(ParticleTypes.BUBBLE,
                        nextPosX - x * 0.25D, nextPosY - y * 0.25D, nextPosZ - z * 0.25D,
                        x, y, z);
            }
            drag = 0.8F;
        }
        Vec3 nextMovement = thisTickMovement.scale(drag);
        if (!_this.isNoGravity()) {
            float gravity = iThrowableProjectile.getGravity(_this);
            nextMovement = nextMovement.add(0.0D, -gravity, 0.0D);
        }
        _this.setDeltaMovement(nextMovement);
        _this.setPos(nextPosX, nextPosY, nextPosZ);
        if (throwableProjectile instanceof ThrowableProjectile projectile) {
            projectile.applyEffectsFromBlocks();
        }

        tickContext.group.projectileEffectManager().moveEffect(tickContext, iThrowableProjectile, throwableProjectile);
    }

    // --------IThrowableProjectilePhysicsExtension--------

    @Override
    public void shootFromRotation(Entity thrower, @NotNull Projectile projectile, float xRot, float yRot, float pow, Vec2 spreadOffset) {
        // 根据散布和投掷角度计算投掷物方向
        Vec3 projectileDirection = new Vec3(spreadOffset.x, spreadOffset.y, SPREAD_FORWARD_DISTANCE)
                /*
                Minecraft 的 Vec3.xRot / Vec3.yRot 与视角向量旋转方向相反，需对 pitch/yaw 取反
                使方向对齐原版 Projectile.shootFromRotation 的 (-sin yaw cos pitch, -sin pitch, cos yaw cos pitch) 约定
                 */
                .xRot(-(xRot) * Mth.DEG_TO_RAD)
                .yRot(-(yRot) * Mth.DEG_TO_RAD);
        // 将方向向量转换为指定速度的投掷物速度
        Vec3 projectileVelocity = projectileDirection.normalize().scale(pow);

        // 根据速度方向同步投掷物实体朝向
        double horizontalDistance = projectileVelocity.horizontalDistance();
        projectile.setYRot((float) Math.toDegrees(Mth.atan2(projectileVelocity.x, projectileVelocity.z)));
        projectile.setXRot((float) Math.toDegrees(Mth.atan2(projectileVelocity.y, horizontalDistance)));

        // 初始化上一帧旋转，避免首帧插值异常
        projectile.yRotO = projectile.getYRot();
        projectile.xRotO = projectile.getXRot();

        // 叠加投掷者自身速度，继承移动惯性
        Vec3 throwerVelocity = thrower.getDeltaMovement();
        projectile.setDeltaMovement(
                projectileVelocity.add(
                        throwerVelocity.x,
                        thrower.onGround() ? 0 : throwerVelocity.y,
                        throwerVelocity.z
                )
        );
    }
}
