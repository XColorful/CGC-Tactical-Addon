package dev.xcolorful.cgctactical.core.init.registry;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.cgctactical.core.effect.HarmfulEffect;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.api.init.registry.IRegistrar;
import dev.xcolorful.customgun.core.api.init.registry.IRegistryObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public class ModEffects {
    public static final IRegistrar<MobEffect> EFFECTS = CustomGun.getRegistrarFactory().create(CgcTactical.MOD_ID, BuiltInRegistries.MOB_EFFECT);

    public static final IRegistryObject<HarmfulEffect> BLIND = EFFECTS.register("blinded", () -> new HarmfulEffect(0xffffff));
    public static final IRegistryObject<HarmfulEffect> DEAFENED = EFFECTS.register("deafened", () -> new HarmfulEffect(0xffffff));
}
