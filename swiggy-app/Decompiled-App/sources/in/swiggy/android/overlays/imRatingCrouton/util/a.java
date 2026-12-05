package in.swiggy.android.overlays.imRatingCrouton.util;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.gtm.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public static c a(String str, in.swiggy.android.analytics.interfaces.a aVar, String str2, String str3, String str4, String str5) {
        aVar.getClass();
        str2.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("bl", "IM"));
        if (str5 != null) {
            linkedHashMapI.put("itemType", str5);
        }
        c cVarS = aVar.s(str2, str, str3 == null ? "-" : str3, 9999, str4 == null ? "-" : str4, linkedHashMapI);
        cVarS.getClass();
        return cVarS;
    }

    public static /* synthetic */ c b(String str, in.swiggy.android.analytics.interfaces.a aVar, String str2, String str3, String str4, String str5, int i2) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        return a(str, aVar, str2, str3, str4, str5);
    }

    public static void c(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        str.getClass();
        aVar.d(b("click-close", aVar, str, null, null, null, 56));
    }

    public static void d(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3) throws JSONException {
        aVar.getClass();
        str.getClass();
        str2.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", str2);
        aVar.d(b("click-product-rating-image", aVar, str, null, JSONObjectInstrumentation.toString(jSONObject), str3, 8));
    }

    public static void e(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, int i2, String str3) throws JSONException {
        aVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", str2);
        aVar.d(a("click-product-rating", aVar, str, String.valueOf(i2), JSONObjectInstrumentation.toString(jSONObject), str3));
    }

    public static void f(in.swiggy.android.analytics.interfaces.a aVar, ArrayList arrayList, ArrayList arrayList2) throws JSONException {
        aVar.getClass();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("productId", bVar.f61414a);
            jSONObject.put("rating", bVar.b);
            jSONArray.put(jSONObject);
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            b bVar2 = (b) it2.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("itemId", bVar2.f61414a);
            jSONObject2.put("rating", bVar2.b);
            jSONArray2.put(jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("productArray", jSONArray);
        jSONObject3.put("deliveryRating", jSONArray2);
        aVar.d(b("click-submit-rating", aVar, "store-rating-instamart", null, JSONObjectInstrumentation.toString(jSONObject3), null, 40));
    }

    public static void g(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3) throws JSONException {
        aVar.getClass();
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("productId", str2);
        aVar.a(b("impression-product-rating", aVar, str, null, JSONObjectInstrumentation.toString(jSONObject), str3, 8));
    }

    public static void i(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        aVar.a(b("impression-rating-crouton", aVar, str, null, null, null, 56));
    }
}
