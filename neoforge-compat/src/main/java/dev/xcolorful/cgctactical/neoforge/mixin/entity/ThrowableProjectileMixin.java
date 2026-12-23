package dev.xcolorful.cgctactical.neoforge.mixin.entity;

import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.entity.IEntityAdditionalSpawnData;
import net.neoforged.neoforge.network.NetworkHooks;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

/**
 * <ul>
 *     <li>让 {@link ThrowableProjectile} 在 NeoForge 下实现 {@link IEntityAdditionalSpawnData}</li>
 *     <li>以绕过原版 {@code ClientboundAddEntityPacket} 对初速度 ±3.9 的 clamp</li>
 *     <li>并同步客户端渲染与移动仿真所需的投掷物状态</li>
 * </ul>
 *
 * <ul>
 *     注:
 *     <li>服务端通过 {@code new ThrowableProjectile(...)} 直接创建（不经过 EntityType 工厂）</li>
 *     <li>因此必须在 {@link ThrowableProjectile} 上通过 Mixin 实现该接口，而非依赖注册子类</li>
 * </ul>
 */
@Mixin(ThrowableProjectile.class)
public abstract class ThrowableProjectileMixin extends Projectile implements IEntityAdditionalSpawnData {

    public ThrowableProjectileMixin(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public @NotNull Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket((ThrowableProjectile) (Object) this);
    }

    @Override
    public void writeSpawnData(FriendlyByteBuf buffer) {
        ThrowableProjectile _this = (ThrowableProjectile) (Object) this;
        _this.encodeInitialSyncData(buffer);
    }

    @Override
    public void readSpawnData(FriendlyByteBuf additionalData) {
        ThrowableProjectile _this = (ThrowableProjectile) (Object) this;
        _this.decodeInitialSyncData(additionalData);
    }
}
