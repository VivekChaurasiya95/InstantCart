package in.swiggy.android.feature.collection.compose;

import in.swiggy.android.compose.screen.host.r;
import in.swiggy.android.compose.screen.host.s;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.listing.d f48027a;
    public final io.reactivex.disposables.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f48029d;

    public f(in.swiggy.android.repositories.listing.d dVar) {
        dVar.getClass();
        this.f48027a = dVar;
        this.b = new io.reactivex.disposables.a();
    }

    public static LinkedHashMap a(s sVar, HashMap map) {
        Object next;
        List listE;
        Object next2;
        Facet facetA;
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            Iterator it = sVar.f35534a.a().d().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.e) next).j(), str));
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) next;
            List<Facet> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (Facet facetB : list2) {
                if (eVar != null && (listE = eVar.e()) != null) {
                    Iterator it2 = listE.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.d) next2).a().getId(), facetB.getId()));
                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) next2;
                    if (dVar != null && (facetA = dVar.a()) != null) {
                        facetB = Facet.b(facetA, facetB.getSelected(), 2015);
                    }
                }
                arrayList.add(facetB);
            }
            linkedHashMap.put(key, arrayList);
        }
        return linkedHashMap;
    }

    public static Map b(HashMap map) {
        LinkedHashMap linkedHashMap;
        if (map != null) {
            linkedHashMap = new LinkedHashMap(o0.a(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), CollectionsKt.E0((List) entry.getValue()));
            }
        } else {
            linkedHashMap = null;
        }
        return linkedHashMap == null ? p0.c() : linkedHashMap;
    }
}
