package dev.xcolorful.cgctactical.core.throwable.impact;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.throwable.impact.IThrowableImpactManager;

public class ThrowableImpactManager implements IThrowableImpactManager {
    public static final ThrowableImpactManager INSTANCE = new ThrowableImpactManager();

    protected ThrowableImpactManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableImpactManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableImpactRuntime--------
}
