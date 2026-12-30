package dev.xcolorful.cgctactical.client.event.custom;

import dev.xcolorful.cgctactical.client.entity.combatant.player._LocalAnimHandler;
import dev.xcolorful.cgctactical.client.renderer.victim.FlashBlindRenderer;
import dev.xcolorful.cgctactical.client.renderer.victim.ExplosionScreenShake;
import dev.xcolorful.cgctactical.client.resource._AllAssetsManager;
import dev.xcolorful.cgctactical.core.event.custom.CoreEventHandlers;
import dev.xcolorful.customgun.core.api.event.EventPriority;
import dev.xcolorful.customgun.core.api.event.EventType;
import dev.xcolorful.customgun.core.api.event.ICustomEventRegister;

public class ClientEventHandlers {

    public static void registerAll(ICustomEventRegister customEventRegister) {
        CoreEventHandlers.register(customEventRegister, _AllAssetsManager.INSTANCE, EventType.ADD_CLIENT_RELOAD_LISTENER_EVENT, EventPriority.LOW, false);
        CoreEventHandlers.register(customEventRegister, _LocalAnimHandler.get(), EventType.CLIENT_TICK_EVENT, EventPriority.NORMAL, false);
        CoreEventHandlers.register(customEventRegister, ExplosionScreenShake.get(), EventType.COMPUTE_CAMERA_ANGLES_EVENT, EventPriority.NORMAL, false);
        CoreEventHandlers.register(customEventRegister, FlashBlindRenderer.get(),
                EventType.RENDER_TRANSLUCENT_EVENT, // EventType.SUBMIT_CUSTOM_GEOMETRY_EVENT,
                EventPriority.NORMAL, false);
        CoreEventHandlers.register(customEventRegister, FlashBlindRenderer.get(), EventType.RENDER_GUI_EVENT, EventPriority.LOW, false);
    }
}
