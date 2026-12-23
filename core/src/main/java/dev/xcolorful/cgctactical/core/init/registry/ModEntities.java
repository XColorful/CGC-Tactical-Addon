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
                    .sized(0.25f, 0.25f)
                    .noSummon()
                    .noSave()
                    .clientTrackingRange(10)
                    .updateInterval(4)
                    .setShouldReceiveVelocityUpdates(false)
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
