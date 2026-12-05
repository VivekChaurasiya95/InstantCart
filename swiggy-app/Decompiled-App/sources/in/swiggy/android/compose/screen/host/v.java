package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f35757a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.listing.facets.model.b f35758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f35759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.j1 f35760e;

    public static LinkedHashMap b(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List<in.swiggy.android.widget.compose.kit.i1> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.widget.compose.kit.i1 i1Var : list) {
                arrayList.add(new FacetSelectionRequest(i1Var.f69908a, i1Var.b));
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    public static LinkedHashMap c(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.collections.o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List<Facet> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (Facet facet : list) {
                String value = facet.getValue();
                if (StringsKt.T(value)) {
                    value = null;
                }
                if (value == null) {
                    value = facet.getId();
                }
                arrayList.add(new in.swiggy.android.widget.compose.kit.i1(value, facet.getTitle()));
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    public final void a() {
        this.f35757a = false;
        this.b = false;
        this.f35760e = null;
        this.f35759d = new u();
        this.f35758c = null;
    }
}
