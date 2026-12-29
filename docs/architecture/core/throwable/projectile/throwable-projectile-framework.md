[English](#English)

```mermaid
flowchart RL
	subgraph CGCTactical
		%% --------IThrowableProjectileSubManager分形--------
		subgraph IThrowableProjectileSubManager
			subgraph IThrowableProjectileMainManager
				IThrowableProjectileManager
				ThrowableProjectileManagerGroup@{ shape: st-rect }
			end
			IThrowableProjectileEffectManager & IThrowableProjectileImpactManager & IThrowableProjectilePhysicsManager & IThrowableProjectileProcessManager <--> ThrowableProjectileManagerGroup
			ThrowableProjectileManagerGroup <--> IThrowableProjectileManager
		end

		%% --------实现类--------
		ThrowableProjectileManager ==> IThrowableProjectileManager@{ shape: fr-rect }
		ThrowableProjectileEffectManager ==> IThrowableProjectileEffectManager@{ shape: div-rect }
		ThrowableProjectileImpactManager ==> IThrowableProjectileImpactManager@{ shape: div-rect }
		ThrowableProjectilePhysicsManager ==> IThrowableProjectilePhysicsManager@{ shape: div-rect }
		ThrowableProjectileProcessManager ==> IThrowableProjectileProcessManager@{ shape: div-rect }
	end

	%% --------外部调用--------
	IThrowableProjectileManager <==> User@{ shape: brace-r }
```

# 投射物框架

投射物（`ThrowableProjectile`）的 tick 流程由投射物管理器框架驱动，设计为**主管理器**调度各**子管理器**，将各功能拆分至子管理器：

|投射物子管理器|对应接口名称|职责简述|
|:--|:--|:--|
|投射物管理器（主管理器）|`IThrowableProjectileManager`|持有投射物管理器组|
|投射物效果管理器|`IThrowableProjectileEffectManager`|生成视觉/音效效果|
|投射物作用管理器|`IThrowableProjectileImpactManager`|处理投射物与对象相互作用造成的影响|
|投射物物理管理器|`IThrowableProjectilePhysicsManager`|计算物理状态|
|投射物进程管理器|`IThrowableProjectileProcessManager`|调度各子管理器|

### 投射物子管理器
> 主管理器及子管理器都实现的接口

[![IThrowableProjectileSubManager](/docs/api/core/throwable/projectile/IThrowableProjectileSubManager.md)](/docs/api/core/throwable/projectile/IThrowableProjectileSubManager.md)

#### 投射物管理器组

主管理器可持有的子管理器的组合，以`managerGroupTag`标识
- 模组内置及默认组合的`managerGroupTag`为 "default"

[![ThrowableProjectileManagerGroup](/docs/api/core/throwable/projectile/ThrowableProjectileManagerGroup.md)](/docs/api/core/throwable/projectile/ThrowableProjectileManagerGroup.md)

## 投射物管理器
> 前往[投射物管理器](./throwable-projectile-manager.md)

## 投射物效果管理器
> 前往[投射物效果管理器](./effect/throwable-projectile-effect-manager.md)

## 投射物作用管理器
> 前往[投射物作用管理器](./impact/throwable-projectile-impact-manager.md)

## 投射物物理管理器
> 前往[投射物物理管理器](./physics/throwable-projectile-physics-manager.md)

## 投射物进程管理器
> 前往[投射物进程管理器](./process/throwable-projectile-process-manager.md)

# English

The tick flow of throwable projectiles (`ThrowableProjectile`) is driven by the throwable projectile manager framework, designed with a **Main Manager** orchestrating various **Sub-Managers**, splitting functionalities into distinct components:

|Throwable Projectile Sub-Manager|Corresponding Interface|Responsibility Summary|
|:--|:--|:--|
|Throwable Projectile Manager (Main)|`IThrowableProjectileManager`|Holds the throwable projectile manager group|
|Throwable Projectile Effect Manager|`IThrowableProjectileEffectManager`|Generates visual/sound effects|
|Throwable Projectile Impact Manager|`IThrowableProjectileImpactManager`|Handles effects caused by interactions between throwable projectiles and targets|
|Throwable Projectile Physics Manager|`IThrowableProjectilePhysicsManager`|Calculates physical states|
|Throwable Projectile Process Manager|`IThrowableProjectileProcessManager`|Orchestrates other sub-managers|

### Throwable Projectile Sub-Manager
> The common interface implemented by both the Main Manager and all Sub-Managers

[![IThrowableProjectileSubManager](/docs/api/core/throwable/projectile/IThrowableProjectileSubManager.md)](/docs/api/core/throwable/projectile/IThrowableProjectileSubManager.md)

#### Throwable Projectile Manager Group

A combination of sub-managers that the Main Manager can hold, identified by `managerGroupTag`.
- The built-in and default combination's `managerGroupTag` is "default".

[![ThrowableProjectileManagerGroup](/docs/api/core/throwable/projectile/ThrowableProjectileManagerGroup.md)](/docs/api/core/throwable/projectile/ThrowableProjectileManagerGroup.md)

## Throwable Projectile Manager
> Go to [Throwable Projectile Manager](./throwable-projectile-manager.md#English)

## Throwable Projectile Effect Manager
> Go to [Throwable Projectile Effect Manager](./effect/throwable-projectile-effect-manager.md#English)

## Throwable Projectile Impact Manager
> Go to [Throwable Projectile Impact Manager](./impact/throwable-projectile-impact-manager.md#English)

## Throwable Projectile Physics Manager
> Go to [Throwable Projectile Physics Manager](./physics/throwable-projectile-physics-manager.md#English)

## Throwable Projectile Process Manager
> Go to [Throwable Projectile Process Manager](./process/throwable-projectile-process-manager.md#English)
