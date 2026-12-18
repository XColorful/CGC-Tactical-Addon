/*
 * Go to BattleRoyale GameManager 的设计
 */

package dev.xcolorful.cgctactical.core.throwable;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.throwable.IThrowableManager;
import dev.xcolorful.cgctactical.core.api.throwable.ThrowableManagerGroup;
import dev.xcolorful.cgctactical.core.throwable.impact.ThrowableImpactManager;
import dev.xcolorful.cgctactical.core.throwable.process.ThrowableProcessManager;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class ThrowableManager implements IThrowableManager {
    public static final ThrowableManager INSTANCE = new ThrowableManager();

    private final ThrowableManagerGroup defaultGroup = new ThrowableManagerGroup("default",
            ThrowableImpactManager.INSTANCE,
            ThrowableProcessManager.INSTANCE);
    private final Map<String, ThrowableManagerGroup> managerGroups;

    protected ThrowableManager() {
        this.managerGroups = new HashMap<>();
        this.registerRuntimeGroup(defaultGroup);
    }

    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableMainManager--------

    @Override
    public boolean registerRuntimeGroup(ThrowableManagerGroup throwableManagerGroup) {
        return this.managerGroups.putIfAbsent(throwableManagerGroup.managerGroupTag(), throwableManagerGroup) == null;
    }
    @Override
    public @NotNull ThrowableManagerGroup getManagerGroup(String managerGroupTag) {
        ThrowableManagerGroup group = this.managerGroups.get(managerGroupTag);
        return group != null ? group : this.defaultGroup;
    }
}
