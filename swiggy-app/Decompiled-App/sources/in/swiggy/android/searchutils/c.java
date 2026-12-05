package in.swiggy.android.searchutils;

import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.searchutils.analytics.f;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f64237a;
    public static boolean b;

    public static String a(String str, boolean z) {
        str.getClass();
        return b(str, "imageFlag", String.valueOf(z));
    }

    public static String b(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(str2, str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            return str;
        }
    }

    public static String c(int i2, String str, String str2) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put(str2, i2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            return str;
        }
    }

    public static String d(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        return b(str, str2, str3);
    }

    public static String e(String str, String str2) {
        str.getClass();
        str2.getClass();
        return b(str, "clickTilePosition", str2);
    }

    public static String f(String str, String str2) {
        str.getClass();
        return b(str, "Source", str2);
    }

    public static String g(f fVar, String str) {
        Map.Entry entry;
        String strD = null;
        if (str == null || str.length() == 0) {
            try {
                r rVar = t.f32023a;
                if (fVar != null) {
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        strD = rVar2.d(f.Companion.serializer(), fVar);
                    } catch (Throwable th) {
                        w.l(t.class.getSimpleName(), new Exception("Something wrong while encoding : " + th.getMessage()));
                    }
                }
                return strD == null ? "" : strD;
            } catch (Exception e2) {
                w.l("SearchUtils", e2);
                if (str == null) {
                    str = "";
                }
                return str;
            }
        }
        Iterator it = fVar != null ? p0.g(new Pair("storeId", fVar.f64234a), new Pair("layoutId", fVar.b)).entrySet().iterator() : null;
        while (true) {
            if (!Intrinsics.e(it != null ? Boolean.valueOf(it.hasNext()) : null, Boolean.TRUE)) {
                return str;
            }
            if (it != null && (entry = (Map.Entry) it.next()) != null) {
                str = m(str, (String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static String h(String str, String str2) {
        str.getClass();
        return str.concat(StringsKt.K(str, "?", false) ? "&" : "?").concat(str2);
    }

    public static String i(String str, String str2) {
        str2.getClass();
        return StringsKt.K(str, "contextualSearch", false) ? h(str, "placeholder=".concat(str2)) : str;
    }

    public static String j(String str) {
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            if (StringsKt.K(string, "unorderableScreen", false)) {
                return string;
            }
            jSONObject.put("unorderableScreen", "0");
            String string2 = JSONObjectInstrumentation.toString(jSONObject);
            string2.getClass();
            return string2;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            return str;
        }
    }

    public static String k(f fVar, Object obj) {
        String strC;
        String strD = null;
        if (obj != null) {
            try {
                strC = m.t().c(obj);
            } catch (Exception e2) {
                w.l("SearchUtils", e2);
                strC = "";
            }
        } else {
            strC = null;
        }
        try {
            r rVar = t.f32023a;
            if (fVar != null) {
                try {
                    r rVar2 = t.f32023a;
                    rVar2.getClass();
                    strD = rVar2.d(f.Companion.serializer(), fVar);
                } catch (Throwable th) {
                    w.l(t.class.getSimpleName(), new Exception("Something wrong while encoding : " + th.getMessage()));
                }
            }
            if (fVar != null && strC != null) {
                return g(fVar, strC);
            }
            if (fVar != null) {
                return strD == null ? "" : strD;
            }
            return strC == null ? "" : strC;
        } catch (Exception e3) {
            w.l("SearchUtils", e3);
            return strC == null ? "" : strC;
        }
    }

    public static boolean l(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return j.O(iFeatureFlags.getValue("android_enable_pre_search_removal"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && j.O(iFeatureFlags.getValue("search_presearch_updated"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static String m(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.remove(str2);
            jSONObject.put(str2, str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            return str;
        }
    }
}
