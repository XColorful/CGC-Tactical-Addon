package dev.xcolorful.cgctactical.core.init.registry;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.api.init.registry.IRegistrar;
import dev.xcolorful.customgun.core.api.init.registry.IRegistryObject;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final IRegistrar<SoundEvent> SOUNDS = CustomGun.getRegistrarFactory().createSounds(CgcTactical.MOD_ID);

    /**
     * TODO 暂时跟CGC一样直接裸字符串硬编码
     */
    public static final IRegistryObject<SoundEvent> GRENADE_BOUNCE = SOUNDS.register("grenade_bounce", () ->
            SoundEvent.createVariableRangeEvent(CustomGun.getMcRegistry().createResourceLocation(String.format("%s:%s", CgcTactical.MOD_ID, "entity.grenade.bounce"))));
    public static final IRegistryObject<SoundEvent> DEAFENED_RING = SOUNDS.register("player_ring", () ->
            SoundEvent.createVariableRangeEvent(CustomGun.getMcRegistry().createResourceLocation(String.format("%s:%s", CgcTactical.MOD_ID, "player.ring"))));
}
