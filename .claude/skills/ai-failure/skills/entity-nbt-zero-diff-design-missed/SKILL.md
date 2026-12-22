---
name: entity-nbt-zero-diff-design-missed
description: AI 失误自检：实体 NBT 保存读取复制 CGC 的 ValueAccess/NBTAccess 重载设计，实现跨版本编译期自动切换与零 diffs
---

# 未理解实体 NBT 的跨版本重载零 diffs 设计

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`6d05fd6a`

## 原因
实体 NBT 保存/读取应复制 CGC `GunProjectile` 的设计，但原始实现存在以下问题：
- 直接使用 `NBTUtils` 配合硬编码的 `ThrowableProjectilePropertyTag` 常量逐项读写
- 没有使用属性枚举与 accessor 分层

CGC 的接口分层与重载选择方式如下：
- `ValueAccess`（标注 `@ApiStatus.AvailableSince("1.21.6")`）：
  - 在 1.21.6+ 分支中声明以 `ValueInput` / `ValueOutput` 为参数的方法
- `NBTAccess`：
  - 在 `ValueAccess` 基础上提供以 `CompoundTag` 为参数的重载
- 实体保存/读取统一调用：
  - `this.setX(compoundTag, this.getX(this))`
  - `this.setX(this, this.getX(compoundTag))`
- 编译期按实参类型自动选择重载：
  - 1.20.1 等旧版本分支：实参类型为 `CompoundTag`，选择 `NBTAccess` 的 NBT 重载
  - 1.21.6+ 分支：实参类型为 `ValueInput` / `ValueOutput`，选择 `ValueAccess` 的 Value 重载

跨版本零 diffs 依靠接口调用点的参数类型在编译期选择重载，而不是在 `NBTUtils` 运行时判断。原始实现将 `NBTUtils` 当作普通工具直接调用，也未查阅其他版本分支确认 `ValueAccess` 在 1.21.6+ 的实际签名。

## 用户意见
- 实体 NBT 保存/读取应复制 CGC 的 accessor 设计：
  - 直接调用 `NBTUtils` 没有体现通过重载在编译期自动选择输入类型的设计意图
  - 该设计用于保持跨版本零 diffs
- 1.21.6+ 分支的保存/读取参数是 `ValueInput` / `ValueOutput` 而非 `CompoundTag`：
  - ValueAccess 与 NBTAccess 两套接口用于让编译器在调用点按实参类型自动选择重载
  - 不是在 `NBTUtils` 内选择
- 遇到标注 `@ApiStatus.AvailableSince` 的接口时：
  - 应查阅其他版本分支，确认该接口在各版本中的实际职责和签名

## 正确做法
- 复制实体 NBT 设计前，查阅 CGC 对应版本分支（如 1.21.6+）的以下实现：
  - `ValueAccess`
  - accessor
  - 实体的 save/load 方法
- 完整复制 `ValueAccess` / `NBTAccess` / `ValueAccessor` / `NBTAccessor` / `DataAccessor` 分层，而不是只在实体中调用 `NBTUtils`。
- 实体 `addAdditionalSaveData` / `readAdditionalSaveData` 通过 accessor 重载读写：
  - `this.setX(compoundTag, this.getX(this))`
  - `this.setX(this, this.getX(compoundTag))`
- tag 名统一通过 `Property.getTagName()` 获取，不在实体或 accessor 外硬编码 tag 常量。
- 将版本差异收敛在各分支的 ValueAccess/accessor 实现中，保持调用代码零 diffs。
