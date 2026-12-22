package dev.xcolorful.cgctactical.core.api.throwable.projectile;

import org.jetbrains.annotations.NotNull;

/*
 * Go to BattleRoyale GameManager 的设计
 */
public interface IThrowableProjectileMainManager extends IThrowableProjectileSubManager {

    boolean registerRuntimeGroup(ThrowableProjectileManagerGroup throwableProjectileManagerGroup);

    @NotNull ThrowableProjectileManagerGroup getProjectileManagerGroup(String managerGroupTag);
}
