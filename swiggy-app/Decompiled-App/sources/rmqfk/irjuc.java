package rmqfk;

import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public abstract class irjuc implements jmjou.rmqfk {
    public static final String TAG = "AbstractJson";

    public static <T extends jmjou.rmqfk> T fromJsonString(String str, jmjou.jmjou jmjouVar, Class<T> cls) {
        if (jmjouVar == null) {
            krrvc.rcibs.cqqlq(TAG, "{objectFactory} is null or empty");
            return null;
        }
        if (str == null || str.length() == 0) {
            krrvc.rcibs.cqqlq(TAG, "{jsonString} is null or empty");
            return null;
        }
        try {
            jmjou.jmjou.chmha chmhaVar = (jmjou.jmjou.chmha) jmjouVar.irjuc(jmjou.jmjou.chmha.class);
            chmhaVar.put(TAG, new JSONObject(str));
            return (T) jmjouVar.irjuc(cls, chmhaVar);
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq(TAG, l.q("JSONException with msg = {", e2.getMessage(), "} for the key {", str, "}"));
            return (T) jmjouVar.irjuc(cls);
        }
    }

    public static <T> T get(JSONArray jSONArray, int i2) {
        try {
            return (T) jSONArray.get(i2);
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq(TAG, a.j(i2, "JSONException with msg = {", e2.getMessage(), "} for the key {", "}"));
            return null;
        }
    }

    public static <T> T getOrNull(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return (T) jSONObject.get(str);
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq(TAG, l.q("JSONException with msg = {", e2.getMessage(), "} for the key {", str, "}"));
            return null;
        }
    }

    public static <T> void put(JSONObject jSONObject, jmjou.jmjou jmjouVar, String str, T t) {
        if (krrvc.oohtx.irjuc(jSONObject, TAG, "jsonObject")) {
            jmjouVar.cqqlq().irjuc(TAG, "json object should not be null");
        }
        try {
            jSONObject.put(str, t);
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq(TAG, l.q("JSONException with msg = {", e2.getMessage(), "} for the key {", str, "}"));
        }
    }

    public abstract JSONObject getJsonObject();

    public abstract jmjou.jmjou getObjectFactory();

    public boolean has(@NonNull String str) {
        return getJsonObject().has(str);
    }

    @Override // jmjou.rmqfk
    public void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
    }

    @Override // jmjou.rmqfk
    public boolean isCachingAllowed() {
        return false;
    }

    public String toJsonString() {
        if (krrvc.oohtx.irjuc(getJsonObject(), TAG, "jsonObject")) {
            getObjectFactory().cqqlq().irjuc(TAG, "json object should not be null");
        }
        JSONObject jsonObject = getJsonObject();
        return jsonObject == null ? jsonObject.toString() : JSONObjectInstrumentation.toString(jsonObject);
    }

    public <T> T get(String str) {
        return (T) get(getJsonObject(), str);
    }

    public static <T> T get(JSONObject jSONObject, String str) {
        try {
            return (T) jSONObject.get(str);
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq(TAG, l.q("JSONException with msg = {", e2.getMessage(), "} for the key {", str, "}"));
            return null;
        }
    }

    public <T> void put(String str, T t) {
        put(getJsonObject(), getObjectFactory(), str, t);
    }
}
