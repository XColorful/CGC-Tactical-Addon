---
name: completion-audit
description: 长任务完成汇报、提交前逐项核对 TODO/需求、检查占位项与资源文档测试时使用；防止未完成项被混入"已完成"
---

# 完成前核对与汇报

## 项目版本
CGC Tactical Addon 0.0.36.2

## 适用时机
- 准备宣告框架/功能完成、提交 PR 或回复"已完成"之前
- 用户提出 review 意见并完成修改后

## 核心规则

1. **按 TODO/需求逐项核对，不凭整体印象汇报**
   - 每一项标注状态：
     - 已实现并验证：说明验证方式
     - 仅实现框架/占位：列出后续待办
     - 未实现：说明原因与依赖
   - 不要只报告"框架已完成"而省略未完成项
   - TODO 仅是规划参考；范围变化或与当前实现不一致时显式说明

2. **检查容易漏掉的非代码项**
   - **无调用点的接口/方法**：全仓搜索确认是否接入流程（例：`impactEffect` 只定义未调用）
   - **机制接线**：注册、事件、同步、渲染、manager group/tag、资源加载是否真正生效
   - **占位资源与语言**：`sounds.json`、占位 ogg、lang、粒子 json、模型/贴图引用
   - **数据字段**：新增解析字段是否被实际使用（例：`trigger_on_explode` 只解析未使用）
   - **文档**：`docs/api/**`、`docs/architecture/core/Home.md`、`docs/architecture/core/api/api-index.md`、throwable/melee 框架文档、`wiki-role` 检查、`Term Translation`、wiki 数据字段

3. **测试与验证**
   - 运行时代码变更需给出可复现的测试方式与结果；未做运行时验证必须明确说明
   - 只通过编译/构建不能称为功能验证完成
   - 不得静默跳过测试或用"暂时没有测试"掩盖

4. **阻塞、暂缓与上游缺失必须显式上报**
   - 列出：上游 CGC 缺失能力、尚未确认的设计、暂缓项、临时方案
   - 说明影响范围与建议，向维护者提问后再继续或结束
   - 不把代码里的 TODO 注释、`@PureAiGenerated` 注释中的待办当作已完成

5. **审查反馈沉淀到通用规则**
   - 用户 review 指出的 Agent 失误，按 `ai-generation-convention` 处理：
     - 归因到对应的 guardrail（任务对齐 / 同构复制 / 项目规范与封装 / 完成核对）
     - 更新该 guardrail 的规则与检查清单，使其覆盖同类新场景；仅在"来源案例"追加精简案例
     - 不新建只对应单次错误的专用 skill；现有 guardrail 无法覆盖的新通用原则才新增

## 完成检查清单
- [ ] TODO/需求逐项已核对并分级标注
- [ ] 无未接线的接口/注册/渲染/同步
- [ ] 占位资源、语言、数据字段已检查
- [ ] 文档与 wiki 检查项已处理或说明
- [ ] 已给出测试方式/结果；未验证项已标明
- [ ] 阻塞/暂缓/上游缺失已显式列出并询问维护者

## 来源案例（精简）
- #16 `Throwable-entity-skeleton` 汇报"框架已完成"时，遗漏了：效果管理器 TODO 桩、`impactEffect` 无调用点、烟雾行为、tail/cloud 粒子解析、`entity_transform`、`setEntityRendering`、`sounds.json`/ogg/lang、`ForgeModEntities` 未接线、文档未更新与未运行时验证（`6d05fd6a` / `61e3d367` / `3870ae63` / `52ec6f6`）
