package in.swiggy.android.dodigitalmenu.analytics;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import in.swiggy.android.ondevicellm.food.g;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static String a(String str, String str2, CurationAnalyticsSurface curationAnalyticsSurface, Integer num, g gVar, Boolean bool, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            gVar = null;
        }
        if ((i2 & 32) != 0) {
            bool = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        curationAnalyticsSurface.getClass();
        JsonObject jsonObjectB = b(str2);
        Set<Map.Entry<String, JsonElement>> setEntrySet = b(str).entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getClass();
            jsonObjectB.add((String) entry.getKey(), (JsonElement) entry.getValue());
        }
        jsonObjectB.addProperty("source_section", "dm_curated_for_you");
        jsonObjectB.addProperty("section_id", "dm_curated_for_you");
        jsonObjectB.addProperty("analytics_surface", curationAnalyticsSurface.getValue());
        if (num != null) {
            jsonObjectB.addProperty("curation_rank", Integer.valueOf(num.intValue() + 1));
        }
        if (bool != null) {
            jsonObjectB.addProperty("feedback_helpful", bool);
        }
        if (gVar != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("order_count", Integer.valueOf(gVar.b));
            JsonArray jsonArray = new JsonArray();
            Iterator it2 = gVar.f61139d.iterator();
            while (it2.hasNext()) {
                jsonArray.add((String) it2.next());
            }
            jsonObject.add("top_cuisines", jsonArray);
            Float f2 = gVar.f61140e;
            if (f2 != null) {
                jsonObject.addProperty("veg_ratio", Float.valueOf(f2.floatValue()));
            }
            String str3 = gVar.f61141f;
            if (str3 != null) {
                jsonObject.addProperty("price_band", str3);
            }
            String str4 = gVar.f61142g;
            if (str4 != null) {
                jsonObject.addProperty("spice_affinity", str4);
            }
            String lowerCase = gVar.f61144i.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            jsonObject.addProperty("profile_source", lowerCase);
            jsonObject.addProperty("profile_age_days", Long.valueOf(Math.max(0L, jCurrentTimeMillis - gVar.f61137a) / 86400000));
            jsonObjectB.add("taste_profile", jsonObject);
        }
        String string = jsonObjectB.toString();
        string.getClass();
        return string;
    }

    public static JsonObject b(String str) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            return new JsonObject();
        }
        try {
            k kVar = Result.b;
            failure = JsonParser.parseString(str).getAsJsonObject().deepCopy();
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = new JsonObject();
        }
        return (JsonObject) failure;
    }
}
