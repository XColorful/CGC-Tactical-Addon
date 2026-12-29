package dev.xcolorful.cgctactical.core.init.registry;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.api.minecraft.entity.CustomEntityType;
import dev.xcolorful.cgctactical.core.entity.throwable.EffectCloudEntity;
import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.api.init.registry.IRegistrar;
import dev.xcolorful.customgun.core.api.init.registry.IRegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final IRegistrar<EntityType<?>> ENTITY_TYPES = CustomGun.getRegistrarFactory().createEntityTypes(CgcTactical.MOD_ID);

    public static final IRegistryObject<EntityType<ThrowableProjectile>> THROWABLE_PROJECTILE = ENTITY_TYPES.register(CustomEntityType.THROWABLE_PROJECTILE.getRegistryLocation().getPath(), () -> EntityType.Builder
            .<ThrowableProjectile>of(ThrowableProjectile::new, MobCategory.MISC)
                    /*
                    1格是 0.0625 * 16 = 1
                    半砖是 0.0625 * 16 * 0.5 = 0.5
                    0.125更好扔进半砖高的缝隙
                     */
                    .sized(0.125f, 0.125f)
                    .noSummon()
                    .noSave()
                    /*
                    64 * 16 = 1024
                    对烟雾弹的话确实需要，但仅限于个别有超大地图的玩法
                     */
                    .clientTrackingRange(64)
                    .updateInterval(1)
                    .setShouldReceiveVelocityUpdates(true)
            .build(CustomGun.getMcRegistry().createResourceKey(Registries.ENTITY_TYPE, CustomEntityType.THROWABLE_PROJECTILE.getRegistryLocation()))
    );

    public static final IRegistryObject<EntityType<EffectCloudEntity>> EFFECT_CLOUD = ENTITY_TYPES.register(CustomEntityType.EFFECT_CLOUD.getRegistryLocation().getPath(), () -> EntityType.Builder
            .<EffectCloudEntity>of(EffectCloudEntity::new, MobCategory.MISC)
                    .fireImmune()
                    .sized(6.0f, 0.5f)
                    .noSave()
                    .noSummon()
                    .clientTrackingRange(10)
                    .updateInterval(Integer.MAX_VALUE)
            .build(CustomGun.getMcRegistry().createResourceKey(Registries.ENTITY_TYPE, CustomEntityType.EFFECT_CLOUD.getRegistryLocation()))
    );
}
