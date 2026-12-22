---
name: getter-setter-layout
description: AI 失误自检：数据对象 getter/setter 按先全部 getter 后全部 setter 排版，布尔 getter 用 getXXX 而非 isXXX
---

# getter/setter 排版与命名不当

## 项目版本
CGC Tactical Addon 0.0.36.2

## 引入 commit
`6d05fd6a`

## 原因
`EffectCloudEntity` 自身的数据参数 getter/setter 未按既有实现（如 `ResourcePojo`、`IGunModelObjectRenderer`）的写法处理：
- 按字段成对混排，未先集中列出全部 getter、再集中列出全部 setter
- 使用 `isXXX` 命名，未用 `getXXX` 代替

## 用户意见
- getter/setter 的排版与命名必须遵循 `ResourcePojo`、`IGunModelObjectRenderer` 等既有实现的写法：
  - 先集中列出 getter，再集中列出 setter
  - 用 `getXXX` 代替 `isXXX`
- 命名规则：
  - 数据字段较多时统一使用 `getXXX`
  - 仅在没有显著多字段特征且语义确为状态判断时可用 `hasXXX`

## 正确做法
- 数据类字段访问器按字段声明顺序，先全部列出 getter，再全部列出 setter，不要成对混排。
- 布尔数据属性的 getter 使用 `getXXX`，不用 `isXXX`。
- `hasXXX` 的使用范围：
  - 确有“是否拥有”语义的方法
  - 功能自身的判断方法
  - 多字段数据对象统一保持 `getXXX`
- 修改命名后同步更新类内调用和外部调用点。
