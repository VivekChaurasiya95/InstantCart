package in.swiggy.android.apputils.usecase;

import android.net.Uri;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f30405a;

    public a(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        this.f30405a = aVar;
    }

    public static String a(String str, String str2, boolean z, String str3, String str4, String str5, Boolean bool, boolean z2) {
        Uri uri = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        Iterator<T> it = queryParameterNames.iterator();
        while (true) {
            String str6 = "";
            if (!it.hasNext()) {
                break;
            }
            String str7 = (String) it.next();
            String queryParameter = uri.getQueryParameter(str7);
            if (queryParameter != null) {
                str6 = queryParameter;
            }
            linkedHashMap.put(str7, str6);
        }
        if (uri.getQueryParameterNames().contains(CollectionLinkProcessor.QUERY_PARAM_REST_ID) && !z) {
            str2 = uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
        if (!linkedHashMap.containsKey("parent_id")) {
            if (str3 == null || str3.length() == 0) {
                if (str4 == null) {
                    str4 = "";
                }
            }
        }
        if (!linkedHashMap.containsKey("serviceability")) {
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put("serviceability", str5);
        }
        linkedHashMap.put("availability", Intrinsics.e(bool, Boolean.TRUE) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (!linkedHashMap.containsKey("is_external_link")) {
            linkedHashMap.put("is_external_link", String.valueOf(g0.e(str)));
        }
        linkedHashMap.put("enable_skip_page_skeleton", String.valueOf(z2));
        List listJ = a0.j("rest_id", "restId", "brand_id", "brandId");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!listJ.contains((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMap);
        strC.getClass();
        return strC;
    }

    public final void b(String str, String str2, String str3, String str4, String str5) {
        String queryParameter;
        str.getClass();
        str2.getClass();
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameterNames().contains("collection_id")) {
            queryParameter = uri.getQueryParameter("collection_id");
        } else if (uri.getQueryParameterNames().contains("collectionId")) {
            queryParameter = uri.getQueryParameter("collectionId");
        } else if (uri.getQueryParameterNames().contains("storeId")) {
            queryParameter = uri.getQueryParameter("storeId");
        } else {
            queryParameter = uri.getQueryParameterNames().contains("layoutId") ? uri.getQueryParameter("layoutId") : null;
        }
        String str6 = queryParameter == null ? "" : queryParameter;
        Uri uri2 = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str7 : queryParameterNames) {
            String queryParameter2 = uri2.getQueryParameter(str7);
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            linkedHashMap.put(str7, queryParameter2);
        }
        if (!linkedHashMap.containsKey("is_external_link")) {
            linkedHashMap.put("is_external_link", String.valueOf(g0.e(str)));
        }
        if (str3 != null && str3.length() != 0) {
            linkedHashMap.put("serviceabilityStatus", str3);
        }
        if (str4 != null && str4.length() != 0) {
            linkedHashMap.put("serviceabilityType", str4);
        }
        if (str5 != null && str5.length() != 0) {
            linkedHashMap.put("sla", str5);
        }
        List listJ = a0.j("screen_type", "layout_type", "tags", "hasHeaderConfig", "subPage", "excludeTab", "customerPage", "launch_discovery_wrapper_fragment", "activity_controlled_bottom_bar", "has_its_own_bottom_bar");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!listJ.contains((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMap2);
        strC.getClass();
        this.f30405a.a(this.f30405a.q(str2, "deeplink_analytics", str6, "", strC));
    }

    public final void c(String str, ArrayList arrayList, HashMap map, String str2, Boolean bool, String str3) {
        Object obj;
        Object obj2 = null;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            obj = null;
            while (it.hasNext()) {
                HashMap map2 = (HashMap) it.next();
                if (map2.containsKey("screenName")) {
                    obj = map2.get("screenName");
                }
            }
        } else {
            obj = null;
        }
        JSONObject jSONObject = (str3 == null || str3.length() == 0) ? null : new JSONObject(str3);
        String strOptString = (jSONObject == null || !jSONObject.has("itemId")) ? "" : jSONObject.optString("itemId");
        String str4 = (String) obj;
        if (str4 == null) {
            str4 = "-";
        }
        if (strOptString == null) {
            strOptString = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject2 = (str3 == null || str3.length() == 0) ? null : new JSONObject(str3);
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            for (String str5 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str5);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(str5, queryParameter);
            }
        }
        if (jSONObject2 != null && jSONObject2.has("itemId")) {
            String strOptString2 = jSONObject2.optString("itemId");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            linkedHashMap.put("skuID", strOptString2);
        }
        if (str2 != null) {
            linkedHashMap.put("productId", str2);
        }
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                HashMap map3 = (HashMap) it2.next();
                if (map3.containsKey("sla")) {
                    obj2 = map3.get("sla");
                }
            }
        }
        CharSequence charSequence = (CharSequence) obj2;
        if (charSequence != null && charSequence.length() != 0) {
            String str6 = (String) obj2;
            if (str6 == null) {
                str6 = "";
            }
            linkedHashMap.put("sla", str6);
        }
        String str7 = (map == null || !map.containsKey("storeId")) ? "" : (String) map.get("storeId");
        if (!linkedHashMap.containsKey("storeId") && str7 != null && str7.length() != 0) {
            linkedHashMap.put("storeId", str7);
        }
        linkedHashMap.put("availability", String.valueOf(Intrinsics.e(bool, Boolean.TRUE)));
        if (!linkedHashMap.containsKey("is_external_link")) {
            linkedHashMap.put("is_external_link", String.valueOf(g0.e(str != null ? str : "")));
        }
        List listJ = a0.j("screen_type", "layout_type", "activity_controlled_bottom_bar", "has_its_own_bottom_bar");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!listJ.contains((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMap2);
        strC.getClass();
        this.f30405a.a(this.f30405a.q(str4, "deeplink_analytics", strOptString, "", strC));
    }

    public final void d(String str, String str2, String str3) {
        str3.getClass();
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameterNames().contains("collection_id")) {
            str2 = uri.getQueryParameter("collection_id");
        }
        String str4 = str2 == null ? "" : str2;
        Uri uri2 = Uri.parse(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri2.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str5 : queryParameterNames) {
            String queryParameter = uri2.getQueryParameter(str5);
            if (queryParameter == null) {
                queryParameter = "";
            }
            linkedHashMap.put(str5, queryParameter);
        }
        if (!linkedHashMap.containsKey("collection_id") && str2 != null && str2.length() != 0) {
            linkedHashMap.put("collection_id", str2.toString());
        }
        if (!linkedHashMap.containsKey("is_external_link")) {
            linkedHashMap.put("is_external_link", String.valueOf(g0.e(str)));
        }
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMap);
        strC.getClass();
        this.f30405a.a(this.f30405a.q(str3, "deeplink_analytics", str4, "", strC));
    }

    public final void e(String str, boolean z, String str2, String str3, String str4, String str5, String str6, Boolean bool, boolean z2) {
        str3.getClass();
        Uri uri = Uri.parse(str);
        String queryParameter = (!uri.getQueryParameterNames().contains(CollectionLinkProcessor.QUERY_PARAM_REST_ID) || z) ? str2 : uri.getQueryParameter(CollectionLinkProcessor.QUERY_PARAM_REST_ID);
        in.swiggy.android.analytics.gtm.c cVarQ = this.f30405a.q(str3, "deeplink_analytics", queryParameter == null ? "" : queryParameter, "", a(str, queryParameter, z, str4, str5, str6, bool, z2));
        in.swiggy.android.analytics.interfaces.a aVar = this.f30405a;
        aVar.a(cVarQ);
        if (StringsKt.K(str, "meta-brandverse", false)) {
            aVar.a(this.f30405a.q(str3, "realtime_deeplink_instrumentation", queryParameter != null ? queryParameter : "", "", a(str, queryParameter, z, str4, str5, str6, bool, z2)));
        }
    }
}
