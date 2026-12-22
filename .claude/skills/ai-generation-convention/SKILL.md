---
name: ai-generation-convention
description: 在 CGC Tactical Addon 长自动任务中标记与汇报 AI 自动化生成代码、响应用户审核反馈的规范
---

## 目的

- 区分用户逐步指导下的 AI 辅助代码与 Agent 高度自动化生成的代码
- 通过人工审查标记追踪高度自动化生成代码的审查状态
- 让长任务的更新内容、测试方式与待审查代码规模可追踪
- 用户审核与 Agent 修改的迭代协作

## 背景

- 当用户逐步指导或参与时，AI 仅充当工具，所有代码均需用户审查，不属于高度自动化生成
- 当用户明确指出长自动任务，且允许连续多个 commit 时，Agent 会高度自动化生成大量代码，未经人工逐步审查
- 缺少标记时，维护者难以区分哪些代码需要人工审查、哪些代码不能作为稳定 API 或标准示范
- 用户提出审核意见后，Agent 执行修改流程，并总结是否有失误的 failure 项

### 设计说明

- `docs/agent/failure` 记录 Agent 曾经犯的错误，作为额外检查防止注意力涣散
  - 文件名为问题，第一行为引入问题的 commit（`commit: <短哈希>`），第二行为情景简述（`failure: <简述>`）
- `PureAiGenerated` 标记完全由 Agent 高度自动化生成的代码，`NeedHumanReview` 标记其中待人工审查的部分
- 审查进度通过移除标记体现：移除 `NeedHumanReview` 仅表示维护者审查过代码，移除 `PureAiGenerated` 表示维护者已完全浏览并认可其设计实现
- 包含 `PureAiGenerated` 的代码默认不作为稳定 API 与标准示范，同构模仿其生成的代码仍需继续添加标记
- 审核意见可通过 `NeedHumanReview#todo`（需要执行修改的内容）、`NeedHumanReview#comments`（注释说明）与 `PureAiGenerated#comments`（注释说明）标注
- 用户审核提出问题，Agent 修改后需要总结是否有 failure 问题

## 使用规范

当用户逐步指导或参与时：
- 所有代码均需用户审查，视为辅助而不添加 AI 标记

当用户明确指出长自动任务，连续多个 commit 时：
- 查阅 `dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated` 与 `dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview` 规则
- 对照 `docs/agent/failure` 中已记录的问题额外自检，避免重复犯错

长任务完成后：
- 说明更新内容
- 说明测试方式
- 说明本次新增 `PureAiGenerated` 与 `NeedHumanReview` 数量

用户提出审核意见后：
- 阅读用户最近的 `review:` 提交与代码中的 `NeedHumanReview#todo` / `comments` 标注
- 按 `todo` 逐项执行修改，参考 `comments` 说明
- 总结本次问题是否属于 Agent 失误（failure）：
  - 是：在 `docs/agent/failure` 下新增记录，文件名为问题，第一行为引入问题的 `commit`，第二行为 `failure` 情景简述
  - 否：说明无需记录
- 说明本次修改内容与测试方式
