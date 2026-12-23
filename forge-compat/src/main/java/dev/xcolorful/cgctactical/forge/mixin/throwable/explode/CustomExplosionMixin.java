package dev.xcolorful.cgctactical.forge.mixin.throwable.explode;

import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.CustomExplosion;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.ForgeEventFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CustomExplosion.class)
public abstract class CustomExplosionMixin {

    @Inject(method = "onExplosionDetonate", at = @At("HEAD"), remap = false)
    private static void cgctactical$onExplosionDetonate(Level level, Explosion explosion, List<Entity> list, double diameter, CallbackInfo ci) {
        ForgeEventFactory.onExplosionDetonate(level, explosion, list, diameter);
    }
}
