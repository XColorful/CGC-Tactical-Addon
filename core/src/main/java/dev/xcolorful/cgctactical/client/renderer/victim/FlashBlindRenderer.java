package dev.xcolorful.cgctactical.client.renderer.victim;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.xcolorful.cgctactical.client.config.RenderConfig;
import dev.xcolorful.cgctactical.core.api.minecraft.texture.CustomTexture;
import dev.xcolorful.cgctactical.core.init.registry.ModEffects;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.client.api.event.IRenderGuiEvent;
import dev.xcolorful.customgun.client.api.event.IRenderLevelStageEvent;
import dev.xcolorful.customgun.client.api.event.ISubmitCustomGeometryEvent;
import dev.xcolorful.customgun.client.init.registry.ClientRenderRegistry;
import dev.xcolorful.customgun.client.renderer.level.Shape3D;
import dev.xcolorful.customgun.client.util.ClientGuiUtils;
import dev.xcolorful.customgun.client.util.ClientRenderUtils;
import dev.xcolorful.customgun.core.api.event.EventType;
import dev.xcolorful.customgun.core.api.event.IEvent;
import dev.xcolorful.customgun.core.api.event.IEventHandler;
import dev.xcolorful.customgun.core.api.minecraft.Color64;
import dev.xcolorful.customgun.core.util.ColorUtils;
import dev.xcolorful.customgun.core.util.Mth;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

public class FlashBlindRenderer  implements IEventHandler {
    private static class FlashBlindRendererHolder {
        private static final FlashBlindRenderer INSTANCE = new FlashBlindRenderer();
    }
    public static FlashBlindRenderer get() {
        return FlashBlindRendererHolder.INSTANCE;
    }
    protected FlashBlindRenderer() {}

    private @Nullable Matrix4f currentZoneMatrix;
    private @Nullable VertexConsumer consumer;

    @Override public String getEventHandlerName() {
        return this.getClass().getName();
    }
    @Override
    public void handleEvent(EventType eventType, IEvent event) {
        switch (eventType) {
            case RENDER_TRANSLUCENT_EVENT -> {
                onAfterTranslucent((IRenderLevelStageEvent) event);
            }
            case SUBMIT_CUSTOM_GEOMETRY_EVENT -> {
                onSubmitCustomGeometry((ISubmitCustomGeometryEvent) event);
            }
            case RENDER_GUI_EVENT -> {
                onRenderGui((IRenderGuiEvent) event);
            }
            default -> {
                onReceiveWrongEvent(eventType);
            }
        }
    }

    private void onAfterTranslucent(IRenderLevelStageEvent event) {
        // [1.20.1, 26.2)
//        this.renderFlashBlind(event);
        // [26.2, )
        onReceiveWrongEvent(event.getType());
    }
    private void onSubmitCustomGeometry(ISubmitCustomGeometryEvent event) {
        // [1.20.1, 26.2)
//        onReceiveWrongEvent(event.getType());
        // [26.2, )
        this.renderFlashBlind(event);
    }
    private void onRenderGui(IRenderGuiEvent event) {
        renderFlashBlindGui(event);
    }

    /**
     * @return 本地玩家的 {@link ModEffects#BLIND} 剩余效果时长；无限时长返回 {@link Integer#MAX_VALUE}
     */
    public static int getBlindDuration(Minecraft mc) {
        // 客户端只同步本地玩家的效果，旁观附身时相机实体的效果取不到
        @Nullable LocalPlayer localPlayer = mc.player;
        if (localPlayer == null) return 0;

        @Nullable var blindEffectType = CustomGun.getMcRegistry().getMobEffect_orHolder(ModEffects.BLIND.getRegistryName());
        if (blindEffectType == null) return 0;

        @Nullable MobEffectInstance blindEffect = localPlayer.getEffect(blindEffectType);
        if (blindEffect == null) return 0;

        // 无限时长 getDuration() 为 -1，按最大值保持不透明
        if (blindEffect.isInfiniteDuration()) return Integer.MAX_VALUE;
        return blindEffect.getDuration();
    }
    /**
     * TODO 可以加个attribute加强淡出时间，目前硬编码5秒
     */
    public static final int BLIND_FADE_DURATION = 20 * 5;
    /**
     * 原版药水效果从倒数10秒开始闪烁，但是显然不会闪那么久
     * @param blindDuration {@link #getBlindDuration}
     * @return 三次平滑插值（Smoothstep）淡出的alpha值，范围 [0, 1]
     */
    public static float getBlindTransparency(int blindDuration, float partialTick) {
        if (blindDuration <= 0) return 0;

        if (blindDuration > BLIND_FADE_DURATION) return 1.0f;

        float remainingTime = blindDuration - partialTick;
        float t = Mth.clamp(remainingTime / BLIND_FADE_DURATION, 0.0f, 1.0f);
        // f(t) = 3t^2 - 2 t^3
        return t * t * (3.0f - 2.0f * t);
    }

    /**
     * @return 闪光颜色，不含alpha通道
     */
    public static int getFlashBlindColor() {
        // mixin注入点
        Color64 color = RenderConfig.BLACK_FLASH.get() ? Color64._000000 : Color64._FFFFFF;
        return color.getRGB();
    }
    /**
     * 包围摄像机的正方体半边长，第一/第三人称都以相机为中心
     */
    public static final float FLASH_CUBE_DIMENSION = 0.2F;
    /**
     * 渲染闪光效果
     */
    private void renderFlashBlind(ISubmitCustomGeometryEvent event) {
        Minecraft mc = Minecraft.getInstance();
        int blindDuration = getBlindDuration(mc);
        if (blindDuration <= 0) return;

        Vec3 cameraPos = event.getCamera_getPosition();
        float partialTick = event.getPartialTick();

        int rgb = getFlashBlindColor();
        float r = ColorUtils.ARGB32.toRed(rgb) / 255.0F;
        float g = ColorUtils.ARGB32.toGreen(rgb) / 255.0F;
        float b = ColorUtils.ARGB32.toBlue(rgb) / 255.0F;
        float a = getBlindTransparency(blindDuration, partialTick);
        double dimX = FLASH_CUBE_DIMENSION;
        double dimY = FLASH_CUBE_DIMENSION;
        double dimZ = FLASH_CUBE_DIMENSION;

        SubmitNodeCollector collector = event.getSubmitNodeCollector();
        PoseStack poseStack = event.getPoseStack();
        collector.submitCustomGeometry(poseStack,
                a < 0.999F
                        ? ClientRenderRegistry.CustomRenderType.SolidTranslucentColor
                        : ClientRenderRegistry.CustomRenderType.SolidOpaqueColor
                , (pose, currentConsumer) -> {

            // 对光影没用，对原版云有用
            consumer = currentConsumer;
            currentZoneMatrix = ClientRenderUtils.createCenterOffsetMatrix(event, cameraPos.x(), cameraPos.y(), cameraPos.z(), cameraPos);

            // 正角度为顺时针旋转区域
            currentZoneMatrix.rotate(Axis.YP.rotationDegrees(
                    // 负号把正方体正前方对齐到摄像机水平朝向
                    -ClientRenderUtils.getCameraYRot(ClientRenderUtils.getMainCamera(mc))
                    )
            );
            Shape3D.drawFilledCuboid(currentZoneMatrix, consumer, r, g, b, a,
                    (float) dimX, (float) dimY, (float) dimZ);
        }
        );
    }
    /**
     * 是否根据当前窗口等比缩放材质
     */
    public static boolean ASPECT_RATIO_SCALING = true;
    /**
     * 渲染闪光贴图
     */
    private void renderFlashBlindGui(IRenderGuiEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (ClientGuiUtils.isGuiHidden(mc)) return;

        int blindDuration = getBlindDuration(mc);
        if (blindDuration <= 0) return;

        float partialTick = event.getPartialTick();

        var guiGraphics = event.getGuiGraphics();
        {
            CustomTexture texture = CustomTexture.FLASH;

            int startX = 0;
            int startY = 0;
            int width = ClientGuiUtils.getGuiScreenWidth(mc);
            int height = ClientGuiUtils.getGuiScreenHeight(mc);

            int uOffset = 0;
            int vOffset = 0;
            int uWidth = texture.getWidth();
            int vHeight = texture.getHeight();

            if (ASPECT_RATIO_SCALING) {
                float textureAspect = (float) uWidth / vHeight;
                float screenAspect = (float) width / height;

                if (screenAspect > textureAspect) {
                    vHeight = (int) (uWidth / screenAspect);
                    vOffset = (texture.getHeight() - vHeight) / 2;
                } else if (screenAspect < textureAspect) {
                    uWidth = (int) (vHeight * screenAspect);
                    uOffset = (texture.getWidth() - uWidth) / 2;
                }
            }

            float a = getBlindTransparency(blindDuration, partialTick);
            int rgb = 0xFFFFFF | (int) (a * 255.0f) << 24;
            ClientGuiUtils.Graphics.blitGuiTexture(guiGraphics,
                    texture.getLocation(),
                    startX, startY,
                    width, height,
                    uOffset, vOffset,
                    uWidth, vHeight,
                    texture.getWidth(), texture.getHeight(),
                    rgb);
        }
    }
}
