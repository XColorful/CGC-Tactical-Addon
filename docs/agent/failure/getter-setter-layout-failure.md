commit: `6d05fd6a`
failure: `EffectCloudEntity`自身大量数据参数getter/setter按成对混排且使用`isXXX`命名，未按`ResourcePojo`、`IGunModelObjectRenderer`的先getter后setter排版与用`getXXX`代替`isXXX`的既有写法；当字段有数据化规模时都保持get命名，没有显著的多字段特征时可以有hasXXX；不影响作为功能本身的has方法
