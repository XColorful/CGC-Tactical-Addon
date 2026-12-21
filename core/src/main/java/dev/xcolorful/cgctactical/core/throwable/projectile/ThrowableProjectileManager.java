package dev.xcolorful.cgctactical.core.throwable.projectile;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview;
import dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.IThrowableProjectileManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.ThrowableProjectileManagerGroup;
import dev.xcolorful.cgctactical.core.throwable.projectile.effect.ThrowableProjectileEffectManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.ThrowableProjectileImpactManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.physics.ThrowableProjectilePhysicsManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.process.ThrowableProjectileProcessManager;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

@NeedHumanReview
@PureAiGenerated
public class ThrowableProjectileManager implements IThrowableProjectileManager {
    public static final ThrowableProjectileManager INSTANCE = new ThrowableProjectileManager();

    private final ThrowableProjectileManagerGroup defaultGroup = new ThrowableProjectileManagerGroup("default",
            ThrowableProjectileEffectManager.INSTANCE,
            ThrowableProjectileImpactManager.INSTANCE,
            ThrowableProjectilePhysicsManager.INSTANCE,
            ThrowableProjectileProcessManager.INSTANCE);
    private final Map<String, ThrowableProjectileManagerGroup> managerGroups;

    protected ThrowableProjectileManager() {
        this.managerGroups = new HashMap<>();
        this.registerRuntimeGroup(defaultGroup);
    }

    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProjectileManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProjectileMainManager--------

    @Override
    public boolean registerRuntimeGroup(ThrowableProjectileManagerGroup throwableProjectileManagerGroup) {
        return this.managerGroups.putIfAbsent(throwableProjectileManagerGroup.managerGroupTag(), throwableProjectileManagerGroup) == null;
    }
    @Override
    public @NotNull ThrowableProjectileManagerGroup getProjectileManagerGroup(String managerGroupTag) {
        ThrowableProjectileManagerGroup group = this.managerGroups.get(managerGroupTag);
        return group != null ? group : defaultGroup;
    }
}
