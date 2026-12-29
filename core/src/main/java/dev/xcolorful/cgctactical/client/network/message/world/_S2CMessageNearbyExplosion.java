package dev.xcolorful.cgctactical.client.network.message.world;

import dev.xcolorful.cgctactical.client.renderer.camera.ScreenShakeHandler;
import dev.xcolorful.cgctactical.core.network.message.world.S2CMessageNearbyExplosion;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class _S2CMessageNearbyExplosion {

    public static void handle(S2CMessageNearbyExplosion message) {
        ScreenShakeHandler.get().onNearbyExplosion(message);
    }
}
