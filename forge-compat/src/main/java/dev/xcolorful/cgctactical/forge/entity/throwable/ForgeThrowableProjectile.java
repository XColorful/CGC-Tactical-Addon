package dev.xcolorful.cgctactical.forge.entity.throwable;

import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

public class ForgeThrowableProjectile extends ThrowableProjectile {

    public ForgeThrowableProjectile(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }
}
