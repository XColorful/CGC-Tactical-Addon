package dev.xcolorful.cgctactical.neoforgeclient.init;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.client.init.ClientEntityRendererRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = CgcTactical.MOD_ID)
public class NeoClientEntityRendererRegistry {

    public static ClientEntityRendererRegistry CLIENT_ENTITY_RENDERER_REGISTRY = ClientEntityRendererRegistry.get();

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        CLIENT_ENTITY_RENDERER_REGISTRY.registerEntityRenderers(event::registerEntityRenderer);
    }
}
