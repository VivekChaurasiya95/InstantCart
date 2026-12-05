package in.swiggy.android.commonapp.search.compose.routing;

import com.facebook.appevents.j;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.internal.t;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f31742a = x.U(new String[]{"trySpellCorrection", "category", "searchOperation", "entityType"});
    public static final Set b = x.U(new String[]{in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID});

    public static final boolean a(Map map) {
        String str = (String) map.get("tabId");
        if (str == null) {
            return false;
        }
        Set set = b;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (kotlin.text.x.q((String) it.next(), str, true)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    public static final SearchResultDeeplinkData b(String str, Map map) {
        String str2;
        String str3;
        Boolean boolQ0;
        try {
            String str4 = (String) map.get("randomTrackingId");
            if (str4 == null || (!StringsKt.T(str4) && str4.length() <= 256)) {
                Set set = f31742a;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        String str5 = (String) map.get((String) it.next());
                        if (str5 == null || (!StringsKt.T(str5) && str5.length() <= 512)) {
                        }
                    }
                }
                String str6 = (String) map.get("metadata");
                if ((str6 == null || str6.length() <= 4096) && ((str2 = (String) map.get("metaMap")) == null || str2.length() <= 1769858)) {
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    j.V(t.f87459a);
                    z1 z1Var = z1.f88597a;
                    r0 r0VarD = j.d(z1Var, z1Var);
                    if (str2 == null) {
                        str2 = "{}";
                    }
                    Map map2 = (Map) aVar.b(str2, r0VarD);
                    if (map2.size() <= 64) {
                        if (!map2.isEmpty()) {
                            for (Map.Entry entry : map2.entrySet()) {
                                String str7 = (String) entry.getKey();
                                String str8 = (String) entry.getValue();
                                if (!StringsKt.T(str7) && str7.length() <= 512 && str8.length() <= 4096) {
                                }
                            }
                        }
                        if ((str == null || str.length() <= 4096) && ((str3 = (String) map.get("guidedFacets")) == null || str3.length() <= 4096)) {
                            String str9 = (String) map.get("submitAction");
                            if (str9 == null) {
                                str9 = "DEEPLINK";
                            } else {
                                if (str9.length() <= 0) {
                                    str9 = null;
                                }
                                if (str9 == null) {
                                    str9 = "DEEPLINK";
                                }
                            }
                            String str10 = str9;
                            String str11 = (String) map.get("trySpellCorrection");
                            String str12 = (String) map.get("category");
                            String str13 = (String) map.get("searchOperation");
                            String str14 = (String) map.get("entityType");
                            String str15 = (String) map.get("tabId");
                            String str16 = (String) map.get("ai_search");
                            return new SearchResultDeeplinkData(str4, str10, str6, str11, str12, str13, map2, str14, str15, str, (str16 == null || (boolQ0 = StringsKt.q0(str16)) == null) ? false : boolQ0.booleanValue(), str3);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
