package dev.xcolorful.cgctactical.forge.mixin.throwable.explode;

import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.ExplodeImpactManager;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.ForgeEventFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ExplodeImpactManager.class)
public abstract class ExplodeImpactManagerMixin {

    @Inject(method = "onExplosionStart", at = @At("HEAD"), cancellable = true, remap = false)
    private static void cgctactical$onExplosionStart(Level level, Explosion explosion, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(ForgeEventFactory.onExplosionStart(level, explosion));
    }
}
