package in.swiggy.android.tejas.feature.listing;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public abstract class p {
    public static List a(List list, Function1 function1, boolean z) {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (list.size() <= 1 || iAvailableProcessors <= 1) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objInvoke = function1.invoke(it.next());
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
            return arrayList;
        }
        List list2 = list;
        ArrayList arrayListM = CollectionsKt.M(list2, ((list.size() + iAvailableProcessors) - 1) / iAvailableProcessors);
        if (z) {
            return (List) kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new ListingTransformerKt$parallelMap$1(arrayListM, function1, null));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Object objInvoke2 = function1.invoke(it2.next());
            if (objInvoke2 != null) {
                arrayList2.add(objInvoke2);
            }
        }
        return arrayList2;
    }
}
