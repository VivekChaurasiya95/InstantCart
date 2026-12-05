package in.swiggy.android.feature.collection;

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
final /* synthetic */ class CollectionFragmentViewModel$onHalfCardFacetSelected$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list;
        List list2;
        String str = (String) obj;
        HashMap map = (HashMap) obj2;
        HashMap map2 = (HashMap) obj3;
        map.getClass();
        k0 k0Var = (k0) this.receiver;
        k0Var.getClass();
        if (map2 != null) {
            for (Map.Entry entry : map2.entrySet()) {
                HashMap map3 = k0Var.X5;
                ArrayList arrayList = null;
                if (Intrinsics.e(map3 != null ? Boolean.valueOf(map3.containsKey(entry.getKey())) : null, Boolean.TRUE)) {
                    HashMap map4 = k0Var.X5;
                    if (map4 != null && (list2 = (List) map4.get(entry.getKey())) != null) {
                        arrayList = new ArrayList(list2);
                    }
                    List list3 = (List) map2.get(entry.getKey());
                    if (arrayList != null && !arrayList.isEmpty() && (list = list3) != null && !list.isEmpty()) {
                        LinkedHashSet linkedHashSetT0 = CollectionsKt.t0(arrayList, list3);
                        boolean zIsEmpty = linkedHashSetT0.isEmpty();
                        HashMap map5 = k0Var.X5;
                        if (zIsEmpty) {
                            if (map5 != null) {
                            }
                        } else if (map5 != null) {
                        }
                    }
                }
                if (!((Collection) entry.getValue()).isEmpty()) {
                    k0Var.Y5.put(entry.getKey(), entry.getValue());
                }
            }
        }
        in.swiggy.android.facets.a.Y(k0Var, map, str, null, false, 24);
        return Unit.f87273a;
    }
}
