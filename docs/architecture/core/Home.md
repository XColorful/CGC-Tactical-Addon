[English](#English)

# 架构总览

> 本文档作为项目架构的导航索引

## 项目结构

基于`dev.xcolorful.cgctactical.core`顶层包的模块划分

### API
> _./core/api_

- [API索引](./api/api-index.md)：通过接口分类和职责介绍进行筛选，并传送至 _./docs/api_ 下内容以查看详细参数

### 配置
> _./core/config_

- GrenadeConfig：手雷配置
- MeleeConfig：近战配置
- SyncConfig：同步配置

### 实体
> _./core/entity_

- Throwable Projectile：投射物
	- ThrowableProjectile：投射物
	- EffectCloudEntity：效果云
- Living Combatant (aspect)：战斗生物（切面）
	- LivingCombatantCooldown：物品冷却、近战冷却
	- LivingCombatantDraw：切换物品
	- LivingCombatantMelee：近战
	- LivingCombatantSprint：冲刺

### GUI
> _./core/gui_

- Tooltip：提示框
	- ConsumableTooltip：消耗品提示框
	- MeleeTooltip：近战提示框
	- ThrowableTooltip：投掷物提示框

### 初始化
> _./core/init_

- Registry：模组注册表
	- ModCreativeTabs：创造模式栏
	- ModItems：模组物品
	- ModParticles：模组粒子
- CommonSetup：双端设置
- ModConfig：模组配置初始化

### 物品
> _./core/item_

- Consumable：消耗品
	- [ConsumableItem](./item/consumable/consumable-item.md)：消耗品物品
- Melee：近战
	- [MeleeItem](./item/melee/melee-item.md)：近战物品
- Throwable：投掷物
	- [ThrowableItem](./item/throwable/throwable-item.md)：投掷物物品

### 近战
> _./core/melee_

[近战框架](./melee/melee-framework.md)
- [近战网络模型](./melee/melee-network-model.md)：蓄力/攻击/超时的时序与数值边界
- [MeleeManager](./melee/melee-manager.md)：近战管理器（全能易用门面）

🤔深度定制近战：[注册近战管理器组](./melee/register-melee-manager-group.md)
- Attack：近战攻击
	- [MeleeAttackManager](./melee/attack/melee-attack-manager.md)：近战攻击管理器
- Physics：近战物理
	- [MeleePhysicsManager](./melee/physics/melee-physics-manager.md)：近战物理管理器

### Mixin
> _./core/mixin_

- Entity：实体

### 网络
> _./core/network_

- Message：网络消息
	- 客户端->服务端消息
	- 服务端->客户端消息
- NetworkHandler：网络处理器（注册网络消息、发送消息）

### 资源
> _./core/resource_

[资源文件说明](/docs/wiki/resource/Resource%20introduction.md#数据包)：
- Data：数据包POJO
- Instance：POJO对象
	- Data：数据包POJO对象
- Network：数据同步
	- SyncDataType：同步的数据包POJO类型

### 投掷物
> _./core/throwable_

[投掷物框架](./throwable/throwable-framework.md)
- [ThrowableManager](./throwable/throwable-manager.md)：投掷物管理器（全能易用门面）

🤔深度定制投掷物：[注册投掷物管理器组](./throwable/register-throwable-manager-group.md)
- Impact：投掷物作用
	- [ThrowableImpactManager](./throwable/impact/throwable-impact-manager.md)：投掷物作用管理器
- Process：投掷物进程
	- [ThrowableProcessManager](./throwable/process/throwable-process-manager.md)：投掷物进程管理器

[投射物框架](./throwable/projectile/throwable-projectile-framework.md)
- [ThrowableProjectileManager](./throwable/projectile/throwable-projectile-manager.md)：投射物管理器（全能易用门面）

🤔深度定制投射物：[注册投射物管理器组](./throwable/projectile/register-throwable-projectile-manager-group.md)
- Effect：投射物效果
	- [ThrowableProjectileEffectManager](./throwable/projectile/effect/throwable-projectile-effect-manager.md)：投射物效果管理器
- Impact：投射物作用
	- [ThrowableProjectileImpactManager](./throwable/projectile/impact/throwable-projectile-impact-manager.md)：投射物作用管理器
- Physics：投射物物理
	- [ThrowableProjectilePhysicsManager](./throwable/projectile/physics/throwable-projectile-physics-manager.md)：投射物物理管理器
- Process：投射物进程
	- [ThrowableProjectileProcessManager](./throwable/projectile/process/throwable-projectile-process-manager.md)：投射物进程管理器

### 工具
> _./core/util_

> 统一封装项目通用能力
> 
> 当存在对应工具时，必须优先使用工具提供的统一接口，而非直接调用平台或 Minecraft API，以保持一致性与兼容性

- HitVolumeUtils：近战判定体积标准检测工具
	- 统一实现 cone/ray/obb 的候选收集、视线遮挡与射线命中检测，内部复用 `RayTraceUtils`
- SendUtils：网络消息统一发送入口
	- 所有消息发送均通过此处，与网络实现（`NetworkHandler`）解耦

# English

> This document serves as a navigation index for the project architecture

## Project Structure

Module division based on the `dev.xcolorful.cgctactical.core` top-level package

### API
> _./core/api_

- [API Index](./api/api-index.md#English): Filter by interface classification and responsibility introduction, and link to content under _./docs/api_ to view detailed parameters

### Config
> _./core/config_

- GrenadeConfig: Grenade config
- MeleeConfig: Melee config
- SyncConfig: Sync config

### Entity
> _./core/entity_

- Throwable Projectile:
	- ThrowableProjectile: Throwable projectile
	- EffectCloudEntity: Effect cloud
- Living Combatant (aspect):
	- LivingCombatantCooldown: Item cooldown, melee cooldown
	- LivingCombatantDraw: Draw item
	- LivingCombatantMelee: Melee
	- LivingCombatantSprint: Sprint

### GUI
> _./core/gui_

- Tooltip:
	- ConsumableTooltip: Consumable tooltip
	- MeleeTooltip: Melee tooltip
	- ThrowableTooltip: Throwable tooltip

### Initialization
> _./core/init_

- Registry: Mod registry
	- ModCreativeTabs: Creative mode tabs
	- ModItems: Mod items
	- ModParticles: Mod particles
- CommonSetup: Common set up
- ModConfig: Mod config initialization

### Item
> _./core/item_

- Consumable:
	- [ConsumableItem](./item/consumable/consumable-item.md): Consumable item
- Melee:
	- [MeleeItem](./item/melee/melee-item.md): Melee item
- Throwable:
	- [ThrowableItem](./item/throwable/throwable-item.md): Throwable item

### Melee
> _./core/melee_

[Melee Framework](./melee/melee-framework.md#English):
- [Melee Network Model](./melee/melee-network-model.md#English): charge/attack/timeout timing and numeric boundaries
- [MeleeManager](./melee/melee-manager.md#English): Melee manager (almighty easy-to-use facade)

🤔Deeply customized melee: [Register MeleeManagerGroup](./melee/register-melee-manager-group.md)
- Attack:
	- [MeleeAttackManager](./melee/attack/melee-attack-manager.md#English): Melee attack manager
- Physics:
	- [MeleePhysicsManager](./melee/physics/melee-physics-manager.md#English): Melee physics manager

### Mixin
> _./core/mixin_

- Entity: Entity

### Network
> _./core/network_

- Message: Network messages
	- Client -> Server message
	- Server -> Client message
- NetworkHandler: Network handler (register network messages, send messages)

### Resource
> _./core/resource_

[Resource-introduction](/docs/wiki/resource/Resource%20introduction.md#Datapack):
- Data: Datapack POJO
- Instance: POJO object
	- Data: Datapack POJO object
- Network: Data sync
	- SyncDataType: The type of synced datapack POJO

### Throwable
> _./core/throwable_

[Throwable Framework](./throwable/throwable-framework.md#English)
- [ThrowableManager](./throwable/throwable-manager.md#English): Throwable manager (almighty easy-to-use facade)

🤔Deeply customized throwable: [Register ThrowableManagerGroup](./throwable/register-throwable-manager-group.md)
- Impact:
	- [ThrowableImpactManager](./throwable/impact/throwable-impact-manager.md#English): Throwable impact manager
- Process:
	- [ThrowableProcessManager](./throwable/process/throwable-process-manager.md#English): Throwable process manager

Throwable projectile (`core/throwable/projectile`):
[Throwable Projectile Framework](./throwable/projectile/throwable-projectile-framework.md#English)
- [ThrowableProjectileManager](./throwable/projectile/throwable-projectile-manager.md#English): Throwable projectile manager (almighty easy-to-use facade)

🤔Deeply customized throwable projectile: [Register ThrowableProjectileManagerGroup](./throwable/projectile/register-throwable-projectile-manager-group.md)
- Effect:
	- [ThrowableProjectileEffectManager](./throwable/projectile/effect/throwable-projectile-effect-manager.md#English): Throwable projectile effect manager
- Impact:
	- [ThrowableProjectileImpactManager](./throwable/projectile/impact/throwable-projectile-impact-manager.md#English): Throwable projectile impact manager
- Physics:
	- [ThrowableProjectilePhysicsManager](./throwable/projectile/physics/throwable-projectile-physics-manager.md#English): Throwable projectile physics manager
- Process:
	- [ThrowableProjectileProcessManager](./throwable/projectile/process/throwable-projectile-process-manager.md#English): Throwable projectile process manager

### Utility
> _./core/util_

> Shared wrappers for common project functionality.
>
> When an equivalent utility exists, it must be used instead of calling platform or Minecraft APIs directly, to preserve consistency and compatibility.

- HitVolumeUtils: Standard detection utilities for melee hit volumes
	- Implements candidate collection, line-of-sight and ray-hit detection for cone/ray/obb, reusing `RayTraceUtils`
- SendUtils: Unified entry point for sending network messages
	- All network messages must be sent through this utility, decoupling callers from the underlying `NetworkHandler`
