package dev.xcolorful.cgctactical.neoforge.mixin.throwable.explode;

import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.CustomExplosion;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.EventHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CustomExplosion.class)
public abstract class CustomExplosionMixin {

    @Inject(method = "onExplosionDetonate", at = @At("HEAD"), remap = false)
    private static void cgctactical$onExplosionDetonate(Level level, Explosion explosion, List<Entity> list, double diameter, CallbackInfo ci) {
        EventHooks.onExplosionDetonate(level, explosion, list, diameter);
    }
}
