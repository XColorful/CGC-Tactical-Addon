> #14 提示词

# 

```
研究下Lrtactical的ThrowableItem#useOnRelease是干什么用的？是否需要重载？是否会导致Release时再tick一次？
```

# 

I'll look at both projects' `ThrowableItem` implementations.

Both are 1.20.1 Forge. Now let me check the vanilla `Item#useOnRelease` semantics and where it's called.

## 结论先行

- `useOnRelease` 是 vanilla 给**弩**用的钩子，和“松开时才 use”没有关系。
- 抛掷物**不需要重载**它；重载成 `true` 只带来一个副作用：**release 的同一 tick 里会多调用一次 `onUseTick`**（tick 计数不前进）。
- Lr 之所以没炸，是因为默认堆叠为 1、`shrink(1)` 后 `useItem` 空了，那次多余调用打到了 `AIR.onUseTick()` 的空实现上。

## 1. 它到底是什么

`net.minecraft.world.item.Item`（1.20.1）：

```java
/**
 * If this stack's item is a crossbow
 */
public boolean useOnRelease(ItemStack pStack) {
   return pStack.getItem() == Items.CROSSBOW;
}
```

全工程只有两个调用点，都在 `LivingEntity`：

**a. 松开时 —— 造成“release 再 tick 一次”**

```java
// LivingEntity#releaseUsingItem()  3241-3249
this.useItem.releaseUsing(this.level(), this, this.getUseItemRemainingTicks());
...
if (this.useItem.useOnRelease()) {
   this.updatingUsingItem();      // → updateUsingItem(useItem) → onUseTick(...)
}
this.stopUsingItem();
```

**b. 使用时长耗尽时 —— 阻止自动完成**

```java
// LivingEntity#updateUsingItem()  3091-3093
if (--this.useItemRemaining <= 0 && !this.level().isClientSide && !pUsingItem.useOnRelease()) {
   this.completeUsingItem();
}
```

弩需要它是为了让持有时长耗尽后还能继续“保持使用/更新”，抛掷物没有这个诉求。

## 2. 是不是真的会再 tick 一次

会，但**不是新的一帧**，而是同一次 tick 计数的重复调用：

- `updatingUsingItem()` → `updateUsingItem(useItem)` → `pUsingItem.onUseTick(level, entity, useItem, getUseItemRemainingTicks())`，之后才 `--useItemRemaining`。
- 因为传参前没有递减，这次拿到的 `ticksUsingItem` 和本次/上一次正常 tick 完全相同。所以引信若按“每调用一次减一格”实现，松手瞬间会凭空少一格。
- 客户端也会发生：`MultiPlayerGameMode.releaseUsingItem` 里直接 `pPlayer.releaseUsingItem()`，然后才发 `RELEASE_USE_ITEM` 包；服务端收包后再独立执行一遍。

服务端这次多余调用能否落到我们的实现上，取决于松手时 `useItem` 还在不在：

| 情况 | 结果 |
|---|---|
| 堆叠 1，`shrink(1)` 后变空 | `ItemStack.getItem()` 返回 `Items.AIR`，`onUseTick` 是空实现 → 服务端无感（客户端没 shrink，客户端仍会调一次） |
| 堆叠 > 1 | `useItem` 非空 → 服务端真的会多调一次 `ThrowableItem#onUseTick`，tick 值不变 |
| 远程引爆，换手成起爆器 | `itemStack != useItem` → 直接 `stopUsingItem()`，不会多调 |

## 3. Lr 为什么这么写

- `git log -S useOnRelease` 显示只有初始提交 `f3126ee`，没有后续修改或说明。
- TACZ 全库（`GunItem`、`AbstractGunItem` 等）都没有用过这个 API，所以不是照抄 TACZ 的既有模式。
- 最可能的原因是按方法名误读成了“松开时才 use”，但实际上 `releaseUsing` 本来就会在松手时被调用，这个重载对投掷流程没有作用。

## 4. 对 CGC 的建议

[ThrowableItem.java:85](core/src/main/java/dev/xcolorful/cgctactical/core/item/throwable/ThrowableItem.java:85) 这段是从 Lr 照搬的，可以删掉（保留 `Item` 默认的 `false`）。唯一会变化的边角情况：

- 默认 `false` 时，按住到 `getUseDuration()`（`20 * 999` = 999 秒）耗尽，服务端会走 `completeUsingItem()` → 非食物默认 `finishUsingItem` 返回原 stack → `stopUsingItem()`，即“不投出、静默结束”。
- 保持 `true` 则不会自动结束，可以一直按着直到松手。

如果想保证“只在松手时投掷”，正确做法是处理 `finishUsingItem` 或把时长设成足够大，而不是借用 `useOnRelease`。另外，`onUseTick` 里的引信/烹饪逻辑应按 `ticksRemaining` 推导状态，而不是“每调用一次累加”，这样即使将来堆叠大于 1，也不会被这次重复调用影响。

# 
---

```
现在要完成CGC Tactical Addon当前PR功能收尾，即ThrowableItem两个原版方法挂到runtime上，并且新增runtime接口
- 暂不需要根据index自定义生成类，原LR的index里getType似乎没有被引用过，实体生成先等等
- 可以调用CGC的skill来辅助开发，作用于CGC Tactical Addon，唯一区别是旧项目文档在docs-lrtactical
- 完成后应该ThrowableItem自身的功能已经完成
```

# 

我会先查看 CGC Tactical Addon 的文档与相关代码结构，再实现 ThrowableItem 的运行时挂载与接口。

已理清结构：`onUseTick` 与 `releaseUsing` 是 `ThrowableItem` 仅剩的两个 TODO，将新建 `IThrowableUseRuntime` 并接入现有投掷物进程管理器完成委派。

# 

```
可以参考CGC迁移时GunItem对tacz的重构，从而供tactical addon迁移lrtactical时参考
```

# 

`IThrowableUseRuntime` 已建立并接到 `IThrowableRuntime` 与 `ThrowableProcessManager`，接下来编译验证并补齐 API 文档。

# 

```
useTick改挂到process runtime并重新命名，release using还有throw都挂到impact上，不新增useruntime
并且参数跟Gun item runtime一样用ILivingEntity+LivingEntity，不用照搬原版方法参数
```

# 

收到调整：不新增 UseRuntime，`useTick` 改名并挂到 ProcessRuntime，`releaseUsing` 与 `throw` 挂到 ImpactRuntime，参数改为实体接口 + LivingEntity 形式；我先核对 CGC 的对应接口命名。

Gradle 离线缺少 fastutil 缓存且网络下载过慢，我改用本地已编译类路径直接 `javac` 验证改动文件。

已按你的调整完成收尾：

- **ProcessRuntime**：`IThrowableProcessRuntime#tickUse(...)`（由 `useTick` 改名）挂到 `ThrowableProcessManager`，对应原版 `onUseTick`。
- **ImpactRuntime**：`IThrowableImpactRuntime#releaseUsing(...)` 与 `#throwItem(...)`（`throw` 为 Java 关键字）挂到 `ThrowableImpactManager`。
- **不新增 UseRuntime**：`IThrowableRuntime` 仍只聚合 Impact、Process。
- **参数**：统一改为 `CombatantProperty, IThrowable, ItemStack, ILivingCombatant, LivingEntity`，与 Gun/Melee 的 Runtime 参数风格一致，不再照搬原版 `Level/LivingEntity/ItemStack/int` 参数。
- **ThrowableItem**：`onUseTick` / `releaseUsing` 两个原版回调改为获取 `ILivingCombatant` 后委派给对应 Runtime 方法；`IThrowableRuntime` 的委派方法通过 `ThrowableManager` 的 manager group 分发。管理器具体投掷逻辑保留 TODO，等待投掷物实体生成。
- **文档**：补充了 `IThrowableImpactRuntime`、`IThrowableProcessRuntime` 的 API 文档。

验证：改动涉及的 Java 文件已用本地类路径经 `javac` 编译通过（EXIT:0）；完整 Gradle 构建因 wrapper 下载超时及本地缓存缺失 `fastutil-8.5.9.jar` 未能执行。未提交，供你审查。

# 

```
除了生成实体以外的功能需要实现
```

# 

我先检查当前代码中投掷物数据、冷却与远程引爆相关 API，确认除生成实体外还需实现哪些逻辑。

# 

```
引爆不需要做
```

# 

已确认：远程引爆不做；除生成/投放实体外，实现 `releaseUsing` 的准备时间判定、`tickUse` 的烹饪超时判定，以及 `throwItem` 的冷却设置与物品消耗。

已实现除生成投掷物实体与远程引爆外的功能：

- ThrowableProcessManager.java (core/src/main/java/dev/xcolorful/cgctactical/core/throwable/process/ThrowableProcessManager.java)
    - `tickUse`：解析投掷物数据；若为 `cookable` 且使用时长达到 `prepare_time + entity.life_time`，在服务端调用 `throwItem` 并停止使用物品。
- ThrowableImpactManager.java (core/src/main/java/dev/xcolorful/cgctactical/core/throwable/impact/ThrowableImpactManager.java)
    - `releaseUsing`：解析投掷物数据；达到 `prepare_time` 后在服务端调用 `throwItem`。
    - `throwItem`：根据 `cooldown_category` 为战斗生物设置物品冷却，并将投掷物堆叠数量减少 1；实体生成位置保留 TODO。
- 远程引爆（切换起爆器等）未实现。

改动涉及的 Java 文件已通过本地类路径 `javac` 编译验证（EXIT:0）；未提交，等待审查。
