package dev.xcolorful.cgctactical.client.resource.instance.assets;

import dev.xcolorful.cgctactical.client.animation.statemachine.ThrowableAnimStateContext;
import dev.xcolorful.cgctactical.client.model.TacticalModelObject;
import dev.xcolorful.cgctactical.client.resource.assets.display.ThrowableDisplay;
import dev.xcolorful.customgun.client.animation.AnimationHelper;
import dev.xcolorful.customgun.client.animation.controller.AnimController;
import dev.xcolorful.customgun.client.animation.statemachine.LuaAnimStateMachine;
import dev.xcolorful.customgun.client.api.minecraft.model._ItemTransform;
import dev.xcolorful.customgun.client.resource.assets.animation.BedrockAnimation;
import dev.xcolorful.customgun.client.resource.assets.model.BedrockModel;
import dev.xcolorful.customgun.client.resource.assets.script.AssetsScript;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ThrowableDisplayInstance extends _AssetsDisplayInstance<ThrowableDisplay> {

    private @Nullable TacticalModelObject modelObject;
    private @Nullable LuaAnimStateMachine<ThrowableAnimStateContext> animStateMachine;

    private ThrowableDisplayInstance(@NotNull ThrowableDisplay pojo) {
        super(pojo);
    }

    public static @Nullable ThrowableDisplayInstance fromPojo(ThrowableDisplay pojo) {
        if (pojo == null) return null;
        ThrowableDisplayInstance instance = new ThrowableDisplayInstance(pojo);
        if (!instance.isPojoValid()) return null;
        else return instance;
    }

    @Override public boolean resetCache() {
        if (!super.resetCache()) return false;

        @Nullable BedrockModel model = this.getModel();
        if (model != null) this.modelObject = TacticalModelObject.fromPojo(model);

        if (this.modelObject != null) {
            @Nullable BedrockAnimation animation = this.getAnimation();
            @Nullable AssetsScript script = this.getScript();
            if (animation != null && script != null && script.isValid()) {
                AnimController animController = AnimationHelper.createControllerFromBedrock(animation, this.modelObject);
                this.animStateMachine = new LuaAnimStateMachine.Builder<ThrowableAnimStateContext>()
                        .setController(animController)
                        .setLuaScripts(script.getResultTable())
                        .build();
            }
        }

        return true;
    }

    // --------Getter--------

    public @Nullable TacticalModelObject getModelObject() {
        return this.modelObject;
    }
    public @Nullable LuaAnimStateMachine<ThrowableAnimStateContext> getAnimStateMachine() {
        return this.animStateMachine;
    }

    // --------Deprecated--------

    @Deprecated public @Nullable LuaAnimStateMachine<ThrowableAnimStateContext> getStateMachine() {
        return this.getAnimStateMachine();
    }
    /**
     * <ul>
     *     <li>这又不是缓存字段，直接就取pojo调getter，干嘛还要在instance又包一层封装呢？</li>
     *     <li>对于 {@code .getA().getB().getC().getD()} 这种脑残东西完全可以拿项目代码规范来隔离观测复杂度</li>
     *     <li>api不统一就好像在到处拉屎，要铲屎都没个集中地，历史遗留的糟粕到底是怎么能越滚越大的？</li>
     * </ul>
     */
    @Deprecated public @Nullable _ItemTransform getEntityTransform() {
        return this.getPojo().getEntityTransform();
    }
}
