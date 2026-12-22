---
name: entity-hurt-platform-api
description: AI 失误自检：实体伤害统一走 EntityUtils.hurt 跨版本封装，包括 LivingEntity/Monster 的 hurt 调用
---

# 直接调用平台 Entity#hurt 未走兼容封装

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`61e3d367`

## 原因
`ThrowableProjectileImpactManager` 与 `CustomExplosion` 直接调用 `Entity#hurt`，未使用项目的跨版本兼容封装 `EntityUtils.hurt`。修正时还存在以下遗漏：
- 只处理了部分调用点
- 仍遗留 `LivingEntity#hurt`（含 `Monster#hurt`）场景

## 用户意见
- `CustomExplosion` 中的以下调用都属于 `EntityUtils.hurt` 的封装范围，不能只替换其中一处：
  - `Entity#hurt`
  - `Monster#hurt`

## 正确做法
- 所有实体伤害统一调用 `EntityUtils.hurt(entity, damageSource, amount)`，包括以下类型的 hurt 调用：
  - `Entity`
  - `LivingEntity`
  - `Monster`
- 不要直接调用平台 API：
  - `Entity#hurt`
  - `LivingEntity#hurt`
  - `Monster#hurt`
- 修改时全局搜索以下内容，确认所有重载和调用点都已替换：
  - `.hurt(` 调用
  - 相关类型的 hurt 调用
- 使用其他平台 API 时优先查找项目兼容封装；若没有等价抽象，上报维护者决定是否新增封装。
