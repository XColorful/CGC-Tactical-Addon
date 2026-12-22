package dev.xcolorful.cgctactical.core.api.entity;

import dev.xcolorful.cgctactical.core.api.entity.throwable.IThrowableProjectileDataAccess;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public enum ThrowableProjectileProperty implements ResourceTag {
    // IThrowableProjectileDataAccess
    MANAGER_GROUP(ThrowableProjectilePropertyTag.MANAGER_GROUP,
            IThrowableProjectileDataAccess::getManagerGroupTag,
            IThrowableProjectileDataAccess::setManagerGroupTag),
    THROWABLE_LOCATION(ThrowableProjectilePropertyTag.THROWABLE_LOCATION,
            IThrowableProjectileDataAccess::getThrowableLocation,
            IThrowableProjectileDataAccess::setThrowableLocation),
    THROWABLE_DISPLAY_LOCATION(ThrowableProjectilePropertyTag.THROWABLE_DISPLAY_LOCATION,
            IThrowableProjectileDataAccess::getThrowableDisplayLocation,
            IThrowableProjectileDataAccess::setThrowableDisplayLocation),
    EXTRA_DATA(ThrowableProjectilePropertyTag.EXTRA_DATA,
            IThrowableProjectileDataAccess::getExtraDataTag,
            IThrowableProjectileDataAccess::setExtraDataTag),

    // IThrowableProjectileStateAccess
    LIFETIME_TICKS(ThrowableProjectilePropertyTag.LIFETIME_TICKS,
            IThrowableProjectileDataAccess::getLifetimeTicks,
            IThrowableProjectileDataAccess::setLifetimeTicks),
    GRAVITY(ThrowableProjectilePropertyTag.GRAVITY,
            IThrowableProjectileDataAccess::getGravity,
            IThrowableProjectileDataAccess::setGravity),
    SHOULD_BOUNCE(ThrowableProjectilePropertyTag.SHOULD_BOUNCE,
            IThrowableProjectileDataAccess::getShouldBounce,
            IThrowableProjectileDataAccess::setShouldBounce),
    BROKE_ON_GROUND(ThrowableProjectilePropertyTag.BROKE_ON_GROUND,
            IThrowableProjectileDataAccess::getBrokeOnGround,
            IThrowableProjectileDataAccess::setBrokeOnGround),
    BOUNCE_FACTOR(ThrowableProjectilePropertyTag.BOUNCE_FACTOR,
            IThrowableProjectileDataAccess::getBounceFactor,
            IThrowableProjectileDataAccess::setBounceFactor),
    HIT_DAMAGE(ThrowableProjectilePropertyTag.HIT_DAMAGE,
            IThrowableProjectileDataAccess::getHitDamage,
            IThrowableProjectileDataAccess::setHitDamage),
    INITIAL_SPEED(ThrowableProjectilePropertyTag.INITIAL_SPEED,
            IThrowableProjectileDataAccess::getInitialSpeed,
            IThrowableProjectileDataAccess::setInitialSpeed),
    EXTRA_STATE(ThrowableProjectilePropertyTag.EXTRA_STATE,
            IThrowableProjectileDataAccess::getExtraStateTag,
            IThrowableProjectileDataAccess::setExtraStateTag);

    public final String propertyName;
    private final BiFunction<IThrowableProjectileDataAccess, Entity, ?> getter;
    private final TriConsumer<IThrowableProjectileDataAccess, Entity, ?> setter;
    <T> ThrowableProjectileProperty(String name, @Nullable BiFunction<IThrowableProjectileDataAccess, Entity, T> getter, @Nullable TriConsumer<IThrowableProjectileDataAccess, Entity, T> setter) {
        this.propertyName = name;
        this.getter = getter;
        this.setter = setter;
    }

    @Override public String getTagName() {
        return this.propertyName;
    }

    private static final Map<String, ThrowableProjectileProperty> PROPERTY_TYPE = new HashMap<>();

    static {
        for (ThrowableProjectileProperty property : values()) {
            PROPERTY_TYPE.put(property.propertyName, property);
        }
    }

    public static @Nullable ThrowableProjectileProperty fromString(String name) {
        return name != null ? PROPERTY_TYPE.get(name) : null;
    }

    @Override
    public String toString() {
        return this.propertyName;
    }

    @SuppressWarnings("unchecked")
    public <T> T get(IThrowableProjectileDataAccess access, Entity entity) {
        if (this.getter == null) {
            throw new UnsupportedOperationException("Property '" + this.propertyName + "' does not support read operations.");
        }
        return (T) this.getter.apply(access, entity);
    }
    /**
     * 设置投掷物实体属性
     * <p>
     * <b>注意：</b>若通过脚本引擎间接调用此方法，请务必保证传递的 {@code value} 类型与该属性期望的 Java 类型完全一致
     */
    @SuppressWarnings("unchecked")
    public <T> void set(IThrowableProjectileDataAccess access, Entity entity, T value) {
        if (this.setter == null) {
            throw new UnsupportedOperationException("Property '" + this.propertyName + "' does not support write operations.");
        }
        ((TriConsumer<IThrowableProjectileDataAccess, Entity, T>) this.setter).accept(access, entity, value);
    }
}
