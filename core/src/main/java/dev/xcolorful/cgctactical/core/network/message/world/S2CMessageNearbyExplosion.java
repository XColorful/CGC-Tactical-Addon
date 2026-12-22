package dev.xcolorful.cgctactical.core.network.message.world;

import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.cgctactical.client.network.message.world._S2CMessageNearbyExplosion;
import dev.xcolorful.customgun.core.api.common.McSide;
import dev.xcolorful.customgun.core.api.network.MessageDirection;
import dev.xcolorful.customgun.core.api.network.message.IMessage;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.phys.Vec3;

import java.util.function.Consumer;

@dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview(todo = "position放第一个参数，后面三个放第二行参数")
public record S2CMessageNearbyExplosion(float time, float radius, float amplitude, Vec3 position)
        implements IMessage<S2CMessageNearbyExplosion> {

    @Override
    public void encode(FriendlyByteBuf buffer) {
        buffer.writeFloat(this.time);
        buffer.writeFloat(this.radius);
        buffer.writeFloat(this.amplitude);
        buffer.writeDouble(this.position.x);
        buffer.writeDouble(this.position.y);
        buffer.writeDouble(this.position.z);
    }

    public static S2CMessageNearbyExplosion decode(FriendlyByteBuf buffer) {
        return new S2CMessageNearbyExplosion(
                buffer.readFloat(),
                buffer.readFloat(),
                buffer.readFloat(),
                new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()));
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
