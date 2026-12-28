# 功能 TODO

> 对照 LesRaisins Tactical Equipements 0.4.3 与 [`docs-lrtactical/Migration Mapping.md`](./docs-lrtactical/Migration%20Mapping.md) 核对。
> PR 命名与顺序参照 CGC 前 50 个 PR（如 `Projectile-skeleton` → `Projectile-runtime-impl`、`Gun-runtime-impl`、`Input-skeleton`、`*-compat`）：先骨架/API，再实现，最后修正与兼容。
> **本 TODO 仅作后续规划参考，不代表固定 PR 划分。** 开始任何一项前，需与维护者重新对齐本次 PR 范围，并对照 LRTactical 确认功能与行为后再动手；必要时可调整拆分与顺序。
> 按长任务开发规范拆分 PR：一个 PR 可包含多个 commit，但避免单个 PR 混入多个功能域，或把框架与实现混做；每个 PR 需阶段性测试并补齐对应文档。
> 实现中发现需要与 CGC 本体对齐但 CGC 尚无的能力时，暂停该部分并统一询问维护者意见，不要自行用临时方案收尾。

## 资产约束

- LRTactical 原资产为 **All Rights Reserved**，禁止拷贝或改写其任何资源文件（`models` / `textures` / `sounds` / `animations` / `scripts` / `display` / `geo_models` / `lang` 等）
- 本模组自带资产只能使用 CGC 的 **CC-BY-SA-4.0** 占位空文件（如 `customgun:textures/blank_128x128.png`、`white_*.png`、`sounds/sound/0.001.ogg` 及 `sounds.json` 占位事件），或自建等效的 CC-BY-SA 空占位文件
- 真实模型/贴图/音效由外部资源包按 `cgc_display` 与数据包提供；缺少资源时沿用现有渲染器的缺失材质回退

## 已完成（不再单列 PR）

- 资源读取：Melee / Throwable / Consumable 的 index、data、display 读取、网络同步与客户端缓存
- 近战物品与逻辑：`MeleeItem`、管理器框架、攻击/物理、输入、渲染、Tooltip
- 投掷物物品与逻辑：`ThrowableItem` 的 `use` / `onUseTick` / `releaseUsing`、冷却与堆叠、投掷物管理器框架，以及运行时的准备时间、温雷超时、冷却、扣减与实体生成
- 客户端物品渲染、Tooltip、配置项与网络骨架（`S2CMessageResourceSound`、`S2CMessageSplashParticle` 已实现）
- 投掷物实体骨架（#16 `Throwable-entity-skeleton`）：
  - `ThrowableProjectile` / `EffectCloudEntity` 实体，`ThrowableProjectileProperty` 与 accessor / 初始同步 / Forge spawn-data mixin
  - `ThrowableProjectileManager` 及 effect / impact / physics / process 子管理器框架；`CommonSetup` 注册 `explode` / `cloud` / `stun` 三个内置管理器组，各效果由 `ExplodeImpactManager` / `CloudImpactManager` / `StunImpactManager` 实现（`explode` 走 `CustomExplosion`）
  - 注册 `ModEntities` / `ModEffects` / `ModSounds`、客户端基础渲染器 `ThrowableEntityRenderer`
  - 物品侧 `ThrowableImpactManager.throwItem` 已生成实体；`S2CMessageNearbyExplosion` 字段与发送（`CustomExplosion`）已实现
  - 未完成项移至下方待完成列表
- 投掷物粒子与音效层（#17 `Throwable-effect-impl`）：
  - `ThrowableProjectileEffectManager` 实现 `moveEffect` 客户端尾迹粒子与烟雾粒子（无 `explode` / `cloud` / `stun` 数据时自 tick 40 释放粒子与服务端 `release` 音效）
  - 尾迹/云粒子统一经 `ParticleUtils.parseParticle` 解析（涵盖非 `SimpleParticleType`），尾迹解析失败回退 `ParticleTypes.SMOKE`、云粒子解析失败记录 debug 日志
  - `impactEffect` 接入引信到期与落地流程，服务端播放 display `death` 音效
  - 补齐 `assets/cgctactical/sounds.json`（`grenade_bounce`、`player.ring`）与 CC-BY-SA 占位 ogg，语言文件补 `BLIND` / `DEAFENED` 效果名与音效字幕
  - 遗留：`ThrowableProjectileEffectManager` 的音效 key / 音量 / 烟雾常量仍硬编码，标注待迁入 POJO（`@PureAiGenerated`）
- 投掷物实体渲染显示补全（#18 `Throwable-entity-render-impl`）：
  - `ThrowableEntityRenderer` 应用 `ThrowableDisplay.entity_transform`，未配置时回退 LRTactical 默认变换（绕 Z 轴 90°，平移 `(-0.3, 0.15, 0)`）
  - 接线 `TacticalModelObject.setEntityRendering`：实体渲染置 `true`（`entity_hide` 节点隐藏），物品第一人称 / `renderByItem` 置 `false`；与 `MeleeItemRenderer` 的 `effectVisible` 写法一致，26.2 延迟渲染下 submit 后不还原
  - 依赖 CGC `ClientRenderUtils.applyItemTransform` 跨版本统一（含 `applyItemTransform_1_21_6`，1.20.1 与 26.2 已同步）

## 等待 CGC 前置（未列入当前 PR 顺序）

- **`manager_group` 赋值与统一分派**：CGC 本体尚未提供物品 manager group tag 的 POJO 字段与统一的 manager_group 赋值/分派机制；当前 addon 仅在 `CommonSetup` 注册 `explode` / `cloud` / `stun` 组，`ThrowableProjectile` / `throwItem` 未设置 `managerGroupTag`，运行时回落 `default` 组，由基类 `releaseImpact` 临时按数据类型分派，group tag 也暂不带 modid 前缀。开始这部分前需先与维护者确认 CGC 侧需求与排期；CGC 未提供前不继续，也不保留临时分派作为最终设计
- **公共爆炸类**：`CustomExplosion` 与 CGC `_TempExplode` 同类，标注 `@PureAiGenerated(comments = "待CGC提一个公共爆炸类实现")`；待 CGC 提供公共爆炸类后替换

## 待完成（按预计 PR 顺序，开始前需重新对齐）

### 投掷物

#### 1. `Throwable-physics-impl` — 投掷物物理与行为补全

- `ThrowableProjectilePhysicsManager` 对照 LRTactical 核对并补齐阻力、入水等（当前只有重力、方块/实体射线、多段弹跳、落地破碎、朝向更新）
- 核对并实现 `_ExplodeData.trigger_on_explode`（当前只解析未使用）
- 确认 `bounce` 是否提取到 runtime API（当前为 protected 方法并标注待定）
- 清理未接线的 `ForgeThrowableProjectile` / `ForgeModEntities`（当前注册走 `register(supplier)`，未使用 `IRegistrar.registerEntity` 的工厂映射）：删除或按 CGC 方式接线
- `manager_group` 赋值与分派等待 CGC 前置（见上）

#### 2. `Throwable-entity-docs` — 投掷物实体文档补全

- #16 未改任何文档；补 `docs/api/core/throwable/projectile/**`、`docs/api/core/entity/**` 相关 API 文档
- 更新 `docs/architecture/core/Home.md`、`docs/architecture/core/api/api-index.md` 与 throwable 框架/管理器文档
- 按 wiki-role 检查 wiki 数据字段与 `Term Translation` 是否需要更新
- 若文档已随前序 PR 逐步补齐，本项可取消

#### 3. `Throwable-screen-shake-impl` — 投掷物屏幕晃动

- 补 `_S2CMessageNearbyExplosion.handle`（字段与发送已在 #16 `CustomExplosion` 完成）
- 注册 `COMPUTE_CAMERA_ANGLES_EVENT`，按 LRTactical 公式随距离/时间衰减，乘 `RenderConfig.EXPLODE_SCREEN_SHAKE_MULTIPLIER`；处理旁观者与载具衰减

#### 4. `Throwable-blind-impl` — 致盲白屏

- 依赖 #16 已注册的 `BLIND` 效果
- **不使用 `GameRendererMixin` 全屏 fill**；复用 CGC 归零圈的纯色渲染：`RENDER_TRANSLUCENT_EVENT` + `ClientRenderRegistry.CustomRenderType.SolidTranslucentColor` / `SolidOpaqueColor`（26.2+ 走 `SUBMIT_CUSTOM_GEOMETRY_EVENT`）
- 摄像机实体为当前玩家时，在摄像机周围画一个白正方体
- alpha 随 `BLIND` 剩余时间衰减（>100 tick 不透明，之后线性淡出），`RenderConfig.BLACK_FLASH` 决定白色或黑色

#### 5. `Throwable-deafened-impl` — 致聋音效

- 依赖 #16 已注册的 `DEAFENED` 效果与已完成项 `Throwable-effect-impl` 的 `player_ring` 占位音效
- 客户端 `SoundHandler`（降低已有声音，放过耳鸣/爆炸等例外）与 `StunRingingSound` 循环耳鸣（复用 `ModSounds.DEAFENED_RING`）

#### 6. `Tactical-pose-skeleton` — 物品姿态接入骨架与 EMF/FA 兼容

- 接入 Forge `IClientItemExtensions#getArmPose`（参照 CGC `GunItemMixin` 及 `GunItemPoseCorrection`），提供默认 `getArmPose`（参照 CGC `GunItem.getArmPose`：主手 `CROSSBOW_HOLD`、副手 `EMPTY`）
- 1.20.1 `PlayerRenderer#getArmPose`：使用物品时先按 `UseAnim` 匹配，`BOW` → `BOW_AND_ARROW`，**早于** Forge `IClientItemExtensions#getArmPose`；`DRINK` / `EAT` 不在该分支（只用于第一人称 `ItemInHandRenderer` 等），会落到 Forge `getArmPose`
- EMF / FA 兼容基础：
  - EMF `is_holding_item_*` 只看 `getItemInHand` 非空：若副手战术物品像 CGC 枪械一样被隐藏/收挂（第一人称 CGC `FirstPersonRender` 已取消主手动画物品时的副手渲染；第三人称需核对），沿用 CGC `EMFMathMixin`（`@Pseudo`、无编译期依赖）在 addon 客户端 mixin 中处理
  - 第一人称手臂的 EMF 动画暂停复用 CGC 现有 `EntityModelFeaturesCompat`，不要重复实现
- 本 PR 不改三类物品的具体固定 pose 行为

#### 7. `Tactical-pose-impl` — 三类物品第三人称姿势（替代 playerAnimator）

- 现状：LRTactical 投掷物使用 `UseAnim.BOW`（addon `ThrowableItem` 已有）；消耗品使用 `UseAnim.DRINK`（`Consumable-runtime-impl` 补）；近战无 use 动画
- 冲突处理：
  - `ThrowableItem`：使用中 `UseAnim.BOW` 会覆盖固定 pose，固定 pose 只会在非使用态生效；不要为固定 pose 改掉 `UseAnim.BOW`
  - `ConsumableItem`：使用中 `UseAnim.DRINK` 会被无条件固定 pose 盖掉；`getArmPose` 必须在使用中（`isUsingItem && getUsedItemHand() == hand && getUseItemRemainingTicks() > 0`）返回 `null`/默认，只在使用外返回固定 pose
  - 近战无 use 动画，可稳定使用固定 pose
- EMF / Fresh Animations 复用：
  - FA Player v1.1 从原版手臂旋转读取姿态（`var.rarm_rx/ry/rz`），结合 EMF 的 `is_using_item` / `is_holding_item_*` 识别 `rbow_and_arrow`、`rcrossbow_hold`、`lcrossbow_hold` 等，通过 `Raction` / `Laction` 保留原版手臂角度并抑制 idle/walk 摆臂
  - **直接复用 FA**：保持原版 `UseAnim` / `ArmPose`（`BOW_AND_ARROW`、`CROSSBOW_HOLD` 等）即可让 FA 自动识别，不需要额外资源包或动画层
  - 注意 `rcrossbow_hold` 不要求 `is_using_item`：固定 `CROSSBOW_HOLD` 会让 FA 持续进入弓弩持握动作；若某些物品/使用中不应触发（尤其消耗品），需按物品类型和状态返回不同 pose 或 `null`/`ITEM`
  - 需用 EMF + FA Player v1.1 实测：三类物品的 idle / 使用中、主副手、第一/第三人称
- 覆盖三类物品（含已完成近战）；`_AssetsDisplay.thirdPersonAnimation` 的 `Object` TODO 占位不再扩展
- 不包含 LRTactical `compat/player_animator`（`ThirdPersonAnimationConfig`、动画层、`IdleAnimationHandler`、`MeleeAnimationListener` 等）

### 消耗品

#### 1. `Consumable-skeleton` — 消耗品管理器框架

- 新增 `core/api/consumable` 管理器框架：与 Melee / Throwable 同构的主管理器、子管理器、ManagerGroup、Runtime 接口，并接入 `CgcTactical.getConsumableManager()`
- 子管理器职责划分在实现前确定（保持与现有两套框架风格一致）
- 文档：API 文档、架构文档、`Term Translation`、API 索引
- `ConsumableUseEvent` 事件 API（LRTactical 扩展点；如保留则以 CGC 事件体系注册）
- 本 PR 不改 `ConsumableItem` 的现有行为

#### 2. `Consumable-data` — 消耗品数据补全

- `ConsumableData.use_mode`（`HOLD` / `TOGGLE`）
- `ConsumableData.remove_effects` 与 `_RemoveEffectSelector`（`@beneficial` / `@harmful` / `@neutral` 分类选择器）
- 同步更新现有资源读取/网络同步/客户端缓存的对应字段
- 同步更新 wiki 的数据字段说明

#### 3. `Consumable-runtime-impl` — 消耗品基础使用流程

- 补全 `ConsumableItem` 的使用生命周期：
  - `use`：副手失败、绘制中/冷却检查、`startUsingItem`
  - `getUseDuration`（toggle 模式 72000）、`getUseAnimation`（`DRINK`，与固定 pose 的交互见 `Tactical-pose-impl`）、空饮用音效
  - `getMaxStackSize`、`getMaxDamage`、`isDamageable`、`getFoodProperties`、`getDrawTime`、`getPutAwayTime`（名称解析沿用现有 `getName` 方案）
  - `finishUsingItem` / `onUseTick`：toggle 模式读条完成后在服务端结算并 `stopUsingItem`
- 服务端处理 `C2SMessageCombatantConsumable_cancel`：toggle 模式下停止使用，不触发完成效果

#### 4. `Consumable-effect-impl` — 消耗品使用效果与消耗

- 使用效果：`heal`、`remove_effects`（按分类/指定效果）、`effects`（chance/ambient/visible/showIcon）、`food`/`saturation`
- 冷却、耐久 `hurtAndBreak` 或 `shrink`、玩家统计与创造模式不消耗、触发 `ConsumableUseEvent`
- 静默破坏：核对 `IConsumable.silentBreak` 与 LRTactical `spawnParticleOnBreak` 的语义，补 `LivingEntityMixin.breakItem` 等价处理

#### 5. `Consumable-input-impl` — 消耗品按键

- 客户端 `ConsumableInputHandler`：监听原版使用键（键盘 + 鼠标，按 CGC input/事件体系实现）按下时，若主手正在使用 toggle 模式消耗品，则停止使用、发送 `C2SMessageCombatantConsumable_cancel` 并吞掉该次点击
- 依赖第 2 项数据与第 3 项 toggle 模式行为，因此排在其后

#### 6. `Consumable-input-compat` — 松开使用键兼容

- 阻止 toggle 模式在松开使用键时被原版 `releaseUsingItem` 取消（对应 LRTactical `MinecraftMixin`，按跨版本 mixin/compat 规范实现）
- 依赖第 5 项，单独验证松开使用键路径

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
