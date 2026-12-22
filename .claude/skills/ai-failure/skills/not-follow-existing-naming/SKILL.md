---
name: not-follow-existing-naming
description: AI 失误自检：新类与注册名沿用项目已有统一命名，不保留旧项目前缀并同步全部引用
---

# 未按已有统一命名去掉旧前缀

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`6d05fd6a`

## 原因
从 LRTactical 迁移 `EffectCloudEntity` 时保留了 `SpEffectCloudEntity` 的 `sp` 前缀，未按项目已统一的 `effect_cloud` 命名处理：
- 类名保留了旧前缀
- 注册 id 及相关引用不一致

## 用户意见
- 类名与资源标识必须遵循项目已统一的 `effect_cloud` 命名，不保留 LRTactical 时期的 `sp` 前缀。
- 重命名后，相关类名、注册项和引用需要保持一致。

## 正确做法
- 新增或迁移类前先搜索同类实现、资源 id 和注册名，确认项目当前统一命名（例如 `effect_cloud`）。
- 命名沿用已有无前缀形式，除非项目明确保留旧名作为兼容别名。
- 重命名时同步修改以下位置，并全局搜索旧名确认无残留：
  - 类名与构造器
  - 注册表项（如 `ModEntities`）
  - 实体 type id
  - 注释与所有引用处
