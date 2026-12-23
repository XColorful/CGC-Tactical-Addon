package dev.xcolorful.cgctactical.neoforge.mixin.throwable.explode;

import dev.xcolorful.cgctactical.core.throwable.projectile.impact.explode.CustomExplosion;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.event.EventHooks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CustomExplosion.class)
public abstract class CustomExplosionMixin {

    @Inject(method = "onExplosionDetonate", at = @At("HEAD"), remap = false)
    private static void cgctactical$onExplosionDetonate(ServerLevel level, CustomExplosion explosion, List<Entity> list, List<BlockPos> blocks, CallbackInfo ci) {
        EventHooks.onExplosionDetonate(level, explosion, list, blocks);
    }
}
