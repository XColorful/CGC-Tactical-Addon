commit: `61e3d367`
failure: `ThrowableProjectileImpactManager`与`CustomExplosion`直接调用`Entity#hurt`，未使用跨版本兼容封装`EntityUtils.hurt`，修正时还遗留了`LivingEntity#hurt`场景
