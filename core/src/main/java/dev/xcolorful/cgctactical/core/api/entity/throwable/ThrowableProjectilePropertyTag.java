package dev.xcolorful.cgctactical.core.api.entity.throwable;

import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;

@NeedHumanReview(todo = "需要移到上一层跟property枚举类对应")
public class ThrowableProjectilePropertyTag {

    // --------IThrowableProjectileDataAccess--------
    public static final String MANAGER_GROUP = "manager_group";
    public static final String THROWABLE_LOCATION = "throwable_rl";
    public static final String THROWABLE_DISPLAY_LOCATION = "throwable_display_rl";
    public static final String EXTRA_DATA = "extra_data";

    // --------IThrowableProjectileStateAccess--------
    public static final String LIFETIME_TICKS = "lifetime_ticks";
    public static final String GRAVITY = "gravity";
    public static final String SHOULD_BOUNCE = "should_bounce";
    public static final String BROKE_ON_GROUND = "broke_on_ground";
    public static final String BOUNCE_FACTOR = "bounce_factor";
    public static final String HIT_DAMAGE = "hit_damage";
    public static final String INITIAL_SPEED = "initial_speed";
    public static final String EXTRA_STATE = "extra_state";

    private ThrowableProjectilePropertyTag() {}
}
