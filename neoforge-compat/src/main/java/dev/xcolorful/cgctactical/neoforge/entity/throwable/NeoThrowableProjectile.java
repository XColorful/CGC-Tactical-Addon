package dev.xcolorful.cgctactical.neoforge.entity.throwable;

import dev.xcolorful.cgctactical.core.entity.throwable.ThrowableProjectile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;

public class NeoThrowableProjectile extends ThrowableProjectile {

    public NeoThrowableProjectile(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }
}
