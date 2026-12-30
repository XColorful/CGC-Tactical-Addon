package dev.xcolorful.cgctactical.core.api.minecraft.texture;

import dev.xcolorful.cgctactical.CgcTactical;
import dev.xcolorful.customgun.CustomGun;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public enum CustomTexture {
    // gui
    FLASH(String.format("%s:%s", CgcTactical.MOD_ID, "textures/gui/flash.png"),
            640, 360),
    ;

    public final ResourceLocation location;
    public final int width;
    public final int height;
    CustomTexture(String location, int width, int height) {
        this.location = CustomGun.getMcRegistry().createResourceLocation(location);
        this.width = width;
        this.height = height;
    }

    public @NotNull ResourceLocation getLocation() {
        return this.location;
    }
    public int getWidth() {
        return this.width;
    }
    public int getHeight() {
        return this.height;
    }
}
