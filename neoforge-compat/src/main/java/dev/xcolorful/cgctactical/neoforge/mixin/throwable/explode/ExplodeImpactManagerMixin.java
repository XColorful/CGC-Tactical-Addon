package dev.xcolorful.cgctactical.neoforge.mixin.throwable.explode;

import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.CustomExplosion;
import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.ExplodeImpactManager;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.event.EventHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ExplodeImpactManager.class)
public abstract class ExplodeImpactManagerMixin {

    @Inject(method = "onExplosionStart", at = @At("HEAD"), cancellable = true, remap = false)
    private static void cgctactical$onExplosionStart(ServerLevel serverLevel, CustomExplosion explosion, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(EventHooks.onExplosionStart(serverLevel, explosion));
    }
}
