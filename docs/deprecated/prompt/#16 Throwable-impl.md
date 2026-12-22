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
