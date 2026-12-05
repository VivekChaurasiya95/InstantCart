package in.swiggy.android.instamart_base.store;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f54252a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f54253c;

    public m(List list) {
        list.getClass();
        List list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list2) {
            StoreType storeType = ((l) obj).f54250h;
            Object arrayList = linkedHashMap.get(storeType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(storeType, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f54252a = linkedHashMap;
        int iA = o0.a(b0.q(list2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj2 : list2) {
            linkedHashMap2.put(((l) obj2).f54244a, obj2);
        }
        this.b = linkedHashMap2;
        this.f54253c = b0.r(this.f54252a.values());
    }

    public final l a(String str) {
        str.getClass();
        return (l) this.b.get(str);
    }

    public final ArrayList b() {
        return this.f54253c;
    }

    public final String c(StoreType storeType) {
        l lVar;
        storeType.getClass();
        List list = (List) this.f54252a.get(storeType);
        if (list == null || (lVar = (l) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return lVar.f54244a;
    }

    public final boolean d() {
        return this.b.isEmpty();
    }

    public final boolean equals(Object obj) {
        m mVar = obj instanceof m ? (m) obj : null;
        return Intrinsics.e(this.f54253c, mVar != null ? mVar.f54253c : null);
    }

    public final int hashCode() {
        return this.f54253c.hashCode();
    }
}
