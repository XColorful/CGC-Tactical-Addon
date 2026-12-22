package dev.xcolorful.cgctactical.core.init;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.IThrowableProjectileManager;
import dev.xcolorful.cgctactical.core.api.throwable.projectile.ThrowableProjectileManagerGroup;
import dev.xcolorful.cgctactical.core.network.NetworkHandler;
import dev.xcolorful.cgctactical.core.throwable.projectile.effect.ThrowableProjectileEffectManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.cloud.CloudImpactManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.ExplodeImpactManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.stun.StunImpactManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.physics.ThrowableProjectilePhysicsManager;
import dev.xcolorful.cgctactical.core.throwable.projectile.process.ThrowableProjectileProcessManager;

public class CommonSetup {

    private static final CommonSetup INSTANCE = new CommonSetup();
    public static CommonSetup get() {
        return INSTANCE;
    }
    private CommonSetup() {}

    public void onCommonSetup() {
        NetworkHandler.get().registerMessages();
        { // 内置 ThrowableProjectileManager group
            // 不单独抽一个方法了（提示你不用mixin了），默认注册，如果要覆盖就低优先级监听平台侧事件自行再次注册
            IThrowableProjectileManager throwableProjectileManager = CgcTactical.getThrowableProjectileManager();
            /*
            TODO 实际上这个地方注册字符串提不提枚举都可行，因为官方属于霸道的“默认”
             而且提了枚举也只是官方内置扩展，需要提成ICustomInputCategory这种接口枚举，像registerInputCategory加上注册
             目前manager group不带modid前缀是临时方案，以后会换成带modid
             */
            throwableProjectileManager.registerRuntimeGroup(new ThrowableProjectileManagerGroup("explode",
                    ThrowableProjectileEffectManager.INSTANCE,
                    ExplodeImpactManager.INSTANCE,
                    ThrowableProjectilePhysicsManager.INSTANCE,
                    ThrowableProjectileProcessManager.INSTANCE));
            throwableProjectileManager.registerRuntimeGroup(new ThrowableProjectileManagerGroup("cloud",
                    ThrowableProjectileEffectManager.INSTANCE,
                    CloudImpactManager.INSTANCE,
                    ThrowableProjectilePhysicsManager.INSTANCE,
                    ThrowableProjectileProcessManager.INSTANCE));
            throwableProjectileManager.registerRuntimeGroup(new ThrowableProjectileManagerGroup("stun",
                    ThrowableProjectileEffectManager.INSTANCE,
                    StunImpactManager.INSTANCE,
                    ThrowableProjectilePhysicsManager.INSTANCE,
                    ThrowableProjectileProcessManager.INSTANCE));
        }
    }
}
