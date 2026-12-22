package dev.xcolorful.cgctactical.core.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class HarmfulEffect extends MobEffect {
    public HarmfulEffect(int color) {
        super(MobEffectCategory.HARMFUL, color);
    }
}
