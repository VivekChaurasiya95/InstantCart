package in.swiggy.android.searchresultskit.interfaces;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    void C(String str);

    String H1();

    default String K2() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (H1() != null) {
            jSONObject.put("grid", H1());
        }
        if (i2() != null) {
            jSONObject.put("queryUniqueId", i2());
        }
        if (Q() != null) {
            jSONObject.put("query", Q());
        }
        if (L0() != null) {
            jSONObject.put("pageType", L0());
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    String L0();

    String Q();

    String i2();

    void o1(String str);
}
