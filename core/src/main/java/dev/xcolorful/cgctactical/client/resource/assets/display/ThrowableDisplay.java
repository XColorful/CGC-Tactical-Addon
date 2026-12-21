package dev.xcolorful.cgctactical.client.resource.assets.display;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import dev.xcolorful.cgctactical.core.api.resource.assets.display.ThrowableDisplayTag;
import dev.xcolorful.customgun.client.api.minecraft.model._ItemTransform;
import dev.xcolorful.customgun.client.api.minecraft.model._ItemTransforms;
import dev.xcolorful.customgun.core.util.JsonUtils;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;

public final class ThrowableDisplay extends _AssetsDisplay<ThrowableDisplay> {

    private @Nullable _ItemTransform entityTransform;

    private static final ThrowableDisplay PARSER = new ThrowableDisplay();
    public static ThrowableDisplay fromJson(JsonReader reader) throws IOException {
        return PARSER.fromJsonReader(reader);
    }
    @Override
    protected ThrowableDisplay fromJsonReader(JsonReader reader) throws IOException {
        ThrowableDisplay pojo = new ThrowableDisplay();
        reader.beginObject(); {
            while (reader.hasNext()) {
                String key = reader.nextName();
                switch (key) {
                    case ThrowableDisplayTag.MODEL_LOCATION, ThrowableDisplayTag.MODEL_LOCATION_OLD1 -> pojo.setModelLocation(JsonUtils.readResourceLocation(reader));
                    case ThrowableDisplayTag.TEXTURE_LOCATION, ThrowableDisplayTag.TEXTURE_LOCATION_OLD1 -> pojo.setTextureLocation(JsonUtils.readResourceLocation(reader));
                    case ThrowableDisplayTag.SLOT_TEXTURE_LOCATION, ThrowableDisplayTag.SLOT_TEXTURE_LOCATION_OLD1 -> pojo.setSlotTextureLocation(JsonUtils.readResourceLocation(reader));
                    case ThrowableDisplayTag.ANIMATION_LOCATION, ThrowableDisplayTag.ANIMATION_LOCATION_OLD1 -> pojo.setAnimationLocation(JsonUtils.readResourceLocation(reader));
                    case ThrowableDisplayTag.SCRIPT_LOCATION, ThrowableDisplayTag.SCRIPT_LOCATION_OLD1 -> pojo.setScriptLocation(JsonUtils.readResourceLocation(reader));
                    case ThrowableDisplayTag.ITEM_TRANSFORMS, ThrowableDisplayTag.ITEM_TRANSFORMS_OLD1 -> pojo.setItemTransforms(JsonUtils.read(reader, _ItemTransforms::fromJson));
                    case ThrowableDisplayTag.DISPLAY_OFFSET -> pojo.setDisplayOffset(JsonUtils.readFloatArrayFast(reader, 3));
                    case ThrowableDisplayTag.ENTITY_TRANSFORM -> pojo.entityTransform = JsonUtils.read(reader, _ItemTransform::fromJson);
                    case ThrowableDisplayTag.SOUNDS -> pojo.setSounds(JsonUtils.readString2ObjectMap(reader, JsonUtils::readResourceLocation));
                    default -> this.readCustomKey(reader, key);
                }
            }
        }
        reader.endObject();
        return pojo;
    }
    @Override
    protected boolean readCustomKey(JsonReader reader, String key) throws IOException {
        return super.readCustomKey(reader, key);
    }

    public static void toJson(JsonWriter writer, ThrowableDisplay pojo) throws IOException {
        if (pojo != null) pojo.toJson(writer);
    }
    @Override
    public void toJson(JsonWriter writer) throws IOException {
        writer.beginObject(); {
            JsonUtils.writeResourceLocation(writer, ThrowableDisplayTag.MODEL_LOCATION, this.getModelLocation());
            JsonUtils.writeResourceLocation(writer, ThrowableDisplayTag.TEXTURE_LOCATION, this.getTextureLocation());
            JsonUtils.writeResourceLocation(writer, ThrowableDisplayTag.SLOT_TEXTURE_LOCATION, this.getSlotTextureLocation());
            JsonUtils.writeResourceLocation(writer, ThrowableDisplayTag.ANIMATION_LOCATION, this.getAnimationLocation());
            JsonUtils.writeResourceLocation(writer, ThrowableDisplayTag.SCRIPT_LOCATION, this.getScriptLocation());
            JsonUtils.write(writer, ThrowableDisplayTag.ITEM_TRANSFORMS, this.getItemTransforms(), _ItemTransforms::toJson);
            JsonUtils.writeFloatArray(writer, ThrowableDisplayTag.DISPLAY_OFFSET, this.getDisplayOffset());
            JsonUtils.write(writer, ThrowableDisplayTag.ENTITY_TRANSFORM, this.entityTransform, _ItemTransform::toJson);
            JsonUtils.writeString2ObjectMap(writer, ThrowableDisplayTag.SOUNDS, this.getSounds(), JsonUtils::writeResourceLocationValue);
            writeCustomValue(writer);
        }
        writer.endObject();
    }
    @Override
    protected void writeCustomValue(JsonWriter writer) {
        super.writeCustomValue(writer);
    }

    @Override
    protected void validatePojo() {
        super.validatePojo();
        if (!this.isValid()) return;

        if (this.entityTransform != null) {
            this.entityTransform.validate();
            if (!this.entityTransform.isValid()) {
                this.setValid(false);
                return;
            }
        }

        this.setValid(true);
    }

    @Override
    protected ThrowableDisplay copyTo(final ThrowableDisplay pojo) {
        super.copyTo(pojo);

        @Nullable _ItemTransform entityTransform = null; {
            if (this.entityTransform != null) entityTransform = this.entityTransform.copy();
        } pojo.setEntityTransform(entityTransform);
        return pojo;
    }

    @Override
    public ThrowableDisplay copy() {
        ThrowableDisplay pojo = copyTo(new ThrowableDisplay());
        pojo.setValid(this.isValid());
        return pojo;
    }

    // --------Getter & Setter--------

    public @Nullable _ItemTransform getEntityTransform() {
        return entityTransform;
    }

    public void setEntityTransform(_ItemTransform entityTransform) {
        this.entityTransform = entityTransform;
    }

    // --------Back compatibility--------

    @Override
    public ThrowableDisplay applyBackCompatibility() {
        super.applyBackCompatibility();
        return this;
    }
}
