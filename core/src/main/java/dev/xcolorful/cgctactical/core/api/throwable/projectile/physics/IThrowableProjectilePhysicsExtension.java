package dev.xcolorful.cgctactical.core.api.throwable.projectile.physics;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;

public interface IThrowableProjectilePhysicsExtension {

    /**
     * 根据投掷者旋转角度设置投掷物初始运动状态
     * <ul>
     *     实现应完成以下处理：
     *     <li>根据投掷方向计算投掷物初始速度</li>
     *     <li>根据初始速度同步投掷物朝向</li>
     *     <li>初始化投掷物旋转缓存，保证渲染插值正常</li>
     *     <li>继承投掷者自身移动速度</li>
     * </ul>
     *
     * @param thrower  投掷投掷物的实体
     * @param projectile 投掷出的投掷物
     * @param xRot     垂直旋转角度
     * @param yRot     水平旋转角度
     * @param pow      投掷物初速度
     * @param spreadOffset 投掷物散布偏移
     */
    void shootFromRotation(Entity thrower, @NotNull Projectile projectile,
                           float xRot, float yRot, float pow,
                           Vec2 spreadOffset);
}
