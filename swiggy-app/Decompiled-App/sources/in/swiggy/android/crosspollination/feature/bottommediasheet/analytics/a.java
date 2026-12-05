package in.swiggy.android.crosspollination.feature.bottommediasheet.analytics;

import in.swiggy.android.analytics.gtm.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f39125a;

    public a(in.swiggy.android.analytics.interfaces.a aVar, int i2) {
        switch (i2) {
            case 1:
                aVar.getClass();
                this.f39125a = aVar;
                break;
            default:
                aVar.getClass();
                this.f39125a = aVar;
                break;
        }
    }

    public static c a(a aVar, String str, String str2, Map map, int i2) {
        if ((i2 & 16) != 0) {
            map = p0.c();
        }
        aVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size() + 1);
        linkedHashMap.put("bl", "IM");
        linkedHashMap.put("itemType", "SAMPLING");
        linkedHashMap.putAll(map);
        c cVarS = aVar.f39125a.s("sample-rating-half-card-instamart", str, "-", 9999, str2 == null ? "-" : str2, linkedHashMap);
        cVarS.getClass();
        return cVarS;
    }

    public static void b(a aVar, String str, String str2, int i2) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        aVar.f39125a.d(a(aVar, str, str2, null, 16));
    }

    public static void c(a aVar, String str, Map map) {
        aVar.f39125a.a(a(aVar, str, null, map, 8));
    }
}
