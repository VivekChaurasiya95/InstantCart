package krrvc;

import defpackage.w;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class auttf {
    public static JSONObject irjuc(JSONObject jSONObject, String str, boolean z, boolean z2) throws JSONException {
        if (z) {
            return jSONObject.getJSONObject(str);
        }
        if (z2 && jSONObject.isNull(str)) {
            Locale locale = Locale.US;
            throw new JSONException(w.D("Value is null for key ", str, " when key is specified as not null"));
        }
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getJSONObject(str);
    }

    public static JSONArray irjuc(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getJSONArray(str);
    }

    public static boolean irjuc(JSONObject jSONObject) throws JSONException {
        if (jSONObject.isNull("enabled")) {
            return false;
        }
        return jSONObject.getBoolean("enabled");
    }
}
