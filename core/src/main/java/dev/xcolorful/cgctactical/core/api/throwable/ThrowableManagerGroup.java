package dev.xcolorful.cgctactical.core.api.throwable;

import dev.xcolorful.cgctactical.core.api.throwable.impact.IThrowableImpactManager;
import dev.xcolorful.cgctactical.core.api.throwable.process.IThrowableProcessManager;
import org.jetbrains.annotations.NotNull;

/*
文档译名: 投掷物管理器组 (XiaoColorful译)
 */
public record ThrowableManagerGroup(String managerGroupTag,
                                    @NotNull IThrowableImpactManager throwableImpactManager,
                                    @NotNull IThrowableProcessManager throwableProcessManager) {
}
