---
name: resource-location-misuse
description: AI 失误自检：ResourceLocation/Identifier 临时变量必须用 var 承接并遵循 RL 使用规范
---

# ResourceLocation 临时变量未按规范使用 var

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`3870ae63`

## 原因
`ThrowableEntityRenderer` 使用了 `@Nullable ResourceLocation` 声明临时变量，违反项目 ResourceLocation 使用规范：
- Minecraft 1.21.11 去混淆后，`net.minecraft.resources.ResourceLocation` 改名为 `Identifier`
- 调用方若显式声明具体类型，跨版本时就必须修改 `import` 和类型声明
- 使用 `var` 才能让调用代码保持零 diffs

## 用户意见
- 作为临时变量的 `ResourceLocation` 必须使用 `var` 承接（包括 `@Nullable var`），不能显式声明为 `@Nullable ResourceLocation`。

## 正确做法
- 临时变量类型必须使用 `var`：
  - `var xxxLocation = IApi.getXXXLocation(xxx);`
  - `@Nullable var xxxLocation = ...;`
- 变量名后缀必须为 `location`，与 `Entity#id` 等标识符区分。
- `ResourceLocation` 作为参数且存在其他参数时默认单独换行。
- 只有提供方/定义处才不可避免声明具体类型；调用方不要写以下类型名：
  - `ResourceLocation`
  - `Identifier`
