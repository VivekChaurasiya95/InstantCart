package in.swiggy.android.listingkit.interfaces;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public interface c {
    static void O0(c cVar, String str, String str2, Map map, LinkedHashMap linkedHashMap, int i2) {
        String str3;
        String str4;
        String str5 = (i2 & 1) != 0 ? null : str;
        Integer numE0 = cVar.E0();
        Integer numValueOf = numE0 != null ? Integer.valueOf(numE0.intValue() + 1) : null;
        Integer numW0 = cVar.W0();
        cVar.k().k(new in.swiggy.android.analytics.attribution.b(cVar.j(), cVar.T2(), cVar.t0(), cVar.F2(), new in.swiggy.android.analytics.attribution.a(null, null, numValueOf, numW0 != null ? Integer.valueOf(numW0.intValue() + 1) : null, str2, str5, cVar.F2(), null, null, (map == null || (str4 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) ? "null" : str4, (map == null || (str3 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) ? "null" : str3, null, null, _COROUTINE.a.M(linkedHashMap), 6403), cVar.I3()));
    }

    static /* synthetic */ void d0(c cVar, String str, String str2, Map map, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            map = null;
        }
        cVar.p3(str, str2, null, map);
    }

    Integer E0();

    String F2();

    String G0();

    String H0();

    String I3();

    default void M2(in.swiggy.android.analytics.gtm.c cVar) {
    }

    String T2();

    Integer W0();

    default void Z0(Map map) {
        int i2;
        String str;
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        String strJ = j();
        String strG0 = G0();
        if (strG0 == null) {
            strG0 = "-";
        }
        String strH0 = H0();
        if (strH0 == null) {
            strH0 = "-";
        }
        Integer position = getPosition();
        int iIntValue = position != null ? position.intValue() + 1 : 9999;
        String strO2 = o2();
        if (strO2 == null) {
            int i3 = iIntValue;
            str = "-";
            i2 = i3;
        } else {
            i2 = iIntValue;
            str = strO2;
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVarK.s(strJ, strG0, strH0, i2, str, map);
        k().d(cVarS);
        if (j1()) {
            cVarS.getClass();
            M2(cVarS);
        }
    }

    Integer getPosition();

    String j();

    default boolean j1() {
        return false;
    }

    in.swiggy.android.analytics.interfaces.a k();

    String o2();

    default void p3(String str, String str2, String str3, Map map) {
        String str4;
        String str5;
        Integer numE0 = E0();
        LinkedHashMap linkedHashMap = null;
        Integer numValueOf = numE0 != null ? Integer.valueOf(numE0.intValue() + 1) : null;
        Integer numW0 = W0();
        Integer numValueOf2 = numW0 != null ? Integer.valueOf(numW0.intValue() + 1) : null;
        String strF2 = F2();
        String str6 = (map == null || (str5 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)) == null) ? "null" : str5;
        String str7 = (map == null || (str4 = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)) == null) ? "null" : str4;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        k().k(new in.swiggy.android.analytics.attribution.b(j(), T2(), t0(), F2(), new in.swiggy.android.analytics.attribution.a(null, null, numValueOf, numValueOf2, str2, str, strF2, str3, null, str6, str7, null, null, _COROUTINE.a.M(linkedHashMap), 6403), I3()));
    }

    String t0();
}
