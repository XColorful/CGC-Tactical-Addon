package dev.xcolorful.cgctactical.core.entity.throwable;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.customgun.core.util.NetworkUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

@NeedHumanReview(todo={"用WorldUtils拿entity"},
        comments = "刚才已经提了但Agent还是没改，可能搜集NeedHumanReview引用的方式有问题？IDEA引用出问题了？搜集'@NeedHumanReview'再减去'@NeedHumanReview '应该就全了？")
@PureAiGenerated
public class _ThrowableProjectileSync {

    protected static void encodeInitialSyncData(ThrowableProjectile _this, FriendlyByteBuf buffer) {
        buffer.writeFloat(_this.getXRot());
        buffer.writeFloat(_this.getYRot());

        Vec3 deltaMovement = _this.getDeltaMovement();
        buffer.writeDouble(deltaMovement.x);
        buffer.writeDouble(deltaMovement.y);
        buffer.writeDouble(deltaMovement.z);

        buffer.writeInt(_this.getLifetimeTicks(_this));
        buffer.writeFloat(_this.getGravity(_this));
        buffer.writeBoolean(_this.getShouldBounce(_this));
        buffer.writeBoolean(_this.getBrokeOnGround(_this));
        buffer.writeFloat(_this.getBounceFactor(_this));
        buffer.writeFloat(_this.getHitDamage(_this));
        buffer.writeFloat(_this.getInitialSpeed(_this));

        @Nullable String managerGroupTag = _this.getManagerGroupTag(_this);
        NetworkUtils.writeUtf(buffer, managerGroupTag != null ? managerGroupTag : "");
        NetworkUtils.writeResourceLocation(buffer, _this.getThrowableLocation(_this));
        NetworkUtils.writeResourceLocation(buffer, _this.getThrowableDisplayLocation(_this));

        Entity owner = _this.getOwner();
        buffer.writeInt(owner != null ? owner.getId() : 0);
    }
    protected static void decodeInitialSyncData(ThrowableProjectile _this, FriendlyByteBuf buffer) {
        _this.setXRot(buffer.readFloat());
        _this.setYRot(buffer.readFloat());

        _this.setDeltaMovement(
                buffer.readDouble(),
                buffer.readDouble(),
                buffer.readDouble());

        // 直接逐项设置服务端计算好的值，避免客户端用 constructInitData 重新计算造成不一致
        _this.setLifetimeTicks(_this, buffer.readInt());
        _this.setGravity(_this, buffer.readFloat());
        _this.setShouldBounce(_this, buffer.readBoolean());
        _this.setBrokeOnGround(_this, buffer.readBoolean());
        _this.setBounceFactor(_this, buffer.readFloat());
        _this.setHitDamage(_this, buffer.readFloat());
        _this.setInitialSpeed(_this, buffer.readFloat());

        String managerGroupTag = NetworkUtils.readUtf(buffer);
        _this.setManagerGroupTag(_this, managerGroupTag.isEmpty() ? null : managerGroupTag);
        _this.setThrowableLocation(_this, NetworkUtils.readResourceLocation(buffer));
        _this.setThrowableDisplayLocation(_this, NetworkUtils.readResourceLocation(buffer));

        Entity owner = _this.level().getEntity(buffer.readInt());
        if (owner != null) {
            _this.setOwner(owner);
        }

        _this.rebuildCache();
    }
}
