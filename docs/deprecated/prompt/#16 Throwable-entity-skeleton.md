> #16 提示词

# 

```
开始CGC Tactical Addon TODO.md core1.20.1新建分支开始推进，可多个commit，一个PR完成后通知我检查测试
目前IDEA打开了CGC1.20.1，26.4
CGC Tactical Addon 1.20.1，1.21.1，26.2供查阅关键API节点
```

# 

I'll start by understanding the CGC Tactical Addon project structure, the TODO.md, and the current branch state.

This is a large, foundational task. Let me set up a plan and begin by understanding the architecture, conventions, and the LRTactical migration mapping.

Let me load the migration skill and explore the actual source layout.

Now let me locate the CGC analog classes and read the existing throwable framework in parallel.

This is a substantial framework to mirror. Let me read the core CGC analog files — the entity and manager interfaces — to understand the exact structure.

The entity pattern is clear. Now let me read the CGC manager framework and the existing addon throwable framework in parallel.

Now the API contracts. Let me read the CGC projectile API interfaces that define the framework.

I have the CGC framework mapped. Now let me read the existing addon throwable data model and item/manager, which the entity will build on.

Let me read the CGC accessor pattern, constructor/sync, and the addon's registration infrastructure in parallel.

Let me read the remaining CGC infra — constructor/sync, registration, compat, and renderer — in one batch.

Let me map the addon's own infrastructure — main class, registration, compat registry abstraction, and existing impact manager.

The addon builds directly on CGC's core API. Let me read the addon's registration pattern and the CGC compat abstractions it reuses.

Let me read the addon's accessor convention, config, messages, and remaining throwable data classes in one batch.

I have the architecture mapped. Let me read the remaining CGC utilities and addon messages/instances I'll need, then start implementing.

Let me read the final CGC utility signatures I need for correct compilation.

I have enough understanding to start. Let me create the feature branch and read the last two utility signatures I need (RayTraceUtils/EntityUtils/NetworkUtils).

I have everything I need. Now I'll implement the framework. Starting with the manager API interfaces.

Let me check NetworkUtils signatures before writing the entity sync.

Now the entity, constructor, and sync.

Fixing the sync import, then writing the five manager implementations.

Now let me wire the new manager into the main class.

The core framework is in place. Let me check the build setup and kick off a compile to catch errors early.

JDK 17 found. Let me start a background compile while I continue writing registration and compat code.

Compile running. Let me read the registration-location enum patterns to mirror them correctly.

Let me check the LRTactical reference for the effect classes, grenade entity, and explosion I need to port.

The core framework compiled. Let me verify the output shows success.

Compile surfaced errors — a wrong import in my entity plus a file-encoding issue with the command-line gradle. Let me see all errors.

Let me look at the exact error lines in my impact manager and entity.

Two clear bugs. Let me fix the import path and the `getOwner()` cast.

Now recompile with UTF-8 encoding to catch the remaining issues.

Core framework compiles. Now let me read the sound/effect registration patterns and LRTactical effect classes.

Now I'll write the core registration — entity/effect/sound types and the cloud entity.

Let me check how the CGC forge-compat wires the entity factory, and read the addon's forge-client setup and mixin config.

Now the forge-compat files and wiring.

Let me read the item renderer and model object to understand the throwable rendering approach.

Now the client renderer and registration.

Let me read the LRTactical grenade entity to understand throw velocity, cook, and explode mechanics.

Let me find where LRTactical spawns the throwable with velocity and crouch coefficient.

Let me read the remaining LRTactical grenade entities for the cloud/stun/smoke behavior.

Now I'll wire the entity creation into the item-side throw, and implement the full behavior. First the throw wiring.

Let me check the network handler's send capabilities before porting CustomExplosion.

Let me read the LRTactical stun data for the duration formulas.

Now I'll implement the full behavior. First the screen-shake message fields and the CustomExplosion port.

Now the full behavior in the impact manager and effect manager.

# 

```
先完成框架，manager等等
```

# 

Understood — I'll prioritize getting the framework (entity + managers + registration + compat) solid and compiling first, then commit it before the behavior layer. Let me fix the impact manager's compile errors (the effect conversion helpers it references) and write the effect manager.

# 

```
直到完成框架为止，分步骤commit
```

# 

Understood — I'll complete and compile the framework, then commit it in logical steps. Let me compile the full core module now.

Core compiles clean. Now compiling forge-compat.

Both modules compile. Now reviewing the diff before committing step-by-step.

All modules compile. Now committing the framework incrementally. Starting with the API layer.

Framework commits complete and tree is clean. Running a final full build (excluding tests) to confirm the whole module set assembles.

框架已完成并全部编译通过，分 6 个 commit 落在 `Throwable-entity-impl` 分支：

1. 投掷物实体 API 接口 + 数据模型（`core/api/entity/throwable`、`core/api/throwable/projectile`、`CustomEntityType`）
2. 实体实现（`ThrowableProjectile`、`SpEffectCloudEntity`、`HarmfulEffect`）
3. manager 框架 + 爆炸工具（process/physics/impact/effect 四子管理器 + `CustomExplosion` + 近距爆炸网络包 + `CgcTactical` 挂载）
4. 注册 + 物品投掷接线（`ModEntities`/`ModEffects`/`ModSounds`、`ThrowableImpactManager.throwItem`）
5. 客户端渲染器（`ThrowableEntityRenderer` + `ClientEntityRendererRegistry`）
6. forge-compat（`ForgeThrowableProjectile`、`ForgeModEntities`、`ThrowableProjectileMixin` 绕过 ±3.9 初速钳制、client 渲染注册）

`:core:compileJava`、`:forge-compat:compileJava`、`build -x test` 均 **BUILD SUCCESSFUL**，工作树干净。

两点说明：
- 行为层（explode/cloud/stun/smoke）已完整写入 `ThrowableProjectileImpactManager`，但 `ThrowableProjectileEffectManager` 仍是骨架（`impactEffect`/`moveEffect` 为 TODO），这部分属于低优先级，未做运行时验证。
- 尚未推送、未建 PR，等你确认后我再推送并开 PR。

# 

```
提交作者用Claude Code，不要用模型名，重新提交一下
```

# 

重新改写这 6 个 commit 的 Co-Authored-By 为 Claude Code（git 作者身份仍保持你的本地身份）。

已重写完成。6 个 commit 的 git 作者仍是你的本地身份 `XiaoColorful <XColor_ful@outlook.com>`，仅 Co-Authored-By 改为 `Claude Code <noreply@anthropic.com>`，工作树保持不变且干净。

新 commit 序列（`Throwable-entity-impl`）：
- `8a4660a` Add throwable projectile API interfaces and data model
- `ff2d3a4` Add throwable projectile entity and effect cloud
- `2af1a60` Add throwable projectile manager framework and explosion utility
- `c9b1403` Register throwable entities, effects and sounds; wire item throw path
- `a2acb8f` Add throwable entity client renderer
- `9db1ca6` Add forge-compat throwable entity registration and spawn-data mixin

尚未推送、未建 PR。

# 
---

```
完成CGC Tactical Addon NeedHumanReview修改
```

# 

I'll check the CGC Tactical Addon projects for `NeedHumanReview` markers and load the relevant project conventions first.

Markers are only in `D:\Github\CGC-Tactical-Addon`. Let me read the annotation rules, the flagged files, and existing failure notes.

Now let me read the failure notes, the Throwable design doc, and the review commits for context.

Let me inspect the throwable API/manager interfaces, melee counterparts (for sub-manager patterns), and the effect cloud rename history.

# 

```
子管理器组合在Modinit的时候挂上注册
```

# 

User clarification noted: the sub-manager groups get registered during mod init. Let me check how `manager_group` is currently assigned at throw time.

Let me check how CGC itself registers manager groups and propagates `manager_group` tags, to mirror the pattern.

# 

```
CGC本体还没做这个
```

```
先把其他修改做了
```

# 

I have enough context. I'll implement all review items except the WorldUtils one (blocked on CGC core), per your instruction, then verify compilation.

Core edits are in. Let me check for leftover references and compile the project.

Compilation passes. Now let me record the genuine agent failures from this review round per the AI-generation convention.

All review items except the deferred WorldUtils lookup are addressed. Running the full build check now.

已完成除 `WorldUtils` 外的全部 NeedHumanReview 修改，编译通过，未提交。

修改内容：

- **EffectCloudEntity**（原 `SpEffectCloudEntity`）：去掉 `sp` 前缀并同步 `ModEntities` 等所有引用；`tick` 改为先存 `Level level`，`isClientSide` 与 `tickCount` 分别用卫语句提前返回。
- **_ThrowableProjectileSync**：`Vec3` 改用显式类型而非 `var`；`用WorldUtils拿entity` 一项因 CGC 本体尚未实现而保留未动。
- **S2CMessageNearbyExplosion**：`position` 调整为第一个参数，其余三个参数放在第二行，并同步 encode/decode 与调用点。
- **ThrowableProjectileImpactManager**：
    - `Entity#hurt` 改用 `EntityUtils.hurt`。
    - `triggerEffect` 提到 `IThrowableProjectileImpactRuntime` API，`ThrowableProjectile` 增加对应委派。
    - 效果拆分为 `impact/explode/ExplodeImpactManager`、`impact/cloud/CloudImpactManager`、`impact/stun/StunImpactManager`，均继承 `ThrowableProjectileImpactManager` 且只重载 `triggerEffect`。
    - `_getOwner` 改为 `private static` + 下划线并放在类最下面。
- **CustomExplosion**：移动到 `core/throwable/projectile/impact/explode`。
- **CgcTactical.init**：在 mod init 注册 `explode` / `cloud` / `stun` 三组子管理器组合。
- **failure 记录**：在 [docs/agent/failure](../CGC-Tactical-Addon/docs/agent/failure) 新增 6 条本次审查对应的 Agent 失误记录（Entity#hurt 绕过兼容封装、Sp 命名遗留、固定类型用 var、效果未拆分、语法提取可见性、消息参数顺序）；`if-nesting` 已有记录故未重复。

验证：使用 JDK 21 执行 `./gradlew --offline build -x test`，结果为 `BUILD SUCCESSFUL`；项目无测试源文件。所有 `NeedHumanReview` 标注均保留，等待你审查后移除。

# 

```
注册从模组主类移到CommonSetup
SpEffectCloudEntity failure文件名要表述“没按已有命名”的问题，文件内描述再写成具体场景
manager没拆分是没按照当时TODO里描述的要按manager_group拆，failure在直接写在同一个类，导致manager_group没用到
S2CMessageNearbyExplosion不算failure，只是风格问题，删掉
ThrowableProjectileImpactManager getOwner符合复用规则，但要强调是纯语法封装的写法问题，仅对语法进行封装则用这个规则
```

# 

我先查看项目里 CommonSetup 的现有挂载方式，再按你的意见调整注册位置和 failure 记录。

已按意见调整完成，编译通过，未提交。

- **注册位置**：`explode` / `cloud` / `stun` 三组 `ThrowableProjectileManagerGroup` 已从 `CgcTactical.init` 移入 [CommonSetup.java](../CGC-Tactical-Addon/core/src/main/java/dev/xcolorful/cgctactical/core/init/CommonSetup.java) 的 `onCommonSetup()` 内置分组块；`CgcTactical.java` 已恢复原样。
- **failure 记录**：
  - 命名问题改为 [not-follow-existing-naming-failure.md](../CGC-Tactical-Addon/docs/agent/failure/not-follow-existing-naming-failure.md)，文件内写明 `SpEffectCloudEntity` 未按 `effect_cloud` 命名、保留 `sp` 前缀的具体场景。
  - 拆分问题改为 [manager-group-todo-not-followed-failure.md](../CGC-Tactical-Addon/docs/agent/failure/manager-group-todo-not-followed-failure.md)，写明当时 TODO 要求按 `manager_group` 选子管理器，Agent 却直接写进同一个类导致 `manager_group` 未被使用。
  - 纯语法封装改为 [pure-syntax-wrapper-style-failure.md](../CGC-Tactical-Addon/docs/agent/failure/pure-syntax-wrapper-style-failure.md)，强调 `getOwner` 提取本身符合复用规则，问题是纯语法封装未按 `private` + 下划线置底的写法规则。
  - 已删除 `message-param-order-failure.md`。

另：`docs/deprecated/prompt/#16 Throwable-entity-skeleton.md` 出现了一段追加的对话记录，是外部自动化写入的，我没有改动它。

# 

```
继续完成修改项
```

# 

我先检查当前工作树和所有 `NeedHumanReview` 标注，确认这轮需要完成的修改项。

开始按三项标注修改：EffectCloudEntity 的 getter/setter 排版与命名、_ThrowableProjectileSync 通过 ClientWorldUtils 获取实体、CustomExplosion 的 hurt 改用 EntityUtils 封装。

本轮 3 项修改已完成，全量构建通过（`./gradlew --offline build -x test`），未提交：

- [EffectCloudEntity.java](../CGC-Tactical-Addon/core/src/main/java/dev/xcolorful/cgctactical/core/entity/throwable/EffectCloudEntity.java)：getter/setter 改为先全部 getter 再全部 setter（按字段声明顺序），`isIgnite` / `isExtinguishBySmoke` 改为 `getIgnite` / `getExtinguishBySmoke`，并更新类内调用。
- [_ThrowableProjectileSync.java](../CGC-Tactical-Addon/core/src/main/java/dev/xcolorful/cgctactical/core/entity/throwable/_ThrowableProjectileSync.java)：`decodeInitialSyncData` 获取 owner 改用 `ClientWorldUtils.getEntityById(...)`。说明：该方法仅在客户端 `readSpawnData` 时执行，而 CGC 本体 `WorldUtils.getEntityById` 目前只接受 `ServerLevel`，所以使用了对应的 `ClientWorldUtils`；如果你希望改成 `WorldUtils` 的通用 `Level` 重载，需要先在 CGC 本体补这个 API。
- [CustomExplosion.java](../CGC-Tactical-Addon/core/src/main/java/dev/xcolorful/cgctactical/core/throwable/projectile/impact/explode/CustomExplosion.java)：`monster.hurt` / `entity.hurt` 均改为 `EntityUtils.hurt`。已全仓搜索确认没有其他直接 `Entity#hurt` 调用。

failure 记录：更新了 [entity-hurt-platform-api-failure.md](../CGC-Tactical-Addon/docs/agent/failure/entity-hurt-platform-api-failure.md)（补充 `CustomExplosion`），并新增 [getter-setter-layout-failure.md](../CGC-Tactical-Addon/docs/agent/failure/getter-setter-layout-failure.md) 与 [world-utils-bypass-failure.md](../CGC-Tactical-Addon/docs/agent/failure/world-utils-bypass-failure.md)。
