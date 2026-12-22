---
name: if-nesting
description: AI 失误自检：避免 EffectCloudEntity#tick 式的深层 if 嵌套，用卫语句隔离前置判定与业务逻辑
---

# if 嵌套过深

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`6d05fd6a`

## 原因
`EffectCloudEntity#tick` 没有用卫语句提前返回，导致缩进过深、主流程难以一眼看清。被层层嵌套在 `if` 中的逻辑包括：
- 客户端判定
- tick 间隔判定
- 实体筛选
- 点燃和烟雾熄灭

## 用户意见
- `tick` 中判定逻辑与业务逻辑层层嵌套，应使用卫语句隔离，提前返回非主流程分支。

## 正确做法
- 在方法开头用独立 `if` + `return` 处理前置条件：
  - `level.isClientSide()`
  - `tickCount % 10 != 0`
- 让主业务逻辑保持在最小缩进层级，不要为每个分支继续向右嵌套。
- 复杂条件拆成小步骤或提前返回；保留原有执行顺序和副作用时机。
- 新增条件分支前，先检查能否用卫语句把非主流程剥离出去。
