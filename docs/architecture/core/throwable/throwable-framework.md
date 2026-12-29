[English](#English)

```mermaid
flowchart RL
	subgraph CGCTactical
		%% --------IThrowableSubManager分形--------
		subgraph IThrowableSubManager
			subgraph IThrowableMainManager
				IThrowableManager
				ThrowableManagerGroup@{ shape: st-rect }
			end
			IThrowableImpactManager & IThrowableProcessManager <--> ThrowableManagerGroup
			ThrowableManagerGroup <--> IThrowableManager
		end

		%% --------实现类--------
		ThrowableManager ==> IThrowableManager@{ shape: fr-rect }
		ThrowableImpactManager ==> IThrowableImpactManager@{ shape: div-rect }
		ThrowableProcessManager ==> IThrowableProcessManager@{ shape: div-rect }
	end

	%% --------外部调用--------
	IThrowableManager <==> User@{ shape: brace-r }
```

# 投掷物框架

投掷物框架设计为**主管理器**调度各**子管理器**，将各功能拆分至子管理器：

|投掷物子管理器|对应接口名称|职责简述|
|:--|:--|:--|
|投掷物管理器（主管理器）|`IThrowableManager`|调度其他投掷物子管理器|
|投掷物作用管理器|`IThrowableImpactManager`|处理投掷物物品使用逻辑|
|投掷物进程管理器|`IThrowableProcessManager`|处理投掷物物品使用中逻辑|

### 投掷物子管理器
> 主管理器及子管理器都实现的接口

[![IThrowableSubManager](/docs/api/core/throwable/IThrowableSubManager.md)](/docs/api/core/throwable/IThrowableSubManager.md)

#### 投掷物管理器组

主管理器可持有的子管理器的组合，以`managerGroupTag`标识
- 模组内置及默认组合的`managerGroupTag`为 "default"

[![ThrowableManagerGroup](/docs/api/core/throwable/ThrowableManagerGroup.md)](/docs/api/core/throwable/ThrowableManagerGroup.md)

## 投掷物管理器
> 前往[投掷物管理器](./throwable-manager.md)

## 投掷物作用管理器
> 前往[投掷物作用管理器](./impact/throwable-impact-manager.md)

## 投掷物进程管理器
> 前往[投掷物进程管理器](./process/throwable-process-manager.md)

## 投射物
投射物（`ThrowableProjectile`）的 tick 流程由独立的投射物管理器框架驱动：
> 前往[投射物框架](./projectile/throwable-projectile-framework.md)

# English

The throwable framework is designed with a **Main Manager** orchestrating various **Sub-Managers**, splitting functionalities into distinct components:

|Throwable Sub-Manager|Corresponding Interface|Responsibility Summary|
|:--|:--|:--|
|Throwable Manager (Main)|`IThrowableManager`|Orchestrates other Throwable Sub-Managers|
|Throwable Impact Manager|`IThrowableImpactManager`|Handles throwable item use logic|
|Throwable Process Manager|`IThrowableProcessManager`|Handles logic while a throwable item is in use|

### Throwable Sub-Manager
> The common interface implemented by both the Main Manager and all Sub-Managers

[![IThrowableSubManager](/docs/api/core/throwable/IThrowableSubManager.md)](/docs/api/core/throwable/IThrowableSubManager.md)

#### Throwable Manager Group

A combination of sub-managers that the Main Manager can hold, identified by `managerGroupTag`.
- The built-in and default combination's `managerGroupTag` is "default".

[![ThrowableManagerGroup](/docs/api/core/throwable/ThrowableManagerGroup.md)](/docs/api/core/throwable/ThrowableManagerGroup.md)

## Throwable Manager
> Go to [Throwable Manager](./throwable-manager.md#English)

## Throwable Impact Manager
> Go to [Throwable Impact Manager](./impact/throwable-impact-manager.md#English)

## Throwable Process Manager
> Go to [Throwable Process Manager](./process/throwable-process-manager.md#English)

## Throwable Projectile
The tick flow of Throwable projectiles (`ThrowableProjectile`) is driven by a separate Throwable projectile manager framework:
> Go to [Throwable Projectile Framework](./projectile/throwable-projectile-framework.md#English)
