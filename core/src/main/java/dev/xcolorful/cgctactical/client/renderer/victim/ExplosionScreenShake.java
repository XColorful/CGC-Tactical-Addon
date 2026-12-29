package dev.xcolorful.cgctactical.client.renderer.victim;

import dev.xcolorful.cgctactical.client.config.RenderConfig;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.developer.PlannedRefactor;
import dev.xcolorful.customgun.client.api.event.IComputeCameraAnglesEvent;
import dev.xcolorful.customgun.client.util.ClientRenderUtils;
import dev.xcolorful.customgun.core.api.event.EventType;
import dev.xcolorful.customgun.core.api.event.IEvent;
import dev.xcolorful.customgun.core.api.event.IEventHandler;
import dev.xcolorful.customgun.core.util.Mth;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

@PureAiGenerated
public class ExplosionScreenShake implements IEventHandler {
    private static class ScreenShakeHandlerHolder {
        private static final ExplosionScreenShake INSTANCE = new ExplosionScreenShake();
    }
    public static ExplosionScreenShake get() {
        return ScreenShakeHandlerHolder.INSTANCE;
    }
    protected ExplosionScreenShake() {}

    @Override public String getEventHandlerName() {
        return this.getClass().getName();
    }

    @Override
    public void handleEvent(EventType eventType, IEvent event) {
        switch (eventType) {
            case COMPUTE_CAMERA_ANGLES_EVENT -> onComputeCameraAngles((IComputeCameraAnglesEvent) event);
            default -> onReceiveWrongEvent(eventType);
        }
    }

    private double shakeTime = 0;
    private double shakeStartTime = 0;
    private double shakeRadius = 0;
    private double shakeAmplitude = 0;
    private Vec3 shakePos = Vec3.ZERO;
    private double shakeOffset = 0;

    /**
     * 新的会覆盖上一次的
     * TODO 随机偏移改到服务端，加参数（目前为 ±0.85 ±0.15）
     */
    public void onNearbyExplosion(float shakeTime, float radius, float amplitude, Vec3 position) {
        float shakeStrength = RenderConfig.EXPLODE_SCREEN_SHAKE_MULTIPLIER.get().floatValue();
        if (shakeStrength <= 0) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null) return;

        this.shakeTime = shakeTime;
        this.shakeStartTime = mc.level.getGameTime() + ClientRenderUtils.getRenderFrameTime();
        this.shakeRadius = radius;
        this.shakeAmplitude = amplitude * Mth.DEG_TO_RAD * shakeStrength;
        this.shakePos = position;
        if (PlannedRefactor.EXPLOSION_SHAKE_OFFSET) {}
        double random = Math.random();
        this.shakeOffset = random < 0.5 ? -Mth.lerp(random * 2, 0.7, 1.0) : Mth.lerp((random - 0.5) * 2, 0.7, 1.0);
    }

    private void onComputeCameraAngles(IComputeCameraAnglesEvent event) {
        Entity entity = ClientRenderUtils.getEntity(event.getCamera());
        if (!(entity instanceof LivingEntity)) return;

        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || player.isSpectator()) return;

        // 按游戏时间线性衰减，避免帧率影响
        double gameTime = player.level().getGameTime() + event.getPartialTick();
        double currentShakeTime = this.shakeTime - (gameTime - this.shakeStartTime);
        if (currentShakeTime <= 0) return;

        float yaw = event.getYaw();
        float pitch = event.getPitch();
        float roll = event.getRoll();

        float shakeRadiusAmplitude = (float) Mth.clamp(1 - player.position().distanceTo(this.shakePos) / this.shakeRadius, 0, 1);
        boolean onVehicle = player.getVehicle() != null;
        double f = currentShakeTime * Mth.sin(0.5 * Math.PI * currentShakeTime)
                * this.shakeAmplitude * shakeRadiusAmplitude * (onVehicle ? 0.1 : 1);

        if (this.shakeOffset > 0) {
            event.setYaw((float) (yaw + f * this.shakeOffset));
            event.setPitch((float) (pitch - f * this.shakeOffset));
            event.setRoll((float) (roll - f));
        } else {
            event.setYaw((float) (yaw - f * this.shakeOffset));
            event.setPitch((float) (pitch + f * this.shakeOffset));
            event.setRoll((float) (roll + f));
        }
    }
}
