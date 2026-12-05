package in.swiggy.android.instamart.discovery.landing;

import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.listing.d f53534a;
    public final io.reactivex.disposables.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53536d;

    public c(in.swiggy.android.repositories.listing.d dVar) {
        dVar.getClass();
        this.f53534a = dVar;
        this.b = new io.reactivex.disposables.a();
    }

    public static LinkedHashMap c(d dVar, HashMap map) {
        Object next;
        List listE;
        Object next2;
        Facet facetA;
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            Iterator it = dVar.f53945a.a().d().iterator();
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
                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) next2;
                    if (dVar2 != null && (facetA = dVar2.a()) != null) {
                        facetB = Facet.b(facetA, facetB.getSelected(), 2015);
                    }
                }
                arrayList.add(facetB);
            }
            linkedHashMap.put(key, arrayList);
        }
        return linkedHashMap;
    }

    public final void a(s sVar) {
        if (this.f53535c && this.f53536d) {
            this.f53536d = false;
            this.f53534a.f62801a.onNext(new in.swiggy.android.repositories.listing.a(sVar));
        }
    }

    public final void b(l lVar) {
        lVar.getClass();
        if (this.f53535c && this.f53536d) {
            this.f53536d = false;
            in.swiggy.android.repositories.listing.d dVar = this.f53534a;
            dVar.getClass();
            dVar.f62803d = lVar;
            dVar.f62801a.onNext(in.swiggy.android.repositories.listing.b.f62800a);
        }
    }
}
