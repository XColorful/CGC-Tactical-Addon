---
name: isomorphic-copy-protocol
description: 照搬或同构现有实现（如从 CGC GunProjectile 复制 ThrowableProjectile、移植类/管理器/accessor/注册/compat）时使用；确保完整复制结构、分层、包路径、命名与设计意图
---

# 同构复制与既有设计对齐

## 项目版本
CGC Tactical Addon 0.0.36.2

## 适用时机
- 新建与现有类同构的实体、管理器、accessor、物品、渲染器、注册或 compat/mixin 时
- 从 LRTactical 迁移类，或参照 CGC 某个实现新增同类能力时

## 核心规则

1. **先通读参考实现的完整链路，再动手**
   - 列出参考实现的：
     - 包路径、类/接口清单与继承关系
     - 各层默认实现与 accessor/工具设计
     - 实体/管理器中的调用点
     - 注册、网络同步、兼容层、渲染器、事件、资源的接线
   - 不要只复制实体类或最外层接口；不要跳过"暂时没用到"的同构层（除非确认不需要并说明理由）

2. **镜像包结构与接口分层**
   - 保持与参考实现相同的包层级与职责划分（例：`api/entity` 下放实体属性/接口，`api/entity/throwable` 对应 CGC 的 `api/entity/projectile` 放 Getter/ValueAccess/NBTAccess/DataAccess/Accessor）
   - 完整复制访问分层：
     - Getter / ValueAccess / ValueAccessor
     - NBTAccess / NBTAccessor
     - StateAccess / DataAccess / DataAccessor
   - 对齐：
     - 接口继承关系
     - 方法签名（含 nullable、重载、重写注解）
     - 默认实现与单例
     - 实体的实现方式与调用点

3. **理解设计意图，不把设计组件当普通工具**
   - 遇到带 `@ApiStatus.AvailableSince` 或版本差异的接口，先查阅其他版本分支，确认其职责与签名
   - 例：实体 NBT 存取在 1.21.6+ 使用 `ValueInput` / `ValueOutput`，`NBTAccess` 再提供 `CompoundTag` 重载；调用点写 `this.setX(compoundTag, this.getX(this))` / `this.setX(this, this.getX(compoundTag))`，由编译期按实参类型自动选择重载，保持跨版本零 diffs。不要在实体里直接堆 `NBTUtils` 和硬编码 tag 常量
   - 例：注册/工厂映射/compat 层必须接到实际调用路径；只建类不接入等于没做（检查引用）

4. **命名沿用项目统一名称**
   - 新建或迁移类前，搜索同类实现、注册 id、资源 id、枚举与文档，确认项目当前统一命名
   - 不保留旧项目前缀（例：统一 `effect_cloud`，不用 `SpEffectCloudEntity`）
   - 重命名后全局检查：类名、构造器、注册项、资源/网络 id、注释、所有引用

5. **实现后逐项对照**
   - 对照开工时列出的参考文件清单核对：包位置、继承、签名、默认实现、调用点、注册/渲染/同步接线、命名
   - 若参考实现有多个版本分支或 compat 实现，核对当前平台所需部分是否补齐

## 来源案例（精简）
- `ThrowableProjectile` 初次只复制实体与最外层接口，遗漏 Getter/ValueAccess/NBTAccess/NBTAccessor/DataAccessor 分层，且包目录与继承关系未对齐 `GunProjectile`（`6d05fd6a` → 后续 `71118ef` 修正）
- 实体 NBT 直接调用 `NBTUtils` 与硬编码 `ThrowableProjectilePropertyTag`，未复制 accessor 重载设计（`6d05fd6a`）
- `EffectCloudEntity` 保留 LRTactical 的 `Sp` 前缀，未沿用已统一的 `effect_cloud` 命名（`6d05fd6a` → `fa8c089`）
