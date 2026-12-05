package in.swiggy.android.commonapp.search.compose.result.filters;

import androidx.work.impl.model.p;
import in.swiggy.android.compose.screen.host.eh;
import in.swiggy.android.compose.search.result.filters.a0;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.menu.GuidedSearchFilter;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.f f31536a;

    public k(in.swiggy.android.smart_filters.f fVar) {
        fVar.getClass();
        this.f31536a = fVar;
    }

    public final void a(Map map) {
        map.getClass();
        HashMap map2 = this.f31536a.b;
        map2.clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List<eh> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (eh ehVar : list) {
                arrayList.add(new GuidedSearchFilter(ehVar.f34886a, ehVar.f34887c, ehVar.b));
            }
            linkedHashMap.put(key, new ArrayList(arrayList));
        }
        map2.putAll(linkedHashMap);
    }

    public final void b(String str, Map map, boolean z) {
        str.getClass();
        in.swiggy.android.smart_filters.f fVar = this.f31536a;
        fVar.f64441a.clear();
        fVar.f64445f = (!z || str.equals(VoucherItemKt.DINEOUT) || str.equals(OrderInfo.JOB_TYPE_INSTAMART)) ? false : true;
        if (z) {
            fVar.f64442c = str;
            c(map);
        }
    }

    public final void c(Map map) {
        MultiLevelFacetType multiLevelFacetType;
        map.getClass();
        HashMap map2 = this.f31536a.f64441a;
        map2.clear();
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List<a0> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (a0 a0Var : list) {
                String str = a0Var.f36666a;
                String str2 = a0Var.b;
                String str3 = a0Var.f36667c;
                String str4 = a0Var.f36668d;
                String str5 = a0Var.f36669e;
                boolean z = a0Var.f36670f;
                boolean z2 = a0Var.f36671g;
                int i2 = j.f31535a[a0Var.f36672h.ordinal()];
                Iterator it2 = it;
                if (i2 == 1) {
                    multiLevelFacetType = MultiLevelFacetType.FACET_TYPE_FIXED;
                } else {
                    if (i2 != 2) {
                        p.j();
                        return;
                    }
                    multiLevelFacetType = MultiLevelFacetType.FACET_TYPE_QUICK;
                }
                arrayList.add(new Facet(str, str2, str3, str4, str5, z, z2, multiLevelFacetType, a0Var.f36673i, a0Var.f36674j, a0Var.f36675k));
                it = it2;
            }
            linkedHashMap.put(key, new ArrayList(arrayList));
            it = it;
        }
        map2.putAll(linkedHashMap);
    }
}
