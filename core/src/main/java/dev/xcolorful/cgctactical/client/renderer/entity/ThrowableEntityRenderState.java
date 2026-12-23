package dev.xcolorful.cgctactical.client.renderer.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class ThrowableEntityRenderState extends EntityRenderState {

    public float entityYaw;
    public float entityPitch;
    @Nullable
    public ResourceLocation throwableDisplayLocation;
}
