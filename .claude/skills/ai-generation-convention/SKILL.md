---
name: ai-generation-convention
description: 涉及 CGC Tactical Addon 仓库的任何修改都必须先阅读的规范：AI 生成代码标记与汇报、通用自检 guardrail、审核反馈响应、提交署名
---

## 目的

- 区分用户逐步指导下的 AI 辅助代码与 Agent 高度自动化生成的代码
- 通过人工审查标记追踪高度自动化生成代码的审查状态
- 让长任务的更新内容、测试方式与待审查代码规模可追踪
- 从失败案例提炼通用开发规范（guardrail），降低再次犯同类错误与换场景再犯新错误的概率
- 用户审核与 Agent 修改的迭代协作

## 背景

- 当用户逐步指导或参与时，AI 仅充当工具，所有代码均需用户审查，不属于高度自动化生成
- 当用户明确指出长自动任务，且允许连续多个 commit 时，Agent 会高度自动化生成大量代码，未经人工逐步审查
- 缺少标记时，维护者难以区分哪些代码需要人工审查、哪些代码不能作为稳定 API 或标准示范
- 仅按"一次错误一个 skill"记录历史问题，后续 Agent 只能记住具体案例，难以迁移到新场景；需要提炼为按任务阶段组织的通用规则与检查清单
- 用户提出审核意见后，Agent 执行修改流程，并总结是否有失误的 failure 项

### 设计说明

#### AI 标记与审查

- `PureAiGenerated` 标记完全由 Agent 高度自动化生成的代码，`NeedHumanReview` 标记其中待人工审查的部分
- 审查进度通过移除标记体现：移除 `NeedHumanReview` 仅表示维护者审查过代码，移除 `PureAiGenerated` 表示维护者已完全浏览并认可其设计实现
- 包含 `PureAiGenerated` 的代码默认不作为稳定 API 与标准示范，同构模仿其生成的代码仍需继续添加标记
- 审核意见可通过 `NeedHumanReview#todo`（需要执行修改的内容）、`NeedHumanReview#comments`（注释说明）与 `PureAiGenerated#comments`（注释说明）标注
- 用户审核提出问题，Agent 修改后需要总结是否有 failure 问题

#### AI 自检 guardrail

- `.claude/skills/ai-failure/` 插件保存从历史失败提炼出的**通用自检规则（guardrail）**，不再按单次错误拆分为事故记录 skill
- guardrail 按任务阶段与错误根因组织，面向未来未出现过的场景也能适用；具体历史案例只作为 `## 来源案例` 中的精简锚点
- 每个 guardrail 需包含：
  - `description`：写明适用时机，便于按需加载
  - `## 项目版本`：当前模组名与版本号（如 `CGC Tactical Addon 0.0.36.2`），避免多仓库/多版本加载时混淆，便于其他跨版本模组复用
  - 适用时机、核心规则、可执行的检查清单、精简来源案例
- 当前 guardrail 列表（`.claude/skills/ai-failure/skills/<name>/SKILL.md`）：
  - `task-alignment-and-planning`：开工前对齐需求/PR 拆分/参考实现/上游 CGC 依赖
  - `isomorphic-copy-protocol`：同构复制参考实现的完整结构、分层、包路径、命名与设计意图
  - `project-conventions-and-wrappers`：兼容封装、命名、数据与代码风格规范
  - `completion-audit`：完成前逐项核对 TODO/占位/资源/文档/测试并显式汇报阻塞与暂缓项
- 维护规则：
  - `.claude/skills/ai-failure/` 下的 guardrail 完全由 AI 编写和修改，人工审核宽松；AI 可自行决定最有利于后续高效完成任务的写法与结构
  - 内容要面向后续 Agent 写成完整、规范、可执行的技术说明，不直接照搬用户的对话式提示词；较长表述用分级缩进拆成子项
  - 用户 review 指出 Agent 失误时，优先更新已有 guardrail 的核心规则/检查清单，使其覆盖同类新场景，并在来源案例追加一行精简记录（短哈希 + 现象）
  - 不新增只对应一次具体错误的专用 skill；只有出现现有 guardrail 无法覆盖的新通用原则时才新增 guardrail，并同步更新本 convention 的 guardrail 列表
  - 发现规则重复或可合并时及时精简，避免 skill 膨胀
  - `plugin.json` 的 `version` 必须与修改该插件时的 CGC Tactical Addon 版本保持一致（以 `gradle.properties` 的 `mod_version` 为准）；每次修改 guardrail 时同步确认，各 skill 的 `## 项目版本` 同样更新为相同版本

## 使用规范

当用户逐步指导或参与时：
- 所有代码均需用户审查，视为辅助而不添加 AI 标记
- 辅助提交（含 merge、冲突解决等简单提交）不加 `Co-Authored-By` 尾注

当用户明确指出长自动任务，连续多个 commit 时：
- 每个 commit 的消息添加 `Co-Authored-By` 尾注，署名统一写 `Claude Code`，不使用具体 Claude 模型名（如 `Claude Sonnet`、`Claude Opus`）
- 开工前阅读 `.claude/skills/ai-failure/skills/task-alignment-and-planning/SKILL.md`（或加载对应 skill）：对齐范围、PR 拆分、LRTactical 对照与 CGC 上游依赖
- 编码中涉及同构复制/参照现有实现时阅读 `isomorphic-copy-protocol`；涉及平台 API、命名、数据与代码风格时阅读 `project-conventions-and-wrappers`，并按需加载项目既有 convention skill/文档
- 完成前阅读 `completion-audit`：逐项核对 TODO/需求、占位项、资源、文档与测试，显式汇报阻塞/暂缓/未验证项
- 查阅 `dev.xcolorful.cgctactical.core.api.annotation.PureAiGenerated` 与 `dev.xcolorful.cgctactical.core.api.annotation.NeedHumanReview` 规则

长任务完成后：
- 说明更新内容
- 说明测试方式（未做运行时验证需明确说明）
- 说明本次新增 `PureAiGenerated` 与 `NeedHumanReview` 数量
- 按 `completion-audit` 汇报 TODO/需求逐项状态与未完成/暂缓项

用户提出审核意见后：
- 阅读用户最近的 `review:` 提交与代码中的 `NeedHumanReview#todo` / `comments` 标注
- 按 `todo` 逐项执行修改，参考 `comments` 说明
- 总结本次问题是否属于 Agent 失误（failure）：
  - 是：按根因归类到现有 guardrail，更新对应 `SKILL.md` 的核心规则/检查清单与来源案例（同类问题优先更新已有 guardrail，不新建单次错误专用 skill）
    - 若是现有 guardrail 无法覆盖的新通用原则：新增 guardrail skill，包含 `## 项目版本`、适用时机、核心规则、检查清单与 `## 来源案例`，并更新本 convention 的 guardrail 列表
    - 同步确认 `plugin.json` 的 `version` 与 `gradle.properties` 的 `mod_version` 一致
  - 否：说明无需记录
- 说明本次修改内容与测试方式
