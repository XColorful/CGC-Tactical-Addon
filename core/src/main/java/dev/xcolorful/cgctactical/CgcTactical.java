package dev.xcolorful.cgctactical;

import com.mojang.logging.LogUtils;
import dev.xcolorful.cgctactical.core.api.melee.IMeleeManager;
import dev.xcolorful.cgctactical.core.api.throwable.IThrowableManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.IThrowableProjectileManager;
import dev.xcolorful.cgctactical.core.event.custom.CoreEventHandlers;
import dev.xcolorful.cgctactical.core.init.ModConfig;
import dev.xcolorful.cgctactical.core.melee.MeleeManager;
import dev.xcolorful.cgctactical.core.network.NetworkHandler;
import dev.xcolorful.cgctactical.core.throwable.ThrowableManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.ThrowableProjectileManager;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.api.common.McSide;
import dev.xcolorful.customgun.core.api.network.INetworkAdapter;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

public class CgcTactical {
    public static final String MOD_ID = "cgctactical";
    public static final String MOD_ID_OLD1 = "lrtactical";
    public static final Logger LOGGER = LogUtils.getLogger();

    protected static boolean initialized;
    protected static McSide mcSide = McSide.CLIENT;

    public static void init(McSide mcSide,
                            INetworkAdapter networkAdapter) {
        if (initialized) return;

        CgcTactical.mcSide = mcSide;

        NetworkHandler.initialize(networkAdapter);

        ModConfig.init();

        meleeManager = MeleeManager.INSTANCE;
        throwableManager = ThrowableManager.INSTANCE;
        throwableProjectileManager = ThrowableProjectileManager.INSTANCE;

        CoreEventHandlers.registerAll(CustomGun.getEventRegister());

        initialized = true;
    }

    public static McSide getMcSide() {
        return mcSide;
    }

    private static IMeleeManager meleeManager;
    public static IMeleeManager getMeleeManager() {
        return CgcTactical.meleeManager;
    }
    private static IThrowableManager throwableManager;
    public static IThrowableManager getThrowableManager() {
        return CgcTactical.throwableManager;
    }
    private static IThrowableProjectileManager throwableProjectileManager;
    public static IThrowableProjectileManager getThrowableProjectileManager() {
        return CgcTactical.throwableProjectileManager;
    }
    /**
     * @deprecated 除非需要深度定制, 否则不应该调用
     */
    @Deprecated(forRemoval = false)
    public static void setMeleeManager(@NotNull IMeleeManager meleeManager) {
        CgcTactical.meleeManager = meleeManager;
    }
    @Deprecated(forRemoval = false)
    public static void setThrowableManager(@NotNull IThrowableManager throwableManager) {
        CgcTactical.throwableManager = throwableManager;
    }
    /**
     * @deprecated 除非需要深度定制, 否则不应该调用
     */
    @Deprecated(forRemoval = false)
    public static void setThrowableProjectileManager(@NotNull IThrowableProjectileManager throwableProjectileManager) {
        CgcTactical.throwableProjectileManager = throwableProjectileManager;
    }
}
