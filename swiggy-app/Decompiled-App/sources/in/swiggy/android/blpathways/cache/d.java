package in.swiggy.android.blpathways.cache;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.utils.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f30537a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.blpathways.c f30538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f30539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f30540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f30542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.feature.home.c f30543h;

    public d(BusinessLine businessLine, IFeatureFlags iFeatureFlags, in.swiggy.android.blpathways.c cVar) {
        businessLine.getClass();
        iFeatureFlags.getClass();
        this.f30537a = businessLine;
        this.b = iFeatureFlags;
        this.f30538c = cVar;
        final int i2 = 0;
        this.f30539d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.blpathways.cache.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(com.facebook.appevents.j.S(3, dVar.b.getValue("bl_pathways_food_max_tabs_cache_count")));
                    default:
                        return new e(c.f30536a[dVar.f30537a.ordinal()] == 1 ? ((Number) dVar.f30539d.getF87262a()).intValue() : 3);
                }
            }
        });
        final int i3 = 1;
        this.f30540e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.blpathways.cache.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(com.facebook.appevents.j.S(3, dVar.b.getValue("bl_pathways_food_max_tabs_cache_count")));
                    default:
                        return new e(c.f30536a[dVar.f30537a.ordinal()] == 1 ? ((Number) dVar.f30539d.getF87262a()).intValue() : 3);
                }
            }
        });
        this.f30541f = true;
    }

    public final in.swiggy.android.blpathways.viewmodel.c a(String str) {
        Object next;
        Iterator it = ((Iterable) this.f30538c.invoke()).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (x.q(((in.swiggy.android.blpathways.viewmodel.c) next).f30751l.i(), str, true)) {
                return (in.swiggy.android.blpathways.viewmodel.c) next;
            }
        }
        next = null;
        return (in.swiggy.android.blpathways.viewmodel.c) next;
    }

    public final void b(in.swiggy.android.blpathways.viewmodel.c cVar) {
        e eVar = (e) this.f30540e.getF87262a();
        String strI = cVar.f30751l.i();
        a aVar = new a(cVar.s, cVar.t, cVar.r, cVar.u);
        eVar.getClass();
        strI.getClass();
        LinkedHashMap linkedHashMap = eVar.b;
        linkedHashMap.put(strI, aVar);
        ArrayList arrayList = new ArrayList();
        while (linkedHashMap.size() > eVar.f30544a) {
            Set setKeySet = linkedHashMap.keySet();
            setKeySet.getClass();
            Object objT = CollectionsKt.T(setKeySet);
            objT.getClass();
            String str = (String) objT;
            if (((a) linkedHashMap.remove(str)) != null) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.blpathways.viewmodel.c cVarA = a((String) it.next());
            if (cVarA != null) {
                in.swiggy.android.nux.fragments.b.w(cVarA);
            }
        }
    }

    public final void c() {
        HashMap map;
        HashMap map2;
        this.f30541f = true;
        j jVar = this.f30542g;
        if (jVar != null && (map2 = jVar.f43203h) != null) {
            map2.clear();
        }
        j jVar2 = this.f30542g;
        if (jVar2 != null) {
            jVar2.f43197a.g();
        }
        j jVar3 = this.f30542g;
        if (jVar3 != null && (map = jVar3.f43200e) != null) {
            map.clear();
        }
        j jVar4 = this.f30542g;
        if (jVar4 != null) {
            jVar4.f43208m = null;
        }
        if (jVar4 != null) {
            jVar4.f43205j = null;
        }
        this.f30543h = null;
    }

    public final void d(in.swiggy.android.blpathways.viewmodel.c cVar) {
        cVar.getClass();
        e eVar = (e) this.f30540e.getF87262a();
        String strI = cVar.f30751l.i();
        eVar.getClass();
        strI.getClass();
        a aVar = (a) eVar.b.get(strI);
        if (aVar != null) {
            cVar.t = aVar.b;
            cVar.s = aVar.f30532a;
            cVar.r = aVar.f30533c;
            cVar.u = aVar.f30534d;
        }
    }
}
