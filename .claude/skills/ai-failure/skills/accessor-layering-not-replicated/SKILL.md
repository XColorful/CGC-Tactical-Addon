---
name: accessor-layering-not-replicated
description: AI 失误自检：同构复制必须完整核对包路径、接口分层、accessor 与实体实现，不能只复制实体类
---

# 同构复制不完整且结构复制有误

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`6d05fd6a`

## 原因
最初为 `ThrowableProjectile` 复制 CGC `GunProjectile` 的同构设计时，结构复制不完整且存在结构性偏差：

1. **访问分层不完整**：
   - 遗漏了 `IThrowableProjectileGetter`、`IThrowableProjectileValueAccess`、`ThrowableProjectileValueAccessor`、`IThrowableProjectileNBTAccess`、`ThrowableProjectileNBTAccessor`、`ThrowableProjectileDataAccessor` 等对应接口与 accessor
   - `IThrowableProjectileDataAccess` 未继承 NBT 访问接口
   - NBT 保存/读取逻辑直接写在 `ThrowableProjectile` 中
2. **结构与参考实现不对齐**：
   - `IThrowableProjectile`、`ThrowableProjectileProperty`、`ThrowableProjectilePropertyTag` 未按 CGC `IGunProjectile` / `GunProjectileProperty` / `GunProjectilePropertyTag` 的对应包层级放置
   - `IThrowableProjectileGetter` 的包目录与 CGC `entity/projectile` 的对应关系不符
   - 接口继承、方法签名和实体调用点未对齐

## 用户意见
- 同构复制应覆盖参考实现的完整访问分层，不能只复制实体类和最外层接口。
- 包位置与接口归属必须与 CGC 对齐，例如与同类型的 `GunProjectile` 的接口关系保持一致：
  - `IThrowableProjectile`、`ThrowableProjectileProperty`、`ThrowableProjectilePropertyTag` 放在 `api/entity`
  - `IThrowableProjectileGetter`、`IThrowableProjectileValueAccess` 等访问接口放在 `api/entity/throwable`
- 包目录、继承关系、accessor 默认实现和实体调用点均属于同构复制范围。

## 正确做法
- 同构复制前完整通读参考实现（CGC `GunProjectile` 及相关版本分支），先核对并列出：
  - 包路径
  - 类/接口清单与继承关系
  - accessor 默认实现
  - 实体调用点
- 镜像包结构：
  - `api/entity` 下的 `IGunProjectile` / `GunProjectileProperty` / `GunProjectilePropertyTag` 对应 `IThrowableProjectile` / `ThrowableProjectileProperty` / `ThrowableProjectilePropertyTag`
  - `api/entity/projectile` 下的 Getter / ValueAccess / NBTAccess / StateAccess / DataAccess / Accessor 对应到 `api/entity/throwable`
- 完整复制访问分层（Getter、ValueAccess、ValueAccessor、NBTAccess、NBTAccessor、DataAccessor、StateAccess、DataAccess），并保持以下内容一致：
  - 接口继承
  - 方法签名（含 nullable 与重载）
  - 默认实现
- 实体实现类实现 DataAccessor，按内存缓存/accessor 分层实现属性访问与保存/读取调用点，不把属性读写逻辑直接堆在实体类中。
- 完成后对照参考实现逐项检查以下内容，不要省略暂时未使用的接口：
  - 包位置
  - 接口继承
  - accessor 实现与实体调用点
