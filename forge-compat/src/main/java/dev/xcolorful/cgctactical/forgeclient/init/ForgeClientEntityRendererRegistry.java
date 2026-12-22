package dev.xcolorful.cgctactical.forgeclient.init;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.client.init.ClientEntityRendererRegistry;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = CgcTactical.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ForgeClientEntityRendererRegistry {

    public static ClientEntityRendererRegistry CLIENT_ENTITY_RENDERER_REGISTRY = ClientEntityRendererRegistry.get();

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        CLIENT_ENTITY_RENDERER_REGISTRY.registerEntityRenderers(event::registerEntityRenderer);
    }
}
