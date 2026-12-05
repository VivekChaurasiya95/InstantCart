package in.swiggy.android.commonapp.search.compose.routing;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.z1;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f31737a = x.U(new String[]{"search", "explore"});
    public static final Set b = x.U(new String[]{"query", "q", "restaurant", FirebaseAnalytics.Param.LOCATION, "dish", "cuisine"});

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f31738c = z0.i(e.f31742a, x.U(new String[]{"query", "randomTrackingId", "submitAction", "metadata", "metaMap", "screenSource", "marketplace", "tabId", "guidedFacets"}));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f31739d = x.U(new String[]{"trackingId", "spellCorrection", "contextual_search_metadata", "categoryName", "sortKey", "facets", "requestedTabId", "type"});

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map f31740e = p0.g(new Pair("marketplaceId", "SWIGGY"), new Pair("businessLineId", "FOOD"));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set f31741f = x.U(new String[]{"show_submit_feedback", "show_submit_feedback_toast", "launchedFromPN", "showIntentLocation", "is_launched_from_new_intent"});

    public static boolean a(String str) {
        String encodedPath;
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                if (uri.isHierarchical() && Intrinsics.e(uri.getScheme(), "swiggy") && CollectionsKt.N(f31737a, uri.getEncodedAuthority()) && uri.getUserInfo() == null && uri.getPort() == -1 && (((encodedPath = uri.getEncodedPath()) == null || encodedPath.length() == 0) && uri.getEncodedFragment() == null)) {
                    String encodedQuery = uri.getEncodedQuery();
                    if (encodedQuery != null) {
                        List<String> listD0 = StringsKt.d0(encodedQuery, new char[]{'&'});
                        if (!(listD0 instanceof Collection) || !listD0.isEmpty()) {
                            for (String str2 : listD0) {
                                int iQ = StringsKt.Q(str2, '=', 0, 6);
                                if (iQ > 0) {
                                    String strSubstring = str2.substring(0, iQ);
                                    Charset charset = StandardCharsets.UTF_8;
                                    String strDecode = URLDecoder.decode(strSubstring, charset.name());
                                    strDecode.getClass();
                                    String strDecode2 = URLDecoder.decode(str2.substring(iQ + 1), charset.name());
                                    strDecode2.getClass();
                                    if (!b.contains(strDecode) || StringsKt.T(strDecode2)) {
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x0081 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x008c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x006a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static boolean b(d dVar, Bundle bundle, int i2) {
        Set<String> set;
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 2) == 0;
        dVar.getClass();
        Set<String> set2 = f31739d;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            set = f31741f;
            if (!(set instanceof Collection)) {
                for (String str : set) {
                    if (z) {
                    }
                    if (z2) {
                    }
                    if (bundle.containsKey(str)) {
                        continue;
                    }
                }
                if (bundle.containsKey("parentData")) {
                }
            }
            while (r6.hasNext()) {
                if (z) {
                }
                if (z2) {
                }
                if (bundle.containsKey(str)) {
                    continue;
                }
            }
            if (bundle.containsKey("parentData")) {
            }
        }
        for (String str2 : set2) {
            if (!bundle.containsKey(str2) || CollectionsKt.N(a0.j(null, ""), bundle.get(str2))) {
            }
        }
        set = f31741f;
        if (!(set instanceof Collection) && set.isEmpty()) {
            return bundle.containsKey("parentData") ? false : false;
        }
        while (r6.hasNext()) {
            if (z || !Intrinsics.e(str, "show_submit_feedback_toast")) {
                if (z2 || !Intrinsics.e(str, "show_submit_feedback")) {
                    if (bundle.containsKey(str) || Intrinsics.e(bundle.get(str), Boolean.FALSE)) {
                    }
                }
            }
        }
        if ((bundle.containsKey("parentData") || bundle.get("parentData") == null) && ((!bundle.containsKey("actions.fulfillment.extra.ACTION_TOKEN") || bundle.get("actions.fulfillment.extra.ACTION_TOKEN") == null) && (!bundle.containsKey("yPosition") || Intrinsics.e(bundle.get("yPosition"), -1)))) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0097, code lost:
    
        if (r6.equals("0") == false) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Bundle bundle, String str) {
        boolean zBooleanValue;
        Uri uri;
        boolean z;
        try {
            boolean z2 = bundle.containsKey("show_submit_feedback");
            if (z2) {
                Object obj = bundle.get("show_submit_feedback");
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                }
                return false;
            }
            zBooleanValue = false;
            if (str != null && (uri = Uri.parse(str)) != null) {
                if (!uri.getQueryParameterNames().contains("show_submit_feedback")) {
                    if (z2 && zBooleanValue) {
                        return false;
                    }
                    return true;
                }
                List<String> queryParameters = uri.getQueryParameters("show_submit_feedback");
                if (queryParameters.size() == 1) {
                    Object objO0 = CollectionsKt.o0(queryParameters);
                    objO0.getClass();
                    String lowerCase = ((String) objO0).toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != 48) {
                        if (iHashCode != 49) {
                            if (iHashCode != 3569038) {
                                if (iHashCode == 97196323 && lowerCase.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                                    z = false;
                                    if ((z2 && !z) || (z2 && zBooleanValue == z)) {
                                        return true;
                                    }
                                }
                            } else if (lowerCase.equals("true")) {
                                z = true;
                                if (z2) {
                                }
                            }
                        } else if (lowerCase.equals("1")) {
                            z = true;
                            if (z2) {
                            }
                        }
                    }
                }
                return false;
            }
            if (z2 && zBooleanValue) {
                return false;
            }
            return true;
        } catch (Exception unused) {
        }
    }

    public static boolean e(String str) {
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            j.V(t.f87459a);
            z1 z1Var = z1.f88597a;
            return Intrinsics.e(aVar.b(str, j.d(z1Var, z1Var)), f31740e);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004d, code lost:
    
        if (r1.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r1.equals("true") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r1.equals("1") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0063, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006b, code lost:
    
        if (r1.equals("0") == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean g(LinkedHashMap linkedHashMap, String str, Bundle bundle) {
        boolean zBooleanValue;
        String lowerCase = null;
        if (bundle.containsKey(str)) {
            Object obj = bundle.get(str);
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            return false;
        }
        zBooleanValue = false;
        String str2 = (String) linkedHashMap.get(str);
        if (str2 != null) {
            lowerCase = str2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (lowerCase == null) {
            boolean z = false;
            if (z == zBooleanValue) {
                return true;
            }
        } else {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49) {
                    if (iHashCode != 3569038) {
                        if (iHashCode == 97196323) {
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    public static LinkedHashMap j(String str) throws UnsupportedEncodingException {
        String encodedPath;
        String encodedQuery;
        Uri uri = Uri.parse(str);
        String str2 = null;
        if (uri.isHierarchical() && Intrinsics.e(uri.getScheme(), "swiggy") && CollectionsKt.N(f31737a, uri.getEncodedAuthority()) && uri.getUserInfo() == null && uri.getPort() == -1 && (((encodedPath = uri.getEncodedPath()) == null || encodedPath.length() == 0) && uri.getEncodedFragment() == null && (encodedQuery = uri.getEncodedQuery()) != null)) {
            if (encodedQuery.length() <= 0) {
                encodedQuery = null;
            }
            if (encodedQuery != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (String str3 : StringsKt.d0(encodedQuery, new char[]{'&'})) {
                    int iQ = StringsKt.Q(str3, '=', 0, 6);
                    if (iQ > 0) {
                        String strSubstring = str3.substring(0, iQ);
                        Charset charset = StandardCharsets.UTF_8;
                        String strDecode = URLDecoder.decode(strSubstring, charset.name());
                        strDecode.getClass();
                        String strDecode2 = URLDecoder.decode(str3.substring(iQ + 1), charset.name());
                        strDecode2.getClass();
                        if (linkedHashMap.put(strDecode, strDecode2) != null) {
                        }
                    }
                }
                CharSequence charSequence = (CharSequence) linkedHashMap.get("category");
                if (charSequence == null || StringsKt.T(charSequence)) {
                    linkedHashMap.remove("category");
                }
                List<String> listJ = a0.j("q", "restaurant", FirebaseAnalytics.Param.LOCATION, "dish", "cuisine");
                CharSequence charSequence2 = (CharSequence) linkedHashMap.get("query");
                if (charSequence2 == null || StringsKt.T(charSequence2)) {
                    for (String str4 : listJ) {
                        String str5 = (String) linkedHashMap.get(str4);
                        if (str5 == null) {
                            str5 = null;
                        } else if (Intrinsics.e(str4, FirebaseAnalytics.Param.LOCATION)) {
                            if (str5.length() <= 0) {
                                str5 = null;
                            }
                        } else if (StringsKt.T(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            str2 = str5;
                            break;
                        }
                    }
                    if (str2 != null) {
                        linkedHashMap.put("query", str2);
                    }
                }
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    linkedHashMap.remove((String) it.next());
                }
                CharSequence charSequence3 = (CharSequence) linkedHashMap.get("screenSource");
                if (charSequence3 == null || StringsKt.T(charSequence3)) {
                    linkedHashMap.put("screenSource", "food");
                }
                ArrayList<String> arrayList = new ArrayList();
                for (Object obj : f31738c) {
                    String str6 = (String) obj;
                    if (!Intrinsics.e(str6, "query") && !Intrinsics.e(str6, "screenSource")) {
                        arrayList.add(obj);
                    }
                }
                for (String str7 : arrayList) {
                    CharSequence charSequence4 = (CharSequence) linkedHashMap.get(str7);
                    if (charSequence4 == null || StringsKt.T(charSequence4)) {
                        linkedHashMap.remove(str7);
                    }
                }
                return linkedHashMap;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    public final boolean d(Bundle bundle, String str) {
        LinkedHashMap linkedHashMapJ;
        String str2;
        CharSequence charSequence;
        try {
            if (Intrinsics.e(bundle.get("show_submit_feedback_toast"), Boolean.TRUE)) {
                if (CollectionsKt.N(a0.j(null, ""), bundle.get("query")) && CollectionsKt.N(a0.j(null, Boolean.FALSE), bundle.get(Labels.System.KEYBOARD))) {
                    Object obj = bundle.get("screenSource");
                    if (g.o(obj instanceof String ? (String) obj : null) && !b(this, bundle, 2) && str != null && (linkedHashMapJ = j(str)) != null) {
                        String str3 = (String) linkedHashMapJ.get("screenSource");
                        if (str3 == null) {
                            str2 = "food";
                        } else {
                            str2 = StringsKt.T(str3) ? null : str3;
                            if (str2 == null) {
                                str2 = "food";
                            }
                        }
                        if (g.o(str2) && (charSequence = (CharSequence) linkedHashMapJ.get("show_submit_feedback_toast")) != null && !StringsKt.T(charSequence) && Uri.parse(str).getBooleanQueryParameter("show_submit_feedback_toast", false) && g(linkedHashMapJ, "is_pre_search_xp_enabled", bundle)) {
                            return true;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    public final boolean f(Bundle bundle, String str) {
        LinkedHashMap linkedHashMapJ;
        CharSequence charSequence;
        try {
            if (!Intrinsics.e(bundle.get("show_submit_feedback"), Boolean.TRUE)) {
                return false;
            }
            if (CollectionsKt.N(a0.j(null, ""), bundle.get("query")) && CollectionsKt.N(a0.j(null, Boolean.FALSE), bundle.get(Labels.System.KEYBOARD)) && !b(this, bundle, 1)) {
                String string = bundle.getString("screenSource");
                String str2 = "food";
                if (string == null) {
                    string = "food";
                } else {
                    if (StringsKt.T(string)) {
                        string = null;
                    }
                    if (string == null) {
                        string = "food";
                    }
                }
                if (g.o(string) && str != null && (linkedHashMapJ = j(str)) != null) {
                    String str3 = (String) linkedHashMapJ.get("screenSource");
                    if (str3 != null) {
                        String str4 = StringsKt.T(str3) ? null : str3;
                        if (str4 != null) {
                            str2 = str4;
                        }
                    }
                    return str2.equals(string) && g.o(str2) && (charSequence = (CharSequence) linkedHashMapJ.get("show_submit_feedback")) != null && !StringsKt.T(charSequence) && g(linkedHashMapJ, "show_submit_feedback", bundle);
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final a h(Bundle bundle, String str) {
        LinkedHashMap linkedHashMapJ;
        String str2;
        SearchResultDeeplinkData searchResultDeeplinkDataB;
        try {
            if (!b(this, bundle, 3) && (linkedHashMapJ = j(str)) != null) {
                LinkedHashSet<String> linkedHashSet = f31738c;
                if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                    for (String str3 : linkedHashSet) {
                        if (linkedHashMapJ.containsKey(str3) == bundle.containsKey(str3) && (!linkedHashMapJ.containsKey(str3) || ((bundle.get(str3) instanceof String) && Intrinsics.e(linkedHashMapJ.get(str3), bundle.get(str3))))) {
                        }
                    }
                }
                String str4 = (String) linkedHashMapJ.get("query");
                if (str4 != null) {
                    if (StringsKt.T(str4)) {
                        str4 = null;
                    }
                    if (str4 != null && g.o((String) linkedHashMapJ.get("screenSource")) && !e.a(linkedHashMapJ) && (((str2 = (String) linkedHashMapJ.get("marketplace")) == null || e(str2)) && g(linkedHashMapJ, Labels.System.KEYBOARD, bundle) && g(linkedHashMapJ, "ai_search", bundle) && g(linkedHashMapJ, "show_submit_feedback", bundle) && g(linkedHashMapJ, "show_submit_feedback_toast", bundle) && g(linkedHashMapJ, "is_pre_search_xp_enabled", bundle) && (searchResultDeeplinkDataB = e.b((String) linkedHashMapJ.get("appliedFilters"), linkedHashMapJ)) != null)) {
                        return new a(str4, searchResultDeeplinkDataB, str2 != null);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final a i(Bundle bundle) {
        String str;
        Pair pair;
        try {
            if (!b(this, bundle, 3)) {
                LinkedHashSet<String> linkedHashSet = f31738c;
                ArrayList arrayList = new ArrayList();
                for (String str2 : linkedHashSet) {
                    if (bundle.containsKey(str2)) {
                        Object obj = bundle.get(str2);
                        String str3 = obj instanceof String ? (String) obj : null;
                        if (str3 != null) {
                            pair = new Pair(str2, str3);
                        }
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                Map mapN = p0.n(arrayList);
                CharSequence charSequence = (CharSequence) mapN.get("query");
                if (charSequence != null && !StringsKt.T(charSequence) && g.o((String) mapN.get("screenSource")) && !e.a(mapN) && (((str = (String) mapN.get("marketplace")) == null || e(str)) && ((!bundle.containsKey(Labels.System.KEYBOARD) || (bundle.get(Labels.System.KEYBOARD) instanceof Boolean)) && ((!bundle.containsKey("is_pre_search_xp_enabled") || (bundle.get("is_pre_search_xp_enabled") instanceof Boolean)) && (!bundle.containsKey("ai_search") || (bundle.get("ai_search") instanceof Boolean)))))) {
                    Object obj2 = mapN.get("query");
                    if (obj2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    String str4 = (String) obj2;
                    SearchResultDeeplinkData searchResultDeeplinkDataB = e.b(bundle.getString("appliedFilters"), mapN);
                    if (searchResultDeeplinkDataB != null) {
                        return new a(str4, SearchResultDeeplinkData.a(searchResultDeeplinkDataB, null, bundle.getBoolean("ai_search", false), 3071), str != null);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
