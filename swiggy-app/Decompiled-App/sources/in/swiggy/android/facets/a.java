package in.swiggy.android.facets;

import android.view.View;
import in.swiggy.android.tejas.feature.listing.facets.model.e;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    static /* synthetic */ void Y(a aVar, HashMap map, String str, Pair pair, boolean z, int i2) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        aVar.V0(map, str, pair, z, false);
    }

    void A(e eVar, View view, HashMap map, String str);

    void B2(e eVar, HashMap map, String str, Map map2);

    void Q2(e eVar, View view, HashMap map, String str, Function1 function1);

    default void R(HashMap map, String str, Pair pair, boolean z) {
        map.getClass();
    }

    void V0(HashMap map, String str, Pair pair, boolean z, boolean z2);

    void r(List list, View view, HashMap map, boolean z);
}
