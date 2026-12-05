package in.swiggy.android.listingkit.interfaces;

import java.util.Map;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public interface r {
    String B();

    default boolean C0() {
        return false;
    }

    boolean K();

    String L();

    String S();

    void g0(boolean z);

    Integer getPosition();

    String j();

    void j0();

    in.swiggy.android.analytics.interfaces.a k();

    default void m(Map map) {
        String strS;
        if (K() || (strS = S()) == null || !(!StringsKt.T(strS))) {
            return;
        }
        in.swiggy.android.commons.utils.w.e("ImpressionEventDelegate", "sendImpressionEvent: " + S());
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        String strJ = j();
        String strS2 = S();
        String str = strS2 == null ? "-" : strS2;
        String strL = L();
        String str2 = strL == null ? "-" : strL;
        Integer position = getPosition();
        int iIntValue = position != null ? position.intValue() + 1 : 9999;
        String strB = B();
        String str3 = strB == null ? "-" : strB;
        if (map == null) {
            map = p0.c();
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVarK.s(strJ, str, str2, iIntValue, str3, map);
        k().a(cVarS);
        if (C0()) {
            cVarS.getClass();
            u(cVarS);
        }
        j0();
    }

    default void u(in.swiggy.android.analytics.gtm.c cVar) {
    }
}
