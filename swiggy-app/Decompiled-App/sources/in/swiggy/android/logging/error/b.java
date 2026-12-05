package in.swiggy.android.logging.error;

import in.swiggy.android.network.interceptors.v;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static String a(String str, String str2, String str3, String str4, HashMap map) {
        JSONObject jSONObjectPutOpt = new JSONObject().putOpt("error-title", str).putOpt("error-description", str2).putOpt("error-type", str3).putOpt("referrer", str4);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObjectPutOpt.putOpt((String) entry.getKey(), entry.getValue());
            }
        }
        jSONObjectPutOpt.getClass();
        return v.q(jSONObjectPutOpt);
    }

    public static final void b(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, String str4, a aVar2, HashMap map) {
        String str5;
        aVar.getClass();
        if (aVar2 == null || (str5 = aVar2.f55572a) == null) {
            str5 = "-";
        }
        if (str3 == null) {
            str3 = "-";
        }
        aVar.d(aVar.s(str5, "click-error-cta", str3, 9999, a(str, str2, str4, aVar2 != null ? aVar2.b : null, null), map));
    }

    public static final void c(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, String str4, a aVar2, HashMap map) {
        String str5;
        aVar.getClass();
        if (aVar2 == null || (str5 = aVar2.f55572a) == null) {
            str5 = "-";
        }
        if (str3 == null) {
            str3 = "-";
        }
        aVar.a(aVar.s(str5, "impression-error-cta", str3, 9999, a(str, str2, str4, aVar2 != null ? aVar2.b : null, null), map));
    }

    public static void e(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3, a aVar2, HashMap map, HashMap map2, int i2) {
        String str4;
        String str5;
        if ((i2 & 32) != 0) {
            map = null;
        }
        if ((i2 & 64) != 0) {
            map2 = null;
        }
        aVar.getClass();
        String str6 = "-";
        if (aVar2 == null || (str4 = aVar2.f55572a) == null) {
            str4 = "-";
        }
        if (aVar2 != null && (str5 = aVar2.f55573c) != null) {
            str6 = str5;
        }
        aVar.a(aVar.s(str4, "impression-error-card", str6, 9999, a(str, str2, str3, aVar2 != null ? aVar2.b : null, map2), map));
    }
}
