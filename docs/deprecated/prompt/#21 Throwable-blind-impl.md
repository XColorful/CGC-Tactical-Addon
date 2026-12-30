> #21 提示词

# 

```
CGC Tactical Addon TODO分支预期如下：
不依赖F1关闭GUI渲染
需要能拿到GuiGraphics/GuiGraphicsExtractor
如果Mixin那也只用于派发事件（而不是直接调用渲染类），含GuiGraphics/GuiGraphicsExtractor partialTick getter即可（同IRenderGuiEvent）
CGC 26.12.43.2加了带透明度的材质绘制（GUI），需要额外在屏幕上渲染材质（目前为占位），以让资源包可以在闪光时带上屏幕皮肤（按F1关闭）
如果camera entity为空，取本地玩家；当camara entity有闪光效果时就渲染，无论是不是本地玩家/旁观模式

预计两种方式：
1. Mixin，由于F1会关掉GUI渲染事件，需要研究各版本Mixin注入点来规避这个问题，能否构造或拿到GuiGraphics，以及自行构造是否影响原版
2. 摄像机周围用归零圈同款原理渲染白色（闪光功能），监听GUI事件渲染材质

需要检查第一种方式在各版本的Mixin维护成本和兼容性
不需要编译，目前只需要探测
```

# 

我会先读取相关文档与现有实现，找到 IRenderGuiEvent、闪光效果，以及 26.12.43.2 中新增的透明材质 GUI 绘制，再逐个版本探测 Mixin 注入点的可行性。

## 探测结论

### 1. F1 对各版本 GUI 渲染事件的影响

| 版本 | F1 下 `RenderGuiEvent/Post` 是否仍派发 | 派发位置与 F1 门控 |
|---|---|---|
| **Forge 1.20.1 / 1.20.2 / 1.20.4** | **否**（仅 `screen == null` 时被跳过） | `ForgeGui.render` 派发事件；`GameRenderer.render` 外层 `if (!options.hideGui \|\| screen != null)` 包住 `gui.render(...)` |
| Forge 1.21.1 | 是 | `GameRenderer.render` 无条件调用 `minecraft.gui.render(...)`；CGC 自己的 `forge-compat` `GuiMixin` 在 `Gui.render` HEAD/RETURN 派发兼容 `RenderGuiEvent`（F1 只拦 vanilla layer 的 `!hideGui` 条件） |
| NeoForge 1.21.1 / 1.21.4 | 是 | `Gui.render → GuiLayerManager.render`，`GameRenderer` 无条件调用 `gui.render`；F1 只通过 `guiVisible = () -> !options.hideGui` 跳过具体 layer |
| NeoForge 1.21.6 / 1.21.10 / 1.21.11 | 是 | 同上，`Gui.render → layerManager.render` 无条件执行 |
| NeoForge 26.1.2 | 是 | `GameRenderer.extractGui → Gui.extractRenderState → layerManager.render`，无条件 |
| NeoForge 26.2 / 26.3 | 是 | `Gui.extractRenderState → Hud.extractRenderState → layerManager.render`，无条件（`isHidden` 只门控 layer） |
| NeoForge 26.4 | 是（事件改为 `RenderHudEvent`） | `Hud.extractRenderState → HudLayerManager.render` 无条件；无 partialTick，CGC 的 `NeoRenderGuiEvent` 已改为从 `Minecraft#getDeltaTracker()` 取 |

结论：只有 **Forge 1.20.1/1.20.2/1.20.4** 在 F1 关 HUD 时会完全丢失 GUI 事件。其余版本 F1 不影响事件派发，但 **不能依赖“F1 会关掉事件”来实现皮肤隐藏**，必须在事件处理里显式检查 `ClientGuiUtils.isGuiHidden(mc)`（CGC 已统一：`<26.2 → options.hideGui`，`26.2+ → gui.hud.isHidden()`）。

---

### 2. 需要 Mixin 的版本（仅 Forge 1.20.1–1.20.4）

三个版本的 `GameRenderer.render(float, long, boolean)` 中 GUI 段代码完全相同：

- `GuiGraphics guigraphics = new GuiGraphics(this.minecraft, this.renderBuffers.bufferSource());` 在 `hideGui` 判断**之前**无条件创建，F1 下也仍然存在。
- 只有当 `!hideGui || screen != null` 时才调用 `minecraft.gui.render(guigraphics, partialTick)`，事件被吞掉的就是 `hideGui && screen == null` 这一种情况。

可行注入方式：

1. **在 GUI 段结束后的汇合点注入**：`@Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;getOverlay()Lnet/minecraft/client/gui/screens/Overlay;"))`（1.20.1:952 / 1.20.2:953 / 1.20.4:929，三版本同一目标）。此时 GUI 投影/模型视图已设置好，`guigraphics` 局部变量仍在作用域，后续野生的 `guigraphics.flush()` 会统一 flush。
    - 只在该条件 `minecraft.level != null && options.hideGui && minecraft.screen == null` 派发自定义事件，刚好补齐被跳过的那一支，不与 Forge 事件重复。
    - `partialTick` 直接取 `render` 第一参。
2. **拿到现有实例**：用 MixinExtras `@Local GuiGraphics` 捕获局部变量 `guigraphics`（最干净，不构造新对象）。注意当前 Addon 的 `forge-compat/build.gradle` 没有声明 MixinExtras 依赖（CGC 主仓自己有），要用需补依赖；否则退回方案 3。
3. **自行构造**：`new GuiGraphics(mc, mc.renderBuffers().bufferSource())`。构造函数是纯赋值（只建 PoseStack/ScissorStack，无 GL 状态副作用），1.20.x 的公开构造参数是 `(Minecraft, MultiBufferSource.BufferSource)`。

F1 分支被跳过时的状态注意点（1.20.x）：

- vanilla `Gui.render` 开头才做 `RenderSystem.enableBlend()`，F1 下没执行；1.20.1–1.20.4 的纹理绘制走 `innerBlit`（Tesselator 立即绘制，不设 blend 状态），所以自定义路径绘制材质前应显式 `RenderSystem.enableBlend()`。
- `fill/drawString` 会 `flushIfUnmanaged() → flush()`（关闭深度测试→`endBatch`→恢复），能立即显示；`blit` 是立即绘制。不要在自己的代码里额外调用 `flush()` 提前刷掉 vanilla 尚未提交的 batch（虽然 F1 分支本身没有 HUD batch）。
- `RenderSystem.clear(256)` 在 GUI 分支内，F1 下也不会执行，但 `fill` 的 `flush()` 已关闭深度测试，一般不影响。

---

### 3. 不需要 Mixin 的版本（Forge 1.21.1、NeoForge 1.21.1–26.4）

- **Forge 1.21.1**：CGC `forge-compat` 的 `GuiMixin` + `LayeredDrawMixin` 已经在 `Gui.render` HEAD/RETURN 派发兼容事件，Addon 直接通过 CGC `EventType.RENDER_GUI_EVENT` 监听即可；F1 下事件照常触发。
- **NeoForge 1.21.1–26.3**：平台 `RenderGuiEvent` 照常触发，经 CGC `NeoRenderGuiEvent` 暴露为 `IRenderGuiEvent`。
- **NeoForge 26.4**：平台事件更名 `RenderHudEvent`（事件本身无 partialTick）；CGC `NeoRenderGuiEvent#getPartialTick()` 用 `Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(true)` 补齐，Addon 无需特判。
- 这些版本上若要让皮肤随 F1 隐藏，只需在 `RENDER_GUI_EVENT` 处理里先判断 `ClientGuiUtils.isGuiHidden(mc)`。

---

### 4. GuiGraphics / GuiGraphicsExtractor 构造与“自行构造是否影响原版”

| 版本段 | 可用构造方式 | 构造/使用的副作用 |
|---|---|---|
| 1.20.1–1.21.1 | `new GuiGraphics(mc, mc.renderBuffers().bufferSource())` | 构造无副作用；与 vanilla 共用 `BufferSource`，`fill/drawString` 会自动 `flush()`（会顺带刷掉共享 source 的其它待提交批次） |
| 1.21.4 | `new GuiGraphics(mc, bufferSource)` | 构造无副作用；绘制不自动 flush，vanilla 在 `gui.render` 后立即 `guigraphics.flush()`。若在 flush 之后自行构造并绘制，必须自己 `flush()` |
| 1.21.6–1.21.11 | `new GuiGraphics(mc, guiRenderState)`（1.21.11 起需加 `mouseX, mouseY`） | 纯提交包装，**必须传入活帧的 `GuiRenderState`**（`gameRenderer.guiRenderState`）；传 `new GuiRenderState()` 不会画到屏幕上。每帧 `guiRenderState.reset()`，不能跨帧保留。绘制是延迟提交，顺序由 stratum 决定 |
| 26.1.2–26.3 | 类名变为 `GuiGraphicsExtractor(mc, guiRenderState, mouseX, mouseY)` | 同上，必须传 `gameRenderState.guiRenderState`；26.2/26.3 构造时初始化全屏 scissor 栈 |
| 26.4 | `GuiGraphicsExtractor(mc, guiRenderState, mouseX, mouseY)` | 构造时会 `minecraft.getAtlasManager().getAtlasOrThrow(AtlasIds.GUI)`，必须在资源加载完成后的 extract 阶段使用；提交必须发生在 `GuiRenderer.render()` 之前的提取阶段（render 阶段提交的状态会被下一帧清理/不显示） |

通用要点：所有版本的构造器都是 `public`；构造本身不改原版状态，“影响原版”的风险只来自共享的 `BufferSource`/`GuiRenderState` 和 flush/状态时机，按要求绘制时等于额外增加自己的提交内容，属于预期行为。

---

### 5. 维护成本评估

- **Forge 1.20.1 / 1.20.2 / 1.20.4**：需要一个很小的客户端 Mixin（1 个类，目标三版本完全一致，官方映射+refmap 稳定），成本低。若要捕获局部 `GuiGraphics` 需给 Addon 补 MixinExtras，否则用“自造 `GuiGraphics` + `getOverlay()` 锚点”即可。
- **Forge 1.21.1**：**0 成本**，CGC 已自带 `GuiMixin` 派发。
- **NeoForge 1.21.1–26.4（含 26.4 事件改名）**：**0 成本**，平台事件在 F1 下照常触发，CGC 已适配 API 差异。
- 如果实现里坚持每个版本都用自定义事件/自定义派发，则 1.21.6+ 因延迟提交阶段和 `GuiRenderState` 生命周期、26.4 因 `RenderHudEvent` 更名与提取阶段拆分，会引入不必要的跨版本维护；建议只在 1.20.x 补 Mixin，其余版本复用 CGC `RENDER_GUI_EVENT`。

结合预期中的第二种方式：白色闪光走 `RENDER_TRANSLUCENT_EVENT`（26.2+ 走 `SUBMIT_CUSTOM_GEOMETRY_EVENT`）的归零圈同款几何渲染，本身不受 F1 限制；屏幕皮肤走 GUI 事件并在处理里显式判断 `ClientGuiUtils.isGuiHidden`。若皮肤需要在 F1 下也显示，则只有 1.20.x 需要上述 Mixin。另外 camera entity 为空取本地玩家、旁观者/非本地玩家仍渲染等判定都属于事件处理逻辑，不影响上述注入点选择。
