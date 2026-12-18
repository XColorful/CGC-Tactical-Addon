[English](#English)

## 投掷物管理器

- 外部只需要获取全局静态API`IThrowableManager`即可，`IThrowableManager`具体类再往下层层委派功能
- 外部调用视为拥有所有权限

[![IThrowableManager](/docs/api/core/throwable/IThrowableManager.md)](/docs/api/core/throwable/IThrowableManager.md)

### 投掷物主管理器

- 主管理器调度各子管理器
- 提供其下所有子管理器的获取接口

[![IThrowableMainManager](/docs/api/core/throwable/IThrowableMainManager.md)](/docs/api/core/throwable/IThrowableMainManager.md)

# English

## Throwable Manager

- Externally, only the static API `IThrowableManager` needs to be accessed. The concrete `IThrowableManager` class then delegates functionality layer by layer.
- External calls are treated as having full permissions.

[![IThrowableManager](/docs/api/core/throwable/IThrowableManager.md)](/docs/api/core/throwable/IThrowableManager.md)

### Throwable Main Manager

- The Main Manager orchestrates all Sub-Managers.
- Provides getter interfaces for all its Sub-Managers.

[![IThrowableMainManager](/docs/api/core/throwable/IThrowableMainManager.md)](/docs/api/core/throwable/IThrowableMainManager.md)
