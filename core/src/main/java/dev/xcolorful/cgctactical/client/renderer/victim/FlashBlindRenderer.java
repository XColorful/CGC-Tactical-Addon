package dev.xcolorful.cgctactical.client.renderer.victim;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.xcolorful.cgctactical.core.api.minecraft.texture.CustomTexture;
import dev.xcolorful.cgctactical.core.init.registry.ModEffects;
import dev.xcolorful.customgun.client.api.event.IRenderGuiEvent;
import dev.xcolorful.customgun.client.api.event.IRenderLevelStageEvent;
import dev.xcolorful.customgun.client.api.event.ISubmitCustomGeometryEvent;
import dev.xcolorful.customgun.client.init.registry.ClientRenderRegistry;
import dev.xcolorful.customgun.client.util.ClientGuiUtils;
import dev.xcolorful.customgun.core.api.event.EventType;
import dev.xcolorful.customgun.core.api.event.IEvent;
import dev.xcolorful.customgun.core.api.event.IEventHandler;
import dev.xcolorful.customgun.core.util.Mth;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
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
        this.renderFlashBlind(event);
        // [26.2, )
//        onReceiveWrongEvent(event.getType());
    }
    private void onSubmitCustomGeometry(ISubmitCustomGeometryEvent event) {
        // [1.20.1, 26.2)
        onReceiveWrongEvent(event.getType());
        // [26.2, )
//        this.renderFlashBlind(event);
    }
    private void onRenderGui(IRenderGuiEvent event) {
        renderFlashBlindGui(event);
    }

    /**
     * @return 当前摄像机实体的 {@link ModEffects#BLIND} 剩余效果时长
     */
    public static int getBlindDuration(Minecraft mc) {
        if (!(mc.getCameraEntity() instanceof LivingEntity victimEntity)) return 0;

        @Nullable MobEffectInstance blindEffect =
                victimEntity.getEffect(ModEffects.BLIND.get());
        if (blindEffect == null) return 0;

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
     * 渲染闪光效果
     */
    private void renderFlashBlind(IRenderLevelStageEvent event) { // [26.2, ) ISubmitCustomGeometryEvent event
        Minecraft mc = Minecraft.getInstance();
        int blindDuration = getBlindDuration(mc);
        if (blindDuration <= 0) return;

        float partialTick = event.getPartialTick();
        float a = getBlindTransparency(blindDuration, partialTick);


        MultiBufferSource.BufferSource bufferSource = mc.renderBuffers().bufferSource();
        VertexConsumer currentConsumer = bufferSource.getBuffer(
                a < 0.999F
                        ? ClientRenderRegistry.CustomRenderType.SolidTranslucentColor
                        : ClientRenderRegistry.CustomRenderType.SolidOpaqueColor
        ); {

            // 对光影没用，对原版云有用
            consumer = currentConsumer;
        }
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
