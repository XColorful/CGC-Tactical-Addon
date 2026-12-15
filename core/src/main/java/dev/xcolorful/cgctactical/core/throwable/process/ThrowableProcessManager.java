package dev.xcolorful.cgctactical.core.throwable.process;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.throwable.process.IThrowableProcessManager;

public class ThrowableProcessManager implements IThrowableProcessManager {
    public static final ThrowableProcessManager INSTANCE = new ThrowableProcessManager();

    protected ThrowableProcessManager() {
    }
    public static final String _MANAGER_NAME = String.format("%s:%s", CgcTactical.MOD_ID, ThrowableProcessManager.class.getSimpleName());
    @Override public String getManagerName() {
        return _MANAGER_NAME;
    }

    // --------IThrowableProcessRuntime--------
}
