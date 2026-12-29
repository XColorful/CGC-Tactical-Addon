---
name: project-conventions-and-wrappers
description: 编写代码时遵循项目兼容封装、命名、数据与代码风格规范时使用；避免绕过封装、自创风格或让架构边界只停留在类拆分
---

# 项目规范与兼容封装

## 项目版本
CGC Tactical Addon 0.0.36.2

## 适用时机
- 调用平台/Minecraft API、定义新类型/方法/注册名、编写资源或数据访问、渲染逻辑时

## 核心规则

1. **有项目封装或共享工具时必须使用**
   - 架构文档（`docs/architecture/core/Home.md` 等）声明：存在等价工具时不得直接调用平台或 Minecraft API
   - 按运行侧选择对应封装：
     - 客户端路径获取实体用 `ClientWorldUtils.getEntityById`（客户端 `ClientLevel`）
     - `WorldUtils` 等只支持 `ServerLevel` 的封装不要用于客户端/通用 `Level`
   - 实体伤害统一 `EntityUtils.hurt`，覆盖 `Entity` / `LivingEntity` / `Monster` 等所有重载；修改时全局搜索 `.hurt(` 与同类调用点，确保全部替换
   - 优先复用项目已有的 `SendUtils`、`RayTraceUtils`、`Mth`、`NetworkUtils`、`NBTUtils` 等工具
   - 找不到等价封装时：
     - 先确认已有封装的支持范围，不要绕过封装直接调用平台 API
     - 确需新增平台 API 时向维护者报告使用位置与原因，由维护者决定是否加兼容封装

2. **遵循既有代码风格与数据规范**
   - 若当前环境可加载 CGC 的 `code-style-convention`、`resource-location-usage-convention`、`nbt-usage-convention`、`version-range-comment-guide`、`cross-version-maintenance`，先按对应 skill 与文档执行；以下是高频自检点：
     - **流程与缩进**：不同流程/代码段空行分隔；多步取值、`push`/`pop`、需附加行为、跨版本区间用花括号缩进隔离
     - **if 可读性**：避免超过三层嵌套；前置条件用卫语句/提前返回；多枚举分支用 `switch`
     - **getter/setter**：数据类按字段声明顺序先集中列 getter 再集中列 setter，不成对混排；布尔数据字段 getter 用 `getXXX`，`hasXXX` 仅用于"是否拥有"语义或功能判断
     - **纯语法封装**：只包装表达式/调用、无业务语义且不作为扩展点的方法，用 `private`（需要时 `static`）+ 下划线前缀 `_xxx`，放在类最下面；有业务语义、复用或扩展用途的方法按正常命名与位置处理
     - **临时变量类型**：`ResourceLocation` / `Identifier` 等跨版本可能改名的返回类型用 `var` 承接（可 `@Nullable var`），变量名以 `location` 结尾，参数含 `ResourceLocation` 且非唯一参数时单独换行；`Vec3`、`CompoundTag` 等类型固定的变量显式声明，不滥用 `var`
     - **NBT**：经 `NBTUtils` 与专门的 `XxxTag` 类访问
     - **帧率无关**：逐帧衰减/插值不得把 `partialTick` 直接当 lerp 系数（等效按帧指数衰减，帧率越高衰减越快且不是线性）；按游戏时间（`Level#getGameTime()` + `partialTick`）或真实 delta 计算，注释描述要与实现一致
     - **版本差异**：按版本区间注释规范写，不随意扩大改动面

3. **先搜索既有实现再命名/新增**
   - 新增类名、方法名、注册名、资源 id 前搜索同类实现与文档，沿用已有命名与排版
   - 客户端效果类对齐 CGC 同类实现的包路径与命名（如受击镜头效果在 `client/renderer/victim/`）；字段不要沿用参考实现里语义不明的名字（`shakeType` → `shakeOffset`）
   - 不保留旧项目前缀；冲突时遵循较新/较常用的模式并说明冲突
   - 不做与任务无关的"顺手改进"（Rule 3）

4. **架构边界必须落实为运行机制**
   - TODO/设计里写明按某概念（如 `manager_group`）调度时，不能只拆出类而让该概念空转：
     - 需要写入并读取对应标识（如 `managerGroupTag`）
     - 需要按标识命中对应管理器组
     - 不允许存在绕过该机制的硬编码分派；若上游暂不支持，按 `task-alignment-and-planning` 暂停并询问维护者
   - 同理，接口/事件/注册完成后检查是否有实际调用点与接线

5. **同构模板严格遵守既有约束**
   - 复用同构设计时，严格保持参考实现的判空、调用顺序、扩展方式、排版与 nullability

## 来源案例（精简）
- `CustomExplosion` 与 `ThrowableProjectileImpactManager` 直接调用 `Entity#hurt` / `Monster#hurt`，未用 `EntityUtils.hurt`（`61e3d367` → `9b4a513`）
- `_ThrowableProjectileSync` 直接 `level().getEntity`，未走 `ClientWorldUtils`（`6d05fd6a` → `9b4a513`）
- `ThrowableEntityRenderer` 用显式 `@Nullable ResourceLocation` 临时变量；`_ThrowableProjectileSync` 对 `Vec3` 滥用 `var`（`3870ae63` / `6d05fd6a` → `5e8acf4` / `9b4a513`）
- `EffectCloudEntity` getter/setter 成对混排并用 `isXXX`；`tick` 深层 if 嵌套；`getOwner` 纯语法封装未按 `private` + `_` + 置底（`6d05fd6a` / `61e3d367` → `9b4a513` / `881ac4a`）
- 拆分 `manager_group` 子管理器后未写 `managerGroupTag`，运行时仍走基类临时分派（`61e3d367` / `881ac4a`）
- `ExplosionScreenShake` 初版包名/类名/字段未对齐 CGC 同类受击效果（`client/renderer/victim/GunHurtBobTweak`），被改为 `client/renderer/victim/ExplosionScreenShake` 与 `shakeOffset`；`Mth.lerp(0.05 * partialTick, shakeTime, 0)` 被误称“线性衰减”且随帧率变化，后改为按游戏时间线性衰减（`9bbd3f5` → `7539fa2`）
