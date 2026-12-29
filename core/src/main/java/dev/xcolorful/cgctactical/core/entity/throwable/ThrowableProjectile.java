package dev.xcolorful.cgctactical.core.entity.throwable;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.entity.IThrowableProjectile;
import dev.xcolorful.cgctactical.core.api.entity.throwable.ThrowableProjectileDataAccessor;
import dev.xcolorful.cgctactical.core.api.resource.ResourceApi;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.ThrowableProjectileManagerGroup;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.process.IThrowableProjectileProcessRuntime;
import dev.xcolorful.cgctactical.core.resource.instance.data.ThrowableIndexInstance;
import dev.xcolorful.customgun.core.api.common.McLogicalSide;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ThrowableProjectile extends Projectile implements IThrowableProjectile, ThrowableProjectileDataAccessor {

    protected final DataCache dataCache = new DataCache();
    protected final StateCache stateCache = new StateCache();

    protected @Nullable ThrowableIndexInstance throwableIndexInstanceCache;

    /**
     * 原版工厂方法
     * 客户端收包的时候会调用
     */
    @ApiStatus.Internal
    public ThrowableProjectile(EntityType<? extends Projectile> entityType, Level level) {
        this(entityType, level,
                Vec3.ZERO,
                null,
                ResourceTag.NULL_LOCATION, ResourceTag.NULL_LOCATION);
    }
    @ApiStatus.Internal
    public ThrowableProjectile(EntityType<? extends Projectile> entityType, Level level,
                               @Nullable Vec3 spawnPos,
                               @Nullable LivingEntity livingThrower,
                               ResourceLocation throwableLocation, ResourceLocation throwableDisplayLocation) {
        super(entityType, level);
        if (spawnPos == null) spawnPos = this.getProjectileSpawnPos(livingThrower);
        this.setPos(spawnPos);
        this.setOwner(livingThrower);

        this.setThrowableLocation(this, throwableLocation);
        this.setThrowableDisplayLocation(this, throwableDisplayLocation);

        this.rebuildCache();

        this.constructInitData();
    }

    /**
     * 可用于 Mixin 注入点
     */
    public static ThrowableProjectile create(EntityType<? extends Projectile> entityType, Level level,
                                             @Nullable Vec3 spawnPos,
                                             @Nullable LivingEntity livingThrower,
                                             ResourceLocation throwableLocation, ResourceLocation throwableDisplayLocation) {
        return new ThrowableProjectile(entityType, level,
                spawnPos,
                livingThrower,
                throwableLocation, throwableDisplayLocation);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    public void rebuildCache() {
        this.throwableIndexInstanceCache = ResourceApi.getThrowableIndexInstance(this.getThrowableLocation(this));
    }

    /**
     * 构造各成员变量初值
     */
    protected void constructInitData() {
        _ThrowableProjectileConstructor.constructInitData(this);
    }

    @Override
    public void tick() {
        super.tick();

        ThrowableProjectileManagerGroup group = CgcTactical.getThrowableProjectileManager().getProjectileManagerGroup(this.getManagerGroupTag(this));
        McLogicalSide logicalSide = this.level().isClientSide() ? McLogicalSide.CLIENT : McLogicalSide.SERVER;
        IThrowableProjectileProcessRuntime.TickContext tickContext = new IThrowableProjectileProcessRuntime.TickContext(group, logicalSide);

        this.processTick(tickContext, this, this);
    }

    @Override
    public boolean hurtServer(
            @NotNull ServerLevel serverLevel, // [1.21.4, )
            @NotNull DamageSource damageSource,
            float amount) {
        if (this.onVanillaHurt(this, this, damageSource, amount)) {
            return true;
        }

        return super.hurtServer(serverLevel, damageSource, amount);
    }

    /**
     * 优化：原版机制在创建实体后，会先调用 {@link #addAdditionalSaveData}，再调用 {@link #readAdditionalSaveData}
     * 扩展模组如要手动调用，则先使用 {@link #addAdditionalSaveData} 刷新NBT数据
     */
    @Override
    public void addAdditionalSaveData(@NotNull ValueOutput compoundTag) {
        super.addAdditionalSaveData(compoundTag);
        // ----IThrowableProjectileDataAccess----
        this.setManagerGroupTag(compoundTag, this.getManagerGroupTag(this));
        this.setThrowableLocation(compoundTag, this.getThrowableLocation(this));
        this.setThrowableDisplayLocation(compoundTag, this.getThrowableDisplayLocation(this));
        if (this.hasExtraDataTag(this)) this.setExtraDataTag(compoundTag, this.getExtraDataTag(this));
        // ----IThrowableProjectileStateAccess----
        this.setLifetimeTicks(compoundTag, this.getLifetimeTicks(this));
        this.setGravity(compoundTag, this.getGravity(this));
        this.setShouldBounce(compoundTag, this.getShouldBounce(this));
        this.setBrokeOnGround(compoundTag, this.getBrokeOnGround(this));
        this.setBounceFactor(compoundTag, this.getBounceFactor(this));
        this.setHitDamage(compoundTag, this.getHitDamage(this));
        this.setInitialSpeed(compoundTag, this.getInitialSpeed(this));
        if (this.hasExtraStateTag(this)) this.setExtraStateTag(compoundTag, this.getExtraStateTag(this));
    }
    /**
     * 手动调用前请用 {@link #addAdditionalSaveData} 刷新NBT数据，并向返回的NBT里修改数据，再调用该方法
     */
    @Override
    public void readAdditionalSaveData(@NotNull ValueInput compoundTag) {
        super.readAdditionalSaveData(compoundTag);
        // ----IThrowableProjectileDataAccess----
        this.setManagerGroupTag(this, this.getManagerGroupTag(compoundTag));
        this.setThrowableLocation(this, this.getThrowableLocation(compoundTag));
        this.setThrowableDisplayLocation(this, this.getThrowableDisplayLocation(compoundTag));
        @Nullable CompoundTag extraDataTag = this.getExtraDataTag(compoundTag); if (extraDataTag != null) this.setExtraDataTag(this, extraDataTag);
        // ----IThrowableProjectileStateAccess----
        this.setLifetimeTicks(this, this.getLifetimeTicks(compoundTag));
        this.setGravity(this, this.getGravity(compoundTag));
        this.setShouldBounce(this, this.getShouldBounce(compoundTag));
        this.setBrokeOnGround(this, this.getBrokeOnGround(compoundTag));
        this.setBounceFactor(this, this.getBounceFactor(compoundTag));
        this.setHitDamage(this, this.getHitDamage(compoundTag));
        this.setInitialSpeed(this, this.getInitialSpeed(compoundTag));
        @Nullable CompoundTag extraStateTag = this.getExtraStateTag(compoundTag); if (extraStateTag != null) this.setExtraStateTag(this, extraStateTag);

        this.rebuildCache();
    }

    // --------初始同步--------
    // 可用于Forge IEntityAdditionalSpawnData

    public void encodeInitialSyncData(FriendlyByteBuf buffer) {
        _ThrowableProjectileSync.encodeInitialSyncData(this, buffer);
    }
    public void decodeInitialSyncData(FriendlyByteBuf buffer) {
        _ThrowableProjectileSync.decodeInitialSyncData(this, buffer);
    }

    // --------IThrowableProjectile--------

    @Override
    public @Nullable ThrowableIndexInstance getThrowableIndexInstanceCache() {
        return this.throwableIndexInstanceCache;
    }
    @Override
    public void setThrowableIndexInstanceCache(@Nullable ThrowableIndexInstance cache) {
        this.throwableIndexInstanceCache = cache;
    }

    // --------IThrowableProjectileDataAccess--------

    @Override public @Nullable String getManagerGroupTag(Entity throwableProjectile) {
        return this.dataCache.managerGroupTag;
    }
    @Override public void setManagerGroupTag(Entity throwableProjectile, @Nullable String managerGroupTag) {
        this.dataCache.managerGroupTag = managerGroupTag;
    }
    @Override public @NotNull ResourceLocation getThrowableLocation(Entity throwableProjectile) {
        var throwableLocation = this.dataCache.throwableLocation;
        return throwableLocation != null ? throwableLocation : ResourceTag.NULL_LOCATION;
    }
    @Override public void setThrowableLocation(Entity throwableProjectile, ResourceLocation throwableLocation) {
        this.dataCache.throwableLocation = throwableLocation;
    }
    @Override public @NotNull ResourceLocation getThrowableDisplayLocation(Entity throwableProjectile) {
        var throwableDisplayLocation = this.dataCache.throwableDisplayLocation;
        return throwableDisplayLocation != null ? throwableDisplayLocation : ResourceTag.NULL_LOCATION;
    }
    @Override public void setThrowableDisplayLocation(Entity throwableProjectile, ResourceLocation throwableDisplayLocation) {
        this.dataCache.throwableDisplayLocation = throwableDisplayLocation;
    }
    @Override public boolean hasExtraDataTag(Entity throwableProjectile) {
        return this.dataCache.extraDataTag != null;
    }
    @Override public @Nullable CompoundTag getExtraDataTag(Entity throwableProjectile) {
        return this.dataCache.extraDataTag;
    }
    @Override public void setExtraDataTag(Entity throwableProjectile, CompoundTag extraDataTag) {
        this.dataCache.extraDataTag = extraDataTag;
    }

    // --------IThrowableProjectileStateAccess--------

    @Override public int getLifetimeTicks(Entity throwableProjectile) {
        return this.stateCache.lifetimeTicks;
    }
    @Override public void setLifetimeTicks(Entity throwableProjectile, int lifetimeTicks) {
        this.stateCache.lifetimeTicks = lifetimeTicks;
    }
    @Override public float getGravity(Entity throwableProjectile) {
        return this.stateCache.gravity;
    }
    @Override public void setGravity(Entity throwableProjectile, float gravity) {
        this.stateCache.gravity = gravity;
    }
    @Override public boolean getShouldBounce(Entity throwableProjectile) {
        return this.stateCache.shouldBounce;
    }
    @Override public void setShouldBounce(Entity throwableProjectile, boolean shouldBounce) {
        this.stateCache.shouldBounce = shouldBounce;
    }
    @Override public boolean getBrokeOnGround(Entity throwableProjectile) {
        return this.stateCache.brokeOnGround;
    }
    @Override public void setBrokeOnGround(Entity throwableProjectile, boolean brokeOnGround) {
        this.stateCache.brokeOnGround = brokeOnGround;
    }
    @Override public float getBounceFactor(Entity throwableProjectile) {
        return this.stateCache.bounceFactor;
    }
    @Override public void setBounceFactor(Entity throwableProjectile, float bounceFactor) {
        this.stateCache.bounceFactor = bounceFactor;
    }
    @Override public float getHitDamage(Entity throwableProjectile) {
        return this.stateCache.hitDamage;
    }
    @Override public void setHitDamage(Entity throwableProjectile, float hitDamage) {
        this.stateCache.hitDamage = hitDamage;
    }
    @Override public float getInitialSpeed(Entity throwableProjectile) {
        return this.stateCache.initialSpeed;
    }
    @Override public void setInitialSpeed(Entity throwableProjectile, float initialSpeed) {
        this.stateCache.initialSpeed = initialSpeed;
    }
    @Override public boolean hasExtraStateTag(Entity throwableProjectile) {
        return this.stateCache.extraStateTag != null;
    }
    @Override public @Nullable CompoundTag getExtraStateTag(Entity throwableProjectile) {
        return this.stateCache.extraStateTag;
    }
    @Override public void setExtraStateTag(Entity throwableProjectile, CompoundTag extraStateTag) {
        this.stateCache.extraStateTag = extraStateTag;
    }

    // --------IThrowableProjectileEffectRuntime--------

    @Override public void impactEffect(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectileEffectManager().impactEffect(tickContext, iThrowableProjectile, throwableProjectile);
    }
    @Override public void moveEffect(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectileEffectManager().moveEffect(tickContext, iThrowableProjectile, throwableProjectile);
    }

    // --------IThrowableProjectileImpactRuntime--------

    @Override public void preImpactTick(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectileImpactManager().preImpactTick(tickContext, iThrowableProjectile, throwableProjectile);
    }
    @Override public void impactTick(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectileImpactManager().impactTick(tickContext, iThrowableProjectile, throwableProjectile);
    }
    @Override public boolean onVanillaHurt(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile,
                                    DamageSource damageSource, float amount) {
        return CgcTactical.getThrowableProjectileManager().getProjectileManagerGroup(this.getManagerGroupTag(this))
                .projectileImpactManager()
                .onVanillaHurt(iThrowableProjectile, throwableProjectile, damageSource, amount);
    }
    @Override public void releaseImpact(IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        CgcTactical.getThrowableProjectileManager().getProjectileManagerGroup(this.getManagerGroupTag(this))
                .projectileImpactManager()
                .releaseImpact(iThrowableProjectile, throwableProjectile);
    }

    // --------IThrowableProjectilePhysicsRuntime--------

    @Override public void physicTick(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectilePhysicsManager().physicTick(tickContext, iThrowableProjectile, throwableProjectile);
    }
    @Override public void physicMove(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectilePhysicsManager().physicMove(tickContext, iThrowableProjectile, throwableProjectile);
    }
    @Override public void shootFromRotation(Entity thrower, @NotNull Projectile projectile, float xRot, float yRot, float pow, Vec2 spreadOffset) {
        CgcTactical.getThrowableProjectileManager().getProjectileManagerGroup(this.getManagerGroupTag(this))
                .projectilePhysicsManager()
                .shootFromRotation(thrower, projectile, xRot, yRot, pow, spreadOffset);
    }

    // --------IThrowableProjectileProcessRuntime--------

    @Override public void processTick(IThrowableProjectileProcessRuntime.TickContext tickContext, IThrowableProjectile iThrowableProjectile, Entity throwableProjectile) {
        tickContext.group.projectileProcessManager().processTick(tickContext, iThrowableProjectile, throwableProjectile);
    }

    // --------偷渡--------

    /**
     * [1.20.1, 1.21.4) 偷渡方法 {@code Entity#checkInsideBlocks}
     */
//    @Override
    public void checkInsideBlocks() {
//        super.checkInsideBlocks();
    }
    /**
     * [1.21.6, ) 偷渡方法 {@code Entity#applyEffectsFromBlocks}
     */
    @ApiStatus.AvailableSince("1.21.4")
    @Override
    public void applyEffectsFromBlocks() {
        super.applyEffectsFromBlocks();
    }
    /**
     * 偷渡方法 {@link Projectile#lerpRotation(float, float)}
     */
    public static float lerpRotation(float rotO, float rot) {
        return Projectile.lerpRotation(rotO, rot);
    }
}
