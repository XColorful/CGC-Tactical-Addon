package dev.xcolorful.cgctactical.client.resource.assets.display;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import dev.xcolorful.cgctactical.core.api.resource.assets.display.SoundName;
import dev.xcolorful.cgctactical.core.api.resource.assets.display.SoundNameTag;
import dev.xcolorful.customgun.CustomGun;
import dev.xcolorful.customgun.client.api.minecraft.model._ItemTransforms;
import dev.xcolorful.customgun.client.api.resource.assets.AssetsFolderType;
import dev.xcolorful.customgun.core.api.minecraft.IMcRegistry;
import dev.xcolorful.customgun.core.api.resource.FileExtensionType;
import dev.xcolorful.customgun.core.api.resource.ResourceTag;
import dev.xcolorful.customgun.core.resource.ResourcePojo;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class _AssetsDisplay<T extends _AssetsDisplay<T>> extends ResourcePojo<T> {

    private @Nullable ResourceLocation modelLocation;
    private @Nullable _ItemTransforms itemTransforms;
    private @Nullable ResourceLocation textureLocation;
    private @Nullable ResourceLocation slotTextureLocation;

    private @Nullable ResourceLocation animationLocation;
    private @Nullable ResourceLocation scriptLocation;

    private float[] displayOffset;
    private Map<String, ResourceLocation> sounds;
    private Object thirdPersonAnimation; // TODO

    @Override
    protected void validatePojo() {
        if (ENABLE_BACK_COMPATIBILITY) this.applyBackCompatibility();

        boolean n1 = (this.modelLocation == null | this.animationLocation == null | this.scriptLocation == null | this.textureLocation == null);
        boolean n2 = (this.displayOffset == null | this.sounds == null);
        if (n1 | n2) {
            this.setValid(false);
            return;
        }

        if (this.itemTransforms != null) {
            this.itemTransforms.validate();
            if (!this.itemTransforms.isValid()) {
                this.setValid(false);
                return;
            }
        }

        this.setValid(true);
    }

    @Override
    protected T copyTo(final T pojo) {
        pojo.setModelLocation(this.modelLocation);
        @Nullable _ItemTransforms itemTransforms = null; {
            if (this.itemTransforms != null) itemTransforms = this.itemTransforms.copy();
        } pojo.setItemTransforms(itemTransforms);
        pojo.setTextureLocation(this.textureLocation);
        pojo.setSlotTextureLocation(this.slotTextureLocation);

        pojo.setAnimationLocation(this.animationLocation);
        pojo.setScriptLocation(this.scriptLocation);

        float[] displayOffset; {
            displayOffset = this.displayOffset != null ? this.displayOffset.clone() : null;
        } pojo.setDisplayOffset(displayOffset);
        Map<String, ResourceLocation> sounds = new HashMap<>(); {
            for (var entry : this.sounds.entrySet()) {
                sounds.put(entry.getKey(), entry.getValue());
            }
        } pojo.setSounds(sounds);
        return pojo;
    }

    // --------Getter & Setter--------

    @Override
    protected boolean readCustomKey(JsonReader reader, String key) throws IOException {
        return super.readCustomKey(reader, key);
    }
    @Override
    protected void writeCustomValue(JsonWriter writer) {
        super.writeCustomValue(writer);
    }

    public final @Nullable ResourceLocation getModelLocation() {
        return modelLocation;
    }
    public final @Nullable _ItemTransforms getItemTransforms() {
        return itemTransforms;
    }
    public final @Nullable ResourceLocation getTextureLocation() {
        return textureLocation;
    }
    public final @Nullable ResourceLocation getSlotTextureLocation() {
        return slotTextureLocation;
    }
    public final @Nullable ResourceLocation getAnimationLocation() {
        return animationLocation;
    }
    public final @Nullable ResourceLocation getScriptLocation() {
        return scriptLocation;
    }
    public final float[] getDisplayOffset() {
        return displayOffset;
    }
    public final Map<String, ResourceLocation> getSounds() {
        return sounds;
    }
    public final @Nullable Object getThirdPersonAnimation() {
        return thirdPersonAnimation;
    }

    public final void setModelLocation(ResourceLocation modelLocation) {
        this.modelLocation = modelLocation;
    }
    public final void setItemTransforms(_ItemTransforms itemTransforms) {
        this.itemTransforms = itemTransforms;
    }
    public final void setTextureLocation(ResourceLocation textureLocation) {
        this.textureLocation = textureLocation;
    }
    public final void setSlotTextureLocation(ResourceLocation slotTextureLocation) {
        this.slotTextureLocation = slotTextureLocation;
    }
    public final void setAnimationLocation(ResourceLocation animationLocation) {
        this.animationLocation = animationLocation;
    }
    public final void setScriptLocation(ResourceLocation scriptLocation) {
        this.scriptLocation = scriptLocation;
    }
    public final void setDisplayOffset(float[] displayOffset) {
        this.displayOffset = displayOffset;
    }
    public final void setSounds(Map<String, ResourceLocation> sounds) {
        this.sounds = sounds;
    }

    // --------Back Compatibility--------

    @SuppressWarnings("unchecked")
    @Override
    public T applyBackCompatibility() {
        this.textureLocation = applyTextureLocationBackCompatibility(this.textureLocation);
        this.slotTextureLocation = applyTextureLocationBackCompatibility(this.slotTextureLocation);
        this.slotTextureLocation = this.slotTextureLocation == null ? ResourceTag.NULL_LOCATION : this.slotTextureLocation;

        this.displayOffset = this.displayOffset == null ? new float[]{0f, 0f, 0f} : this.displayOffset;
        if (this.sounds == null) {
            this.sounds = new HashMap<>();
        } else if (!this.sounds.isEmpty()) {
            // 非空时尝试填补新键名
            List<String> sounds = new ArrayList<>(); // 每次插入新sound
            List<ResourceLocation> soundLocations = new ArrayList<>(); // 每次插入旧soundLocation
            for (var entry : this.sounds.entrySet()) {
                // 收集旧名
                String soundOld = entry.getKey();
                @Nullable String sound = SoundName.fromOldName(soundOld);
                if (sound != null) {
                    sounds.add(sound);
                    soundLocations.add(entry.getValue());
                }
            }
            for (int i = 0; i < soundLocations.size(); i++) {
                // 写新名
                this.sounds.putIfAbsent(sounds.get(i), soundLocations.get(i));
            }
        }
        return (T) this;
    }

    private static final IMcRegistry mcRegistry = CustomGun.getMcRegistry();
    private static final String textureLocationPrefix = AssetsFolderType.TEXTURES.getFolderPathPrefix();
    private static final String textureLocationSuffix = FileExtensionType.PNG.getExtensionNameWithDot();
    public static @Nullable ResourceLocation applyTextureLocationBackCompatibility(@Nullable ResourceLocation textureLocation) {
        if (textureLocation == null) return null;

        String rlPath = textureLocation.getPath();

        if (!rlPath.startsWith(textureLocationPrefix)) {
            rlPath = textureLocationPrefix + rlPath;
            if (!rlPath.endsWith(textureLocationSuffix)) {
                rlPath = rlPath + textureLocationSuffix;
            }
            return mcRegistry.createResourceLocation(textureLocation.getNamespace() + ":" + rlPath);
        } else {
            // 如果美术知道要加前缀，就不检查 (可自定其他后缀?)
        }

        return textureLocation;
    }
}
