package dev.xcolorful.cgctactical.client.resource.assets.display;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import dev.xcolorful.cgctactical.core.api.resource.assets.display.ConsumableDisplayTag;
import dev.xcolorful.customgun.client.api.minecraft.model._ItemTransforms;
import dev.xcolorful.customgun.core.util.JsonUtils;

import java.io.IOException;

public final class ConsumableDisplay extends _AssetsDisplay<ConsumableDisplay> {

    private static final ConsumableDisplay PARSER = new ConsumableDisplay();
    public static ConsumableDisplay fromJson(JsonReader reader) throws IOException {
        return PARSER.fromJsonReader(reader);
    }
    @Override
    protected ConsumableDisplay fromJsonReader(JsonReader reader) throws IOException {
        ConsumableDisplay pojo = new ConsumableDisplay();
        reader.beginObject(); {
            while (reader.hasNext()) {
                String key = reader.nextName();
                switch (key) {
                    case ConsumableDisplayTag.MODEL_LOCATION, ConsumableDisplayTag.MODEL_LOCATION_OLD1 -> pojo.setModelLocation(JsonUtils.readResourceLocation(reader));
                    case ConsumableDisplayTag.TEXTURE_LOCATION, ConsumableDisplayTag.TEXTURE_LOCATION_OLD1 -> pojo.setTextureLocation(JsonUtils.readResourceLocation(reader));
                    case ConsumableDisplayTag.SLOT_TEXTURE_LOCATION, ConsumableDisplayTag.SLOT_TEXTURE_LOCATION_OLD1 -> pojo.setSlotTextureLocation(JsonUtils.readResourceLocation(reader));
                    case ConsumableDisplayTag.ANIMATION_LOCATION, ConsumableDisplayTag.ANIMATION_LOCATION_OLD1 -> pojo.setAnimationLocation(JsonUtils.readResourceLocation(reader));
                    case ConsumableDisplayTag.SCRIPT_LOCATION, ConsumableDisplayTag.SCRIPT_LOCATION_OLD1 -> pojo.setScriptLocation(JsonUtils.readResourceLocation(reader));
                    case ConsumableDisplayTag.ITEM_TRANSFORMS, ConsumableDisplayTag.ITEM_TRANSFORMS_OLD1 -> pojo.setItemTransforms(JsonUtils.read(reader, _ItemTransforms::fromJson));
                    case ConsumableDisplayTag.DISPLAY_OFFSET -> pojo.setDisplayOffset(JsonUtils.readFloatArrayFast(reader, 3));
                    case ConsumableDisplayTag.SOUNDS -> pojo.setSounds(JsonUtils.readString2ObjectMap(reader, JsonUtils::readResourceLocation));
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

    public static void toJson(JsonWriter writer, ConsumableDisplay pojo) throws IOException {
        if (pojo != null) pojo.toJson(writer);
    }
    @Override
    public void toJson(JsonWriter writer) throws IOException {
        writer.beginObject(); {
            JsonUtils.writeResourceLocation(writer, ConsumableDisplayTag.MODEL_LOCATION, this.getModelLocation());
            JsonUtils.writeResourceLocation(writer, ConsumableDisplayTag.TEXTURE_LOCATION, this.getTextureLocation());
            JsonUtils.writeResourceLocation(writer, ConsumableDisplayTag.SLOT_TEXTURE_LOCATION, this.getSlotTextureLocation());
            JsonUtils.writeResourceLocation(writer, ConsumableDisplayTag.ANIMATION_LOCATION, this.getAnimationLocation());
            JsonUtils.writeResourceLocation(writer, ConsumableDisplayTag.SCRIPT_LOCATION, this.getScriptLocation());
            JsonUtils.write(writer, ConsumableDisplayTag.ITEM_TRANSFORMS, this.getItemTransforms(), _ItemTransforms::toJson);
            JsonUtils.writeFloatArray(writer, ConsumableDisplayTag.DISPLAY_OFFSET, this.getDisplayOffset());
            JsonUtils.writeString2ObjectMap(writer, ConsumableDisplayTag.SOUNDS, this.getSounds(), JsonUtils::writeResourceLocationValue);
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

        this.setValid(true);
    }

    @Override
    public ConsumableDisplay copy() {
        ConsumableDisplay pojo = copyTo(new ConsumableDisplay());
        pojo.setValid(this.isValid());
        return pojo;
    }

    // --------Back compatibility--------

    @Override
    public ConsumableDisplay applyBackCompatibility() {
        super.applyBackCompatibility();
        return this;
    }
}
