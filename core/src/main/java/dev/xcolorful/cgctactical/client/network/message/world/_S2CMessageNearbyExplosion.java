package dev.xcolorful.cgctactical.client.network.message.world;

import dev.xcolorful.cgctactical.client.renderer.victim.ExplosionScreenShake;
import dev.xcolorful.cgctactical.core.network.message.world.S2CMessageNearbyExplosion;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class _S2CMessageNearbyExplosion {

    public static void handle(S2CMessageNearbyExplosion message) {
        ExplosionScreenShake.get().onNearbyExplosion(
                message.time(),
                message.radius(),
                message.amplitude(),
                message.position()
        );
    }
}
