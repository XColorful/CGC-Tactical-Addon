[English](#English)

## 投射物管理器

- 外部只需要获取全局静态API`IThrowableProjectileManager`即可，`IThrowableProjectileManager`具体类再往下层层委派功能
- 外部调用视为拥有所有权限

[![IThrowableProjectileManager](/docs/api/core/throwable/projectile/IThrowableProjectileManager.md)](/docs/api/core/throwable/projectile/IThrowableProjectileManager.md)

### 投射物主管理器

- 主管理器调度各子管理器
- 提供其下所有子管理器的获取接口

[![IThrowableProjectileMainManager](/docs/api/core/throwable/projectile/IThrowableProjectileMainManager.md)](/docs/api/core/throwable/projectile/IThrowableProjectileMainManager.md)

# English

## Throwable Projectile Manager

- Externally, only the static API `IThrowableProjectileManager` needs to be accessed. The concrete `IThrowableProjectileManager` class then delegates functionality layer by layer.
- External calls are treated as having full permissions.

[![IThrowableProjectileManager](/docs/api/core/throwable/projectile/IThrowableProjectileManager.md)](/docs/api/core/throwable/projectile/IThrowableProjectileManager.md)

### Throwable Projectile Main Manager

- The Main Manager orchestrates all Sub-Managers.
- Provides getter interfaces for all its Sub-Managers.

[![IThrowableProjectileMainManager](/docs/api/core/throwable/projectile/IThrowableProjectileMainManager.md)](/docs/api/core/throwable/projectile/IThrowableProjectileMainManager.md)
