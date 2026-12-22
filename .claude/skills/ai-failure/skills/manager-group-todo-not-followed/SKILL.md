---
name: manager-group-todo-not-followed
description: AI 失误自检：TODO 要求按 manager_group 拆分子管理器时不要把所有效果写进同一个 manager
---

# 未按 TODO 的 manager_group 要求拆分管理器

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`61e3d367`

## 原因
任务 TODO 已明确要求各效果行为由 `manager_group` 选中的子管理器实现。原始实现存在以下偏差：
- 把爆炸、烟云、眩晕等效果直接写在 `ThrowableProjectileImpactManager` 同一个类中
- 导致 `manager_group` 没有参与实际分派
- 后续才拆出 `ExplodeImpactManager`、`CloudImpactManager`、`StunImpactManager` 等子管理器

## 用户意见
- 应按 TODO 描述的 `manager_group` 边界拆分各效果实现；把所有分支写在同一个 manager 中会使 `manager_group` 失去意义。
- 子管理器组合需要在模组初始化阶段注册，注册逻辑应放在 `CommonSetup`，而不是模组主类。

## 正确做法
- 遇到 TODO 明确写出 `manager_group` 或分组职责时，按该分组边界拆分子管理器类，不在主管理器里堆叠全部效果分支。
- 每个 manager group 持有自己的 effect/impact/physics/process 管理器。
- 主管理器根据 `manager_group` 查找 group 并委派，不直接实现具体效果。
- 内置 group 在 `CommonSetup.onCommonSetup()` 中注册；子管理器使用独立单例，并在 `releaseImpact` 等方法中实现各自行为。
- 完成前检查 `manager_group` 是否真正参与分派，而不是只作为配置项存在。
