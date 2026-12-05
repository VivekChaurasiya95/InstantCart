package in.swiggy.android.food.pageviewmodels;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FoodDiscoveryFragmentViewModel$onHalfCardFacetSelected$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list;
        List list2;
        String str = (String) obj;
        HashMap map = (HashMap) obj2;
        HashMap map2 = (HashMap) obj3;
        map.getClass();
        y yVar = (y) this.receiver;
        yVar.getClass();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                HashMap map3 = yVar.w4().f43208m;
                ArrayList arrayList = null;
                if (Intrinsics.e(map3 != null ? Boolean.valueOf(map3.containsKey(entry.getKey())) : null, Boolean.TRUE)) {
                    HashMap map4 = yVar.w4().f43208m;
                    if (map4 != null && (list2 = (List) map4.get(entry.getKey())) != null) {
                        arrayList = new ArrayList(list2);
                    }
                    List list3 = (List) map2.get(entry.getKey());
                    if (arrayList != null && !arrayList.isEmpty() && (list = list3) != null && !list.isEmpty()) {
                        LinkedHashSet linkedHashSetT0 = CollectionsKt.t0(arrayList, list3);
                        if (linkedHashSetT0.isEmpty()) {
                            HashMap map5 = yVar.w4().f43208m;
                            if (map5 != null) {
                            }
                        } else {
                            HashMap map6 = yVar.w4().f43208m;
                            if (map6 != null) {
                            }
                        }
                    }
                }
                if (!((Collection) entry.getValue()).isEmpty()) {
                    yVar.w4().f43202g.put(entry.getKey(), entry.getValue());
                }
            }
        }
        in.swiggy.android.facets.a.Y(yVar, map, str, null, false, 24);
        return Unit.f87273a;
    }
}
