package dev.xcolorful.cgctactical.client.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.xcolorful.cgctactical.client.api.resource.ClientResourceApi;
import dev.xcolorful.cgctactical.client.model.TacticalModelObject;
import dev.xcolorful.cgctactical.client.resource.assets.display.ThrowableDisplay;
import dev.xcolorful.cgctactical.client.resource.instance.assets.ThrowableDisplayInstance;
import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import dev.xcolorful.customgun.client.api.minecraft.model._ItemTransform;
import dev.xcolorful.customgun.client.util.ClientEntityUtils;
import dev.xcolorful.customgun.client.util.ClientRenderHelper;
import dev.xcolorful.customgun.client.util.ClientRenderUtils;
import net.minecraft.client.Minecraft;
import dev.xcolorful.customgun.core.util.Mth;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ThrowableEntityRenderer extends EntityRenderer<ThrowableProjectile, ThrowableEntityRenderState> {

    public ThrowableEntityRenderer(EntityRendererProvider.Context providerContext) {
        super(providerContext);
    }

    @Override
    public @NotNull ThrowableEntityRenderState createRenderState() {
        return new ThrowableEntityRenderState();
    }

    @Override
    public void extractRenderState(@NotNull ThrowableProjectile throwableProjectile,
                                   @NotNull ThrowableEntityRenderState state,
                                   float partialTick) {
        super.extractRenderState(throwableProjectile, state, partialTick);
        state.entityYaw = Mth.lerp(partialTick, throwableProjectile.yRotO, throwableProjectile.getYRot());
        state.entityPitch = Mth.lerp(partialTick, throwableProjectile.xRotO, throwableProjectile.getXRot());
        state.throwableDisplayLocation = throwableProjectile.getThrowableDisplayLocation(throwableProjectile);
    }

    @Override
    public boolean shouldRender(@NotNull ThrowableProjectile throwableProjectile,
                                @NotNull Frustum frustum,
                                double camX, double camY, double camZ) {
        AABB aabb = ClientEntityUtils.getBoundingBoxForCulling(throwableProjectile).inflate(0.5);
        if (aabb.hasNaN() || aabb.getSize() == 0.0) {
            aabb = new AABB(throwableProjectile.getX() - 2.0, throwableProjectile.getY() - 2.0, throwableProjectile.getZ() - 2.0,
                    throwableProjectile.getX() + 2.0, throwableProjectile.getY() + 2.0, throwableProjectile.getZ() + 2.0);
        }
        return frustum.isVisible(aabb);
    }

    @Override
    public void submit(@NotNull ThrowableEntityRenderState state,
                       @NotNull PoseStack poseStack,
                       @NotNull SubmitNodeCollector nodeCollector,
                       @NotNull CameraRenderState cameraRenderState) {
        super.submit(state, poseStack, nodeCollector, cameraRenderState);

        ClientRenderHelper.FirstPersonArmHelper.setFirstPersonArmCollector(nodeCollector);
        try {
            this.render(state, poseStack, Minecraft.getInstance().renderBuffers().bufferSource(), state.lightCoords);
        } finally {
            ClientRenderHelper.FirstPersonArmHelper.setFirstPersonArmCollector(null);
        }
    }

    public void render(@NotNull ThrowableEntityRenderState state,
                       @NotNull PoseStack poseStack,
                       @NotNull MultiBufferSource buffer,
                       int packedLight) {
        float entityYaw = state.entityYaw;
        float entityPitch = state.entityPitch;

        @Nullable ThrowableDisplayInstance displayInstance = state.throwableDisplayLocation == null ? null
                : ClientResourceApi.getThrowableDisplayInstance(state.throwableDisplayLocation);
        if (displayInstance == null) return;

        @Nullable TacticalModelObject modelObject = displayInstance.getModelObject();
        if (modelObject == null) return;

        @Nullable var textureLocation = displayInstance.getTextureLocation();
        if (textureLocation == null) textureLocation = ClientRenderUtils.getMissingTextureLocation();

        poseStack.pushPose(); {
            ClientRenderHelper.rotate(poseStack, Axis.YP.rotationDegrees(entityYaw - 180.0F));
            ClientRenderHelper.rotate(poseStack, Axis.XP.rotationDegrees(entityPitch));

            @Nullable _ItemTransform entityTransform; {
                ThrowableDisplay throwableDisplay = displayInstance.getPojo();
                entityTransform = throwableDisplay.getEntityTransform();
            }
            if (entityTransform != null) {
                ClientRenderUtils.applyItemTransform(entityTransform.getTransformation(), false, poseStack);
            } else {
                // 默认实体变换：绕 Z 轴旋转 90°，平移 (-0.3, 0.15, 0)
                poseStack.translate(-0.3f, 0.15f, 0.0f);
                ClientRenderHelper.rotate(poseStack, Axis.ZP.rotationDegrees(90.0f));
            }

            poseStack.translate(0, 1.5, 0);
            poseStack.scale(-1, -1, 1);
            RenderType renderType = ClientRenderUtils.RenderType_.entityTranslucentCull(textureLocation);
            // 26.2 延迟渲染下模型要到 flush 阶段才读取该状态，须在 submit 阶段设好且不能随即还原
            modelObject.setEntityRendering(true);
            try {
                modelObject.render(poseStack, ItemDisplayContext.GROUND, renderType, packedLight, OverlayTexture.NO_OVERLAY);
            } finally {
                modelObject.setEntityRendering(false);
            }
        }
        poseStack.popPose();
    }
}
