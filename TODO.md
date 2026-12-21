# 功能 TODO

> 对照 LesRaisins Tactical Equipements 0.4.3 与 [`docs-lrtactical/Migration Mapping.md`](./docs-lrtactical/Migration%20Mapping.md) 核对。
> PR 命名与顺序参照 CGC 前 50 个 PR（如 `Projectile-skeleton` → `Projectile-runtime-impl`、`Gun-runtime-impl`、`Input-skeleton`、`*-compat`）：先骨架/API，再实现，最后修正与兼容。

## 资产约束

- LRTactical 原资产为 **All Rights Reserved**，禁止拷贝或改写其任何资源文件（`models` / `textures` / `sounds` / `animations` / `scripts` / `display` / `geo_models` / `lang` 等）
- 本模组自带资产只能使用 CGC 的 **CC-BY-SA-4.0** 占位空文件（如 `customgun:textures/blank_128x128.png`、`white_*.png`、`sounds/sound/0.001.ogg` 及 `sounds.json` 占位事件），或自建等效的 CC-BY-SA 空占位文件
- 真实模型/贴图/音效由外部资源包按 `cgc_display` 与数据包提供；缺少资源时沿用现有渲染器的缺失材质回退

## 已完成（不再单列 PR）

- 资源读取：Melee / Throwable / Consumable 的 index、data、display 读取、网络同步与客户端缓存
- 近战物品与逻辑：`MeleeItem`、管理器框架、攻击/物理、输入、渲染、Tooltip
- 投掷物物品与骨架：`ThrowableItem` 的 `use` / `onUseTick` / `releaseUsing`、冷却与堆叠、投掷物管理器框架，以及除实体生成外的运行时逻辑（准备时间、温雷超时、冷却、扣减）
- 客户端物品渲染、Tooltip、配置项与网络骨架（`S2CMessageResourceSound`、`S2CMessageSplashParticle` 已实现）

## 待完成（按预计 PR 顺序）

### 1. `Throwable-entity-impl` — 投掷物实体框架（与 CGC `GunProjectile` / `ProjectileManager` 同构，管理器名 `ThrowableProjectileManager`）

- 总体结构：
  - 实体侧新增 `ThrowableProjectile`（类比 `GunProjectile`）：**只注册这一个投掷物实体类型**，不按 LRTactical 拆 `GrenadeEntity` / `SmokeGrenadeEntity` / `StunGrenadeEntity` / `EffectCloudGrenadeEntity` 子类，也不为各类型单独注册 EntityType
  - 原 LRTactical 各投掷物子类的行为改由 `manager_group` 动态选择对应的 `ThrowableProjectileManagerGroup`（`ThrowableProjectile` 存 `managerGroupTag`，tick 时从 `ThrowableProjectileManager` 取对应组调度），而不是按实体子类区分
  - 新增 `ThrowableProjectileManager`（类比 `ProjectileManager`）负责投掷物实体运行时；现有物品侧 `ThrowableManager`（`releaseUsing` / `throwItem` / `tickUse`）继续负责物品使用与生成，`throwItem` 内创建 `ThrowableProjectile`
  - `SpEffectCloudEntity` 作为区域云效果实体单独保留
- 实体（`core/entity/throwable`）：
  - 参照 `GunProjectile`：`DataCache` / `StateCache`、`create(...)` 工厂、`defineSynchedData`、NBT 存取、`encodeInitialSyncData` / `decodeInitialSyncData`、`rebuildCache` / `constructInitData`、`tick` 委派 `processTick`
  - 数据/状态访问接口：`throwableLocation` / `throwableDisplayLocation` / `managerGroupTag`、生命周期、重力、反弹系数、是否反弹、落地破碎、撞击伤害、初速度等（按需含 extraData / extraState）
  - Forge 兼容：参照 `ForgeGunProjectile` + `ForgeModEntities` 工厂映射 + `GunProjectileMixin`（`IEntityAdditionalSpawnData`，mixin 到核心实体类而不是依赖注册子类），绕过初速度 ±3.9 clamp 并同步初态
- 管理器 `ThrowableProjectileManager`（与 `ProjectileManager` 同构）：
  - 主管理器 + `ThrowableProjectileEffectManager` / `ThrowableProjectileImpactManager` / `ThrowableProjectilePhysicsManager` / `ThrowableProjectileProcessManager` 及 `ThrowableProjectileManagerGroup`、`IThrowableProjectileRuntime`
  - `ThrowableProjectileProcessRuntime.TickContext`（`group` / `logicalSide` / `startPos` / `deltaMovement` / `endPos` / `blockHitResult` / `entityHitResults` 等）
  - `ThrowableProjectileProcessManager.processTick` 顺序：`preImpactTick` → `physicTick` → `impactTick` → `physicMove` → 生命周期扣减 / discard
  - `ThrowableProjectilePhysicsManager`：方块/实体射线检测（复用 `RayTraceUtils`，对齐 CGC `ProjectilePhysicsManager`）、多段弹跳、落地破碎、重力/阻力、入水、朝向更新；初速度使用 `initial_speed` + 蹲下系数 `SyncConfig.CROUCHING_INIT_SPEED_PERCENT`
  - `ThrowableProjectileImpactManager`：碰撞处理（弹跳音效、撞击伤害）、生命周期结束触发具体效果；物品侧 `throwItem` 保留冷却/扣减并在此生成实体（`ThrowableProjectile.create` → 设置速度、温雷扣减 `life_time` → `addFreshEntity`）
  - `ThrowableProjectileEffectManager`：`moveEffect`（客户端尾迹/烟雾粒子）与 `impactEffect`（撞击粒子/音效）；`S2CMessageResourceSound`、`S2CMessageSplashParticle` 已有
  - 行为映射（由 `manager_group` 选中的子管理器实现，而不是实体子类）：
    - `explode` → `CustomExplosion`（伤害衰减/遮挡、`GrenadeConfig.GRENADE_EXPLOSION_BLOCK_DAMAGE`、`destroy_multiplier`、`trigger_on_explode`、爆炸粒子、屏幕晃动消息）
    - `cloud` → 区域云 `SpEffectCloudEntity` 或一次性喷溅（`area_cloud`、`ignite`、`extinguish_by_smoke`、`effects`）
    - `stun` → 致盲/失聪计算与视线遮挡（`BLIND` / `DEAFENED` 效果；视线遮挡用 CGC `RayTraceUtils` 替代 `SightTraceUtil`）
    - 无上述数据 → 烟雾行为（tick 40 释放粒子与音效）
    - **不做 `StickyGrenadeEntity`**（仅 C4 使用）与 `remote_detonation` / `DetonatorItem`
- 注册：
  - 实体类型（`ModEntities`，使用 `createEntityTypes`；只注册 `ThrowableProjectile` 与区域云效果实体 `SpEffectCloudEntity`，不注册各投掷物子类；`CgcTacticalForge` 补注册）
  - 客户端实体渲染器注册（参照 CGC `ClientEntityRendererRegistry`）
  - `BLIND` / `DEAFENED` 状态效果（对应 LRTactical `HarmfulEffect`；`IRegistrarFactory` 目前无 `createMobEffects`，需通用注册或补 compat）
  - 固定音效（`ModSounds`：`grenade_bounce`、`player_ring`；只使用 CGC CC-BY-SA 占位空音效，不拷贝 LRTactical 原 OGG，真实音效由资源包提供）
- 数据补充：
  - `_EntityData.tailParticlesLocation` / `_CloudData.particlesLocation` 解析为 `ParticleOptions`
  - `_CloudData.effects` 的 `effectLocation` 解析为 `MobEffect`（走 CGC `IMcRegistry`，不要直接 `ForgeRegistries`）
- 客户端实体渲染：
  - `ThrowableEntityRenderer`（参照 LRTactical 投掷物渲染与 CGC `GunProjectileRenderer` 的注册/渲染方式；不携带 LRTactical 原模型/贴图，缺省使用 CGC 占位材质）
  - 补 `ThrowableDisplay.entity_transform`（当前被注释为 TODO；CGC `readItemTransforms` 仍是 stub 时先回退 LRTactical 默认变换）
  - 接线 `TacticalModelObject.setEntityRendering`（当前全仓无调用，`entity_hide` 节点空转；26.2+ 需在 submit 阶段设好且不能随即还原）

### 2. `Throwable-client-impl` — 投掷物客户端反馈（屏幕晃动 / 白屏 / 失聪）

- 屏幕晃动：
  - 补全 `S2CMessageNearbyExplosion` 字段（`time` / `radius` / `amplitude` / `position`）与 `_S2CMessageNearbyExplosion.handle`
  - 注册 `COMPUTE_CAMERA_ANGLES_EVENT`，按 LRTactical 公式随距离/时间衰减，乘 `RenderConfig.EXPLODE_SCREEN_SHAKE_MULTIPLIER`；处理旁观者与载具衰减
- 白屏（`BLIND` 效果）：
  - **不使用 `GameRendererMixin` 全屏 fill**；复用 CGC 归零圈的纯色渲染：`RENDER_TRANSLUCENT_EVENT` + `ClientRenderRegistry.CustomRenderType.SolidTranslucentColor` / `SolidOpaqueColor`（26.2+ 走 `SUBMIT_CUSTOM_GEOMETRY_EVENT`）
  - 摄像机实体为当前玩家时，在摄像机周围画一个白正方体
  - alpha 随 `BLIND` 剩余时间衰减（>100 tick 不透明，之后线性淡出），`RenderConfig.BLACK_FLASH` 决定白色或黑色
- 失聪（`DEAFENED` 效果）：
  - 客户端 `SoundHandler`（降低已有声音，放过耳鸣/爆炸等例外）与 `StunRingingSound` 循环耳鸣
- 依赖第 1 项的 `BLIND` / `DEAFENED` 效果与 `S2CMessageNearbyExplosion` 发送

### 3. `Tactical-pose-impl` — 物品第三人称姿势（替代 playerAnimator）

- 现状：
  - LRTactical 投掷物使用 `UseAnim.BOW`（addon `ThrowableItem` 已有）；消耗品使用 `UseAnim.DRINK`（第 5 项补）；近战无 use 动画
  - 1.20.1 `PlayerRenderer#getArmPose`：使用物品时先按 `UseAnim` 匹配，`BOW` → `BOW_AND_ARROW`，**早于** Forge `IClientItemExtensions#getArmPose`；`DRINK` / `EAT` 不在该分支（只用于第一人称 `ItemInHandRenderer` 等），会落到 Forge `getArmPose`
- 冲突处理：
  - `ThrowableItem`：使用中 `UseAnim.BOW` 会覆盖固定 pose，固定 pose 只会在非使用态生效；不要为固定 pose 改掉 `UseAnim.BOW`
  - `ConsumableItem`：使用中 `UseAnim.DRINK` 会被无条件固定 pose 盖掉；`getArmPose` 必须在使用中（`isUsingItem && getUsedItemHand() == hand && getUseItemRemainingTicks() > 0`）返回 `null`/默认，只在使用外返回固定 pose
  - 近战无 use 动画，可稳定使用固定 pose
- EMF / Fresh Animations 兼容与复用：
  - FA Player v1.1 从原版手臂旋转读取姿态（`var.rarm_rx/ry/rz`），结合 EMF 的 `is_using_item` / `is_holding_item_*` 识别 `rbow_and_arrow`、`rcrossbow_hold`、`lcrossbow_hold` 等，通过 `Raction` / `Laction` 保留原版手臂角度并抑制 idle/walk 摆臂
  - **直接复用 FA**：保持原版 `UseAnim` / `ArmPose`（`BOW_AND_ARROW`、`CROSSBOW_HOLD` 等）即可让 FA 自动识别，不需要额外资源包或动画层
  - 注意 `rcrossbow_hold` 不要求 `is_using_item`：固定 `CROSSBOW_HOLD` 会让 FA 持续进入弓弩持握动作；若某些物品/使用中不应触发（尤其消耗品），需按物品类型和状态返回不同 pose 或 `null`/`ITEM`
  - EMF `is_holding_item_*` 只看 `getItemInHand` 非空：若副手战术物品像 CGC 枪械一样被隐藏/收挂（第一人称 CGC `FirstPersonRender` 已取消主手动画物品时的副手渲染；第三人称需核对），沿用 CGC `EMFMathMixin`（`@Pseudo`、无编译期依赖）在 addon 客户端 mixin 中处理
  - 第一人称手臂的 EMF 动画暂停复用 CGC 现有 `EntityModelFeaturesCompat`，不要重复实现
  - 需用 EMF + FA Player v1.1 实测：三类物品的 idle / 使用中、主副手、第一/第三人称
- 实现：
  - 提供 `getArmPose`（默认参照 CGC `GunItem.getArmPose`：主手 `CROSSBOW_HOLD`、副手 `EMPTY`），按上述规则排除使用中状态
  - 在 Forge `IClientItemExtensions#getArmPose` 中接入（参照 CGC `GunItemMixin` 及 `GunItemPoseCorrection`）
- 覆盖三类物品（含已完成近战）；`_AssetsDisplay.thirdPersonAnimation` 的 `Object` TODO 占位不再扩展
- 不包含 LRTactical `compat/player_animator`（`ThirdPersonAnimationConfig`、动画层、`IdleAnimationHandler`、`MeleeAnimationListener` 等）

### 4. `Consumable-skeleton` — 消耗品管理器框架

- 新增 `core/api/consumable` 管理器框架：与 Melee / Throwable 同构的主管理器、子管理器、ManagerGroup、Runtime 接口，并接入 `CgcTactical.getConsumableManager()`
- 子管理器职责划分在实现前确定（保持与现有两套框架风格一致）
- 文档：API 文档、架构文档、`Term Translation`、API 索引
- 数据补全：
  - `ConsumableData.use_mode`（`HOLD` / `TOGGLE`）
  - `ConsumableData.remove_effects` 与 `_RemoveEffectSelector`（`@beneficial` / `@harmful` / `@neutral` 分类选择器）
  - 同步更新 wiki 的数据字段说明
- `ConsumableUseEvent` 事件 API（LRTactical 扩展点；如保留则以 CGC 事件体系注册）
- 本 PR 不改 `ConsumableItem` 的现有行为

### 5. `Consumable-runtime-impl` — 消耗品功能

- 补全 `ConsumableItem`：
  - `use`：副手失败、绘制中/冷却检查、`startUsingItem`
  - `getUseDuration`（toggle 模式 72000）、`getUseAnimation`（`DRINK`，与固定 pose 的交互见 `Tactical-pose-impl`）、空饮用音效
  - `getMaxStackSize`、`getMaxDamage`、`isDamageable`、`getFoodProperties`、`getDrawTime`、`getPutAwayTime`（名称解析沿用现有 `getName` 方案）
  - `finishUsingItem` / `onUseTick`：toggle 模式读条完成后在服务端结算并 `stopUsingItem`
  - 使用效果：`heal`、`remove_effects`（按分类/指定效果）、`effects`（chance/ambient/visible/showIcon）、`food`/`saturation`、冷却、耐久 `hurtAndBreak` 或 `shrink`、玩家统计与创造模式不消耗、触发 `ConsumableUseEvent`
  - 静默破坏：核对 `IConsumable.silentBreak` 与 LRTactical `spawnParticleOnBreak` 的语义，补 `LivingEntityMixin.breakItem` 等价处理
- 服务端处理 `C2SMessageCombatantConsumable_cancel`：toggle 模式下停止使用，不触发完成效果

### 6. `Consumable-input-impl` — 消耗品按键

- 客户端 `ConsumableInputHandler`：监听原版使用键（键盘 + 鼠标，按 CGC input/事件体系实现）按下时，若主手正在使用 toggle 模式消耗品，则停止使用、发送 `C2SMessageCombatantConsumable_cancel` 并吞掉该次点击
- 阻止 toggle 模式在松开使用键时被原版 `releaseUsingItem` 取消（对应 LRTactical `MinecraftMixin`，按跨版本 mixin/compat 规范实现）
- 依赖第 5 项的 toggle 模式数据与行为，因此排在其后

## 明确不做

- C4（含 `DetonatorItem`、`StickyGrenadeEntity`、`remote_detonation`）与闪光盾（`FlashShieldItem` 及相关逻辑）
- 三个已注册 Item 以外的物品
- 背刺（`BackstabEnchantment` / `CriticalHitEventHandler` 及相关逻辑）
- 火焰易伤（`EntityHurtEventHandler` / `BurnedEffect` / `flammable` 效果）
- 屏幕 HUD（`UsingProgressOverlay`、`CoolDownDecorations`、`InteractKeyTextOverlay`）
- Migration Mapping 中其余标为 `_Deprecated_` 的项均按不做或已移到别处处理，不单列

## 对照发现，待确认（未列入上述 PR）

- **`ModCustomTypes` / `ModRegistries` 不需要移植**：addon 已将投掷物数据合并为单一 `ThrowableData`（按非空 `explode` / `cloud` / `stun` 分流，缺省为烟雾），不再需要 LRTactical 的 `throwable_type` / `melee_type` 自定义注册表
- **`AnvilMenuMixin`**：Migration Mapping 目标为空（尚未移植），用于阻止不同自定义物品在铁砧合并，依赖 `isSame`；影响三类物品（含已完成近战），是否单开 PR 待确认
- **已过时的 TODO 注释**：`ThrowableData.cooldownCategoryLocation`、`ThrowableIndex.throwableCategoryLocation` 等注释与当前实现不符或按新数据模型不需要，不单列
