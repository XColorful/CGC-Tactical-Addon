package dev.xcolorful.cgctactical.core.network.message.world;

import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.cgctactical.client.network.message.world._S2CMessageNearbyExplosion;
import dev.xcolorful.customgun.core.api.common.McSide;
import dev.xcolorful.customgun.core.api.network.MessageDirection;
import dev.xcolorful.customgun.core.api.network.message.IMessage;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

public record S2CMessageNearbyExplosion(Vec3 position,
                                        float time, float radius, float amplitude)
        implements IMessage<S2CMessageNearbyExplosion> {

    @Override
    public void encode(FriendlyByteBuf buffer) {
        buffer.writeDouble(this.position.x);
        buffer.writeDouble(this.position.y);
        buffer.writeDouble(this.position.z);
        buffer.writeFloat(this.time);
        buffer.writeFloat(this.radius);
        buffer.writeFloat(this.amplitude);
    }

    public static S2CMessageNearbyExplosion decode(FriendlyByteBuf buffer) {
        Vec3 position = new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble());
        return new S2CMessageNearbyExplosion(
                position,
                buffer.readFloat(),
                buffer.readFloat(),
                buffer.readFloat());
    }

    @Override
    public void handle(Consumer<Runnable> handler, NetworkContext context) {
        if (context.direction() == MessageDirection.SERVER_TO_CLIENT) {
            handler.accept(() -> {
                CustomGun.getSideExecutor().executeOn(McSide.CLIENT, () -> () ->
                        _S2CMessageNearbyExplosion.handle(this)
                );
            });
        }
    }
}
