---
name: get-entity-from-level
description: AI 失误自检：获取实体走 WorldUtils/ClientWorldUtils 兼容封装，不在客户端路径直接 level().getEntity
---

# 直接从 Level 获取实体未走 WorldUtils 封装

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`6d05fd6a`

## 原因
`_ThrowableProjectileSync` 直接调用 `level().getEntity` 获取实体，绕过了项目的跨版本兼容封装：
- 未使用 `WorldUtils` / `ClientWorldUtils`
- 该同步解码发生在客户端
- CGC `WorldUtils` 只支持 `ServerLevel`，应选择客户端封装 `ClientWorldUtils`

## 用户意见
- `_ThrowableProjectileSync` 的客户端实体查找应使用 `ClientWorldUtils.getEntityById`。
- CGC 本体的 `WorldUtils` 目前只支持 `ServerLevel`，以下场景需要选择对应的客户端封装：
  - 客户端场景
  - 通用 `Level` 场景

## 正确做法
- 获取实体优先使用项目兼容封装：
  - 客户端路径：`ClientWorldUtils.getEntityById((ClientLevel) level, id)`
  - 服务端：按对应 `WorldUtils` 封装处理
- 先判断代码运行侧再选择封装，不要直接调用 `level().getEntity(...)`。
- 若 CGC 本体尚无对应封装：
  - 先确认其支持范围
  - 明确选择已有的客户端/服务端封装
  - 不要绕过封装直接调用平台 API
