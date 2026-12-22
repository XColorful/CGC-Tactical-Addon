package dev.xcolorful.cgctactical.client.init;

import dev.xcolorful.cgctactical.client.renderer.entity.ThrowableEntityRenderer;
import dev.xcolorful.cgctactical.core.init.registry.ModEntities;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public class ClientEntityRendererRegistry {

    private static final ClientEntityRendererRegistry INSTANCE = new ClientEntityRendererRegistry();
    public static ClientEntityRendererRegistry get() {
        return INSTANCE;
    }
    private ClientEntityRendererRegistry() {}

    @FunctionalInterface
    public interface EntityRendererRegistrar {
        <T extends Entity> void register(
                EntityType<? extends T> entityType,
                EntityRendererProvider<T> entityRendererProvider
        );
    }

    public void registerEntityRenderers(EntityRendererRegistrar registrar) {
        registrar.register(ModEntities.THROWABLE_PROJECTILE.get(), ThrowableEntityRenderer::new);
        registrar.register(ModEntities.SP_EFFECT_CLOUD.get(), NoopRenderer::new);
    }
}
