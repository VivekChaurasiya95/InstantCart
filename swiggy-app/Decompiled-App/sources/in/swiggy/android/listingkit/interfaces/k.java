package in.swiggy.android.listingkit.interfaces;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface k {
    static /* synthetic */ void q(k kVar, String str, String str2, HashMap map, ArrayList arrayList, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            map = new HashMap();
        }
        kVar.h(str, str2, arrayList, map);
    }

    static /* synthetic */ void v(k kVar, String str, String str2, HashMap map, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        if ((i2 & 4) != 0) {
            map = new HashMap();
        }
        kVar.c(map, str, str2);
    }

    void c(HashMap map, String str, String str2);

    void h(String str, String str2, ArrayList arrayList, HashMap map);

    void r(String str, String str2, HashMap map, ArrayList arrayList, HashMap map2);
}
