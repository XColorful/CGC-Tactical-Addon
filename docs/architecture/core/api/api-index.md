[English](#English)

# API索引

## 实体
> _./core/api/entity_

- [ILivingCombatant](/docs/api/core/entity/ILivingCombatant.md)：战斗生物
- [IThrowableProjectile](/docs/api/core/entity/IThrowableProjectile.md)：投射物
	- [ThrowableProjectileProperty](/docs/api/core/entity/ThrowableProjectileProperty.md)：投射物属性

## 物品
> _./core/api/item_

- [IMelee](/docs/api/core/item/IMelee.md)：近战接口
- [IThrowable](/docs/api/core/item/IThrowable.md)：投掷物接口
- [IConsumable](/docs/api/core/item/IConsumable.md)：消耗品接口

## 近战
> _./core/api/melee_

- [IMeleeManager](/docs/api/core/melee/IMeleeManager.md)：近战管理器（全能易用门面）
	> - [IMeleeMainManager](/docs/api/core/melee/IMeleeMainManager.md)：近战主管理器，提供子管理器及热插拔
	> - [MeleeManagerGroup](/docs/api/core/melee/MeleeManagerGroup.md)：近战管理器组
- [IMeleeSubManager](/docs/api/core/melee/IMeleeSubManager.md)：近战子管理器（主/子管理器同构，即`IMeleeManager`也是`IMeleeSubManager`）
	- Attack：近战攻击
		- [IMeleeAttackManager](/docs/api/core/melee/attack/IMeleeAttackManager.md)：近战攻击管理器
	- Physics：近战物理
		- [IMeleePhysicsManager](/docs/api/core/melee/physics/IMeleePhysicsManager.md)：近战物理管理器
- [IMeleeRuntime](/docs/api/core/melee/IMeleeRuntime.md)：近战运行时接口，聚合近战子管理器 Runtime 接口

## 资源
> _./core/api/resource_

- [ResourceApi](/docs/api/core/resource/ResourceApi.md)：资源API（全能易用门面），提供数据包资源获取

## 投掷物
> _./core/api/throwable_

- [IThrowableManager](/docs/api/core/throwable/IThrowableManager.md)：投掷物管理器（全能易用门面）
	> - [IThrowableMainManager](/docs/api/core/throwable/IThrowableMainManager.md)：投掷物主管理器，提供子管理器及热插拔
	> - [ThrowableManagerGroup](/docs/api/core/throwable/ThrowableManagerGroup.md)：投掷物管理器组
- [IThrowableSubManager](/docs/api/core/throwable/IThrowableSubManager.md)：投掷物子管理器（主/子管理器同构，即`IThrowableManager`也是`IThrowableSubManager`）
	- Impact：投掷物作用
		- [IThrowableImpactManager](/docs/api/core/throwable/impact/IThrowableImpactManager.md)：投掷物作用管理器
	- Process：投掷物进程
		- [IThrowableProcessManager](/docs/api/core/throwable/process/IThrowableProcessManager.md)：投掷物进程管理器
- [IThrowableRuntime](/docs/api/core/throwable/IThrowableRuntime.md)：投掷物运行时接口，聚合投掷物子管理器 Runtime 接口

### 投射物
> _./core/api/throwable/projectile_

- [IThrowableProjectileManager](/docs/api/core/throwable/projectile/IThrowableProjectileManager.md)：投射物管理器（全能易用门面）
	> - [IThrowableProjectileMainManager](/docs/api/core/throwable/projectile/IThrowableProjectileMainManager.md)：投射物主管理器，提供子管理器及热插拔
	> - [ThrowableProjectileManagerGroup](/docs/api/core/throwable/projectile/ThrowableProjectileManagerGroup.md)：投射物管理器组
- [IThrowableProjectileSubManager](/docs/api/core/throwable/projectile/IThrowableProjectileSubManager.md)：投射物子管理器（主/子管理器同构，即`IThrowableProjectileManager`也是`IThrowableProjectileSubManager`）
	- Effect：投射物效果
		- [IThrowableProjectileEffectManager](/docs/api/core/throwable/projectile/effect/IThrowableProjectileEffectManager.md)：投射物效果管理器
	- Impact：投射物作用
		- [IThrowableProjectileImpactManager](/docs/api/core/throwable/projectile/impact/IThrowableProjectileImpactManager.md)：投射物作用管理器
	- Physics：投射物物理
		- [IThrowableProjectilePhysicsManager](/docs/api/core/throwable/projectile/physics/IThrowableProjectilePhysicsManager.md)：投射物物理管理器
	- Process：投射物进程
		- [IThrowableProjectileProcessManager](/docs/api/core/throwable/projectile/process/IThrowableProjectileProcessManager.md)：投射物进程管理器
- [IThrowableProjectileRuntime](/docs/api/core/throwable/projectile/IThrowableProjectileRuntime.md)：投射物运行时接口，聚合投射物子管理器 Runtime 接口

# English

## Entity
> _./core/api/entity_

- [ILivingCombatant](/docs/api/core/entity/ILivingCombatant.md): Living combatant
- [IThrowableProjectile](/docs/api/core/entity/IThrowableProjectile.md): Throwable projectile
	- [ThrowableProjectileProperty](/docs/api/core/entity/ThrowableProjectileProperty.md): Throwable projectile property

## Item
> _./core/api/item_

- [IMelee](/docs/api/core/item/IMelee.md): Melee interface
- [IThrowable](/docs/api/core/item/IThrowable.md): Throwable interface
- [IConsumable](/docs/api/core/item/IConsumable.md): Consumable interface

## Melee
> _./core/api/melee_

- [IMeleeManager](/docs/api/core/melee/IMeleeManager.md): Melee manager (almighty easy-to-use facade)
	> - [IMeleeMainManager](/docs/api/core/melee/IMeleeMainManager.md): Melee main manager, provides sub-managers and hot-swapping
	> - [MeleeManagerGroup](/docs/api/core/melee/MeleeManagerGroup.md): Melee manager group
- [IMeleeSubManager](/docs/api/core/melee/IMeleeSubManager.md): Melee sub-manager (isomorphic to main/sub manager, i.e., `IMeleeManager` is also `IMeleeSubManager`)
	- Attack:
		- [IMeleeAttackManager](/docs/api/core/melee/attack/IMeleeAttackManager.md): Melee attack manager
	- Physics:
		- [IMeleePhysicsManager](/docs/api/core/melee/physics/IMeleePhysicsManager.md): Melee physics manager
- [IMeleeRuntime](/docs/api/core/melee/IMeleeRuntime.md): Melee runtime interface, aggregating Melee sub-manager Runtime interfaces

## Resource
> _./core/api/resource_

- [ResourceApi](/docs/api/core/resource/ResourceApi.md): Resource API (almighty easy-to-use facade), provides Datapack resource retrieval

## Throwable
> _./core/api/throwable_

- [IThrowableManager](/docs/api/core/throwable/IThrowableManager.md): Throwable manager (almighty easy-to-use facade)
	> - [IThrowableMainManager](/docs/api/core/throwable/IThrowableMainManager.md): Throwable main manager, provides sub-managers and hot-swapping
	> - [ThrowableManagerGroup](/docs/api/core/throwable/ThrowableManagerGroup.md): Throwable manager group
- [IThrowableSubManager](/docs/api/core/throwable/IThrowableSubManager.md): Throwable sub-manager (isomorphic to main/sub manager, i.e., `IThrowableManager` is also `IThrowableSubManager`)
	- Impact:
		- [IThrowableImpactManager](/docs/api/core/throwable/impact/IThrowableImpactManager.md): Throwable impact manager
	- Process:
		- [IThrowableProcessManager](/docs/api/core/throwable/process/IThrowableProcessManager.md): Throwable process manager
- [IThrowableRuntime](/docs/api/core/throwable/IThrowableRuntime.md): Throwable runtime interface, aggregating Throwable sub-manager Runtime interfaces

### Throwable Projectile
> _./core/api/throwable/projectile_

- [IThrowableProjectileManager](/docs/api/core/throwable/projectile/IThrowableProjectileManager.md): Throwable projectile manager (almighty easy-to-use facade)
	> - [IThrowableProjectileMainManager](/docs/api/core/throwable/projectile/IThrowableProjectileMainManager.md): Throwable projectile main manager, provides sub-managers and hot-swapping
	> - [ThrowableProjectileManagerGroup](/docs/api/core/throwable/projectile/ThrowableProjectileManagerGroup.md): Throwable projectile manager group
- [IThrowableProjectileSubManager](/docs/api/core/throwable/projectile/IThrowableProjectileSubManager.md): Throwable projectile sub-manager (isomorphic to main/sub manager, i.e., `IThrowableProjectileManager` is also `IThrowableProjectileSubManager`)
	- Effect:
		- [IThrowableProjectileEffectManager](/docs/api/core/throwable/projectile/effect/IThrowableProjectileEffectManager.md): Throwable projectile effect manager
	- Impact:
		- [IThrowableProjectileImpactManager](/docs/api/core/throwable/projectile/impact/IThrowableProjectileImpactManager.md): Throwable projectile impact manager
	- Physics:
		- [IThrowableProjectilePhysicsManager](/docs/api/core/throwable/projectile/physics/IThrowableProjectilePhysicsManager.md): Throwable projectile physics manager
	- Process:
		- [IThrowableProjectileProcessManager](/docs/api/core/throwable/projectile/process/IThrowableProjectileProcessManager.md): Throwable projectile process manager
- [IThrowableProjectileRuntime](/docs/api/core/throwable/projectile/IThrowableProjectileRuntime.md): Throwable projectile runtime interface, aggregating Throwable projectile sub-manager Runtime interfaces
