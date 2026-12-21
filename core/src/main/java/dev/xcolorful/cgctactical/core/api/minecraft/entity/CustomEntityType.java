package dev.xcolorful.cgctactical.core.api.minecraft.entity;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public enum CustomEntityType implements ResourceTag.RegistryTag {
    THROWABLE_PROJECTILE(CustomEntityTypeTag.THROWABLE_PROJECTILE),
    SP_EFFECT_CLOUD(CustomEntityTypeTag.SP_EFFECT_CLOUD);

    public final String typeName;
    public final String registryName;
    public final ResourceLocation registryLocation;

    CustomEntityType(String name) {
        this.typeName = name;
        this.registryName = String.format("%s:%s", CgcTactical.MOD_ID, this.typeName);
        this.registryLocation = CustomGun.getMcRegistry().createResourceLocation(this.registryName);
    }
    @Override public String getTagName() {
        return this.typeName;
    }
    @Override public String getRegistryName() {
        return this.registryName;
    }
    @Override public ResourceLocation getRegistryLocation() {
        return this.registryLocation;
    }

    private static final Map<String, CustomEntityType> ENTITY_TYPES = new HashMap<>();

    static {
        for (CustomEntityType type : values()) {
            ENTITY_TYPES.put(type.typeName, type);
        }
    }

    public static @Nullable CustomEntityType fromString(String name) {
        return name != null ? ENTITY_TYPES.get(name) : null;
    }

    @Override
    public String toString() {
        return this.typeName;
    }
}
