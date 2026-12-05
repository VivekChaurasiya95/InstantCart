package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements JsonDeserializer {
    @Override // com.google.gson.JsonDeserializer
    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        String asString;
        String asString2;
        LottieRepeatMode lottieRepeatModeValueOf;
        String asString3;
        jsonElement.getClass();
        type.getClass();
        jsonDeserializationContext.getClass();
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        String str = "";
        if (asJsonObject.has("assetId") || asJsonObject.has("resource")) {
            JsonElement jsonElement2 = asJsonObject.get("assetId");
            if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                JsonElement jsonElement3 = asJsonObject.get("resource");
                String asString4 = jsonElement3 != null ? jsonElement3.getAsString() : null;
                if (asString4 != null) {
                    str = asString4;
                }
            } else {
                str = asString;
            }
            return new MediaItem.ImageMediaItem(str);
        }
        if (!asJsonObject.has("repeatCount") && !asJsonObject.has("repeatMode")) {
            return new MediaItem.ImageMediaItem("");
        }
        JsonElement jsonElement4 = asJsonObject.get("resource");
        if (jsonElement4 != null && (asString3 = jsonElement4.getAsString()) != null) {
            str = asString3;
        }
        JsonElement jsonElement5 = asJsonObject.get("repeatCount");
        int asInt = jsonElement5 != null ? jsonElement5.getAsInt() : 0;
        JsonElement jsonElement6 = asJsonObject.get("repeatMode");
        if (jsonElement6 == null || (asString2 = jsonElement6.getAsString()) == null) {
            asString2 = "LOTTIE_REPEAT_MODE_INVALID";
        }
        try {
            lottieRepeatModeValueOf = LottieRepeatMode.valueOf(asString2);
        } catch (IllegalArgumentException unused) {
            lottieRepeatModeValueOf = LottieRepeatMode.LOTTIE_REPEAT_MODE_INVALID;
        }
        return new MediaItem.LottieMediaItem(str, asInt, lottieRepeatModeValueOf);
    }
}
