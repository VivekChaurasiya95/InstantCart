package in.swiggy.android.dodigitalmenu.curation;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public static h a(String str) {
        Object failure;
        if (StringsKt.T(str)) {
            return new h();
        }
        try {
            kotlin.k kVar = Result.b;
            JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("enabled");
            boolean asBoolean = jsonElement != null ? jsonElement.getAsBoolean() : false;
            JsonElement jsonElement2 = asJsonObject.get("header_asset");
            String asString = jsonElement2 != null ? jsonElement2.getAsString() : null;
            String str2 = "";
            if (asString == null) {
                asString = "";
            }
            JsonElement jsonElement3 = asJsonObject.get("ai_disclaimer");
            String asString2 = jsonElement3 != null ? jsonElement3.getAsString() : null;
            if (asString2 == null) {
                asString2 = "";
            }
            JsonElement jsonElement4 = asJsonObject.get("ai_info_message");
            String asString3 = jsonElement4 != null ? jsonElement4.getAsString() : null;
            if (asString3 != null) {
                str2 = asString3;
            }
            JsonElement jsonElement5 = asJsonObject.get("max_suggestions");
            failure = new h(asString, asString2, kotlin.ranges.r.d(jsonElement5 != null ? jsonElement5.getAsInt() : 8, 1, 15), str2, asBoolean);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object hVar = new h();
        if (failure instanceof Result.Failure) {
            failure = hVar;
        }
        return (h) failure;
    }
}
