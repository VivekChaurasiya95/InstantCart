package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.functions.d f42979a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f42980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f42981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f42983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f42984g;

    public u1(kotlin.jvm.functions.d dVar) {
        dVar.getClass();
        this.f42979a = dVar;
        this.f42980c = new HashMap();
        this.f42981d = new ArrayList();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f42983f = mutableLiveData;
        this.f42984g = mutableLiveData;
    }

    public final void a() {
        this.f42980c.clear();
        this.f42981d.clear();
    }

    public final String b() {
        return CollectionsKt.b0(this.f42981d, ",", null, null, null, 62);
    }

    public final void c(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.widget.primaryfilters.internal.e eVar, in.swiggy.android.tejas.feature.restaurant.model.f fVar) {
        cVar.getClass();
        eVar.getClass();
        if (cVar instanceof in.swiggy.android.widget.primaryfilters.internal.g) {
            boolean z = eVar.f76427a.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD;
            int i2 = eVar.f76437l;
            if (z) {
                this.f42983f.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.e1(eVar.u)));
                return;
            }
            boolean z2 = eVar.f76433h;
            ArrayList arrayList = this.f42981d;
            HashMap map = this.f42980c;
            if (z2) {
                map.clear();
                arrayList.clear();
            }
            in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2 = ((in.swiggy.android.widget.primaryfilters.internal.g) cVar).f76439a;
            this.f42982e = eVar2.c();
            boolean zP = eVar2.p();
            kotlin.jvm.functions.d dVar = this.f42979a;
            if (!zP) {
                map.put(eVar2.g(), kotlin.collections.a0.l(new in.swiggy.android.tejas.feature.restaurant.model.g(eVar2.j())));
                arrayList.add(eVar2.n());
                dVar.invoke(map, new in.swiggy.android.tejas.feature.home.model.primaryfilter.a(eVar2.d(), eVar2.b(), i2), eVar2, fVar);
            } else {
                map.remove(eVar2.g());
                arrayList.remove(eVar2.n());
                if (eVar2.e() == FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID) {
                    dVar.invoke(map, new in.swiggy.android.tejas.feature.home.model.primaryfilter.a(eVar2.d(), eVar2.b(), i2), eVar2, fVar);
                }
            }
        }
    }
}
