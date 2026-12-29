package dev.xcolorful.cgctactical.client.renderer.camera;

import dev.xcolorful.cgctactical.client.config.RenderConfig;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.network.message.world.S2CMessageNearbyExplosion;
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
import org.jetbrains.annotations.Nullable;

@NeedHumanReview
@PureAiGenerated
public class ScreenShakeHandler implements IEventHandler {
    private static class ScreenShakeHandlerHolder {
        private static final ScreenShakeHandler INSTANCE = new ScreenShakeHandler();
    }
    public static ScreenShakeHandler get() {
        return ScreenShakeHandlerHolder.INSTANCE;
    }
    protected ScreenShakeHandler() {}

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
    private double shakeRadius = 0;
    private double shakeAmplitude = 0;
    private Vec3 shakePos = Vec3.ZERO;
    private double shakeType = 0;

    public void onNearbyExplosion(S2CMessageNearbyExplosion message) {
        Minecraft mc = Minecraft.getInstance();
        @Nullable LocalPlayer player = mc.player;
        if (player == null || player.isSpectator()) return;

        float shakeStrength = RenderConfig.EXPLODE_SCREEN_SHAKE_MULTIPLIER.get().floatValue();
        if (shakeStrength <= 0) return;

        this.shakeTime = message.time();
        this.shakeRadius = message.radius();
        this.shakeAmplitude = message.amplitude() * Mth.DEG_TO_RAD * shakeStrength;
        this.shakePos = message.position();
        this.shakeType = 2 * (Math.random() - 0.5);
    }

    private void onComputeCameraAngles(IComputeCameraAnglesEvent event) {
        Entity entity = ClientRenderUtils.getEntity(event.getCamera());
        if (!(entity instanceof LivingEntity)) return;

        LocalPlayer player = Minecraft.getInstance().player;

        float yaw = event.getYaw();
        float pitch = event.getPitch();
        float roll = event.getRoll();

        // 与 LRTactical 一致：在镜头事件中随 partialTick 线性衰减持续时间
        this.shakeTime = Mth.lerp(0.05 * event.getPartialTick(), this.shakeTime, 0);
        if (player == null || this.shakeTime <= 0) return;

        float shakeRadiusAmplitude = (float) Mth.clamp(
                1 - player.position().distanceTo(this.shakePos) / this.shakeRadius, 0, 1);
        boolean onVehicle = player.getVehicle() != null;
        double f = this.shakeTime * Mth.sin(0.5 * Math.PI * this.shakeTime)
                * this.shakeAmplitude * shakeRadiusAmplitude * (onVehicle ? 0.1 : 1);

        if (this.shakeType > 0) {
            event.setYaw((float) (yaw + f * this.shakeType));
            event.setPitch((float) (pitch - f * this.shakeType));
            event.setRoll((float) (roll - f));
        } else {
            event.setYaw((float) (yaw - f * this.shakeType));
            event.setPitch((float) (pitch + f * this.shakeType));
            event.setRoll((float) (roll + f));
        }
    }
}
