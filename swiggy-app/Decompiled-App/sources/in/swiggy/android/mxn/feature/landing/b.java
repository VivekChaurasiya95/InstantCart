package in.swiggy.android.mxn.feature.landing;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.basevm.d;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.apputils.relevance.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.apputils.relevance.interfaces.b f59094a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f59095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f59096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f59097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.base.a f59098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mxn.feature.landing.relevancemodel.a f59099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConsumerSingleObserver f59100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f59101i;

    public b(in.swiggy.android.apputils.relevance.interfaces.b bVar, d dVar, ObservableInt observableInt, c cVar, k kVar) {
        bVar.getClass();
        observableInt.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f59094a = bVar;
        this.b = dVar;
        this.f59095c = observableInt;
        this.f59096d = cVar;
        this.f59097e = kVar;
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void c(WidgetType widgetType) {
        if ((widgetType == null ? -1 : a.f59093a[widgetType.ordinal()]) != 1) {
            q(this.f59098f);
        } else {
            in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.f59099g;
            q(aVar != null ? aVar.f59102a : null);
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void d(RelevanceType relevanceType, WidgetType widgetType) {
        if ((widgetType == null ? -1 : a.f59093a[widgetType.ordinal()]) == 1) {
            r();
        } else {
            r();
            in.swiggy.android.mvvm.base.a aVar = this.f59098f;
            if (aVar != null) {
                int i2 = i(aVar) + 1;
                this.b.I.remove(aVar);
                this.f59095c.f(i2);
                this.f59098f = null;
            }
        }
        o();
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final boolean e(String str) {
        in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.f59099g;
        return aVar != null && Intrinsics.e(aVar.b, str);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final boolean g(in.swiggy.android.mvvm.base.a aVar) {
        int iIndexOf;
        aVar.getClass();
        in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar2 = this.f59099g;
        if (aVar2 == null) {
            return false;
        }
        d dVar = this.b;
        if (aVar2 != null) {
            iIndexOf = dVar.I.indexOf(aVar2.f59102a);
        } else {
            iIndexOf = -1;
        }
        return iIndexOf == dVar.I.indexOf(aVar) + 1;
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void h(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        if (this.f59098f != null) {
            o();
        } else {
            in.swiggy.android.apputils.relevance.interfaces.b.f(this.f59094a, RelevanceType.HYBRID_RESTAURANTS_WIDGET, null, 5);
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final int i(in.swiggy.android.mvvm.base.a aVar) {
        aVar.getClass();
        return this.b.I.indexOf(aVar);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void j(in.swiggy.android.mvvm.base.a aVar, in.swiggy.android.mvvm.base.a aVar2, RelevanceType relevanceType, WidgetType widgetType, String str) {
        d dVar = this.b;
        ArrayList arrayList = dVar.I;
        aVar.getClass();
        int i2 = i(aVar);
        if (i2 != -1) {
            o();
            if ((widgetType != null ? a.f59093a[widgetType.ordinal()] : -1) == 1) {
                this.f59099g = new in.swiggy.android.mxn.feature.landing.relevancemodel.a(aVar2, str);
            } else {
                this.f59098f = aVar2;
            }
            int i3 = i2 + 1;
            arrayList.add(i3, aVar2);
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                if (arrayList.size() > i5) {
                    Object obj = arrayList.get(i5);
                    obj.getClass();
                    in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                    if (aVar3 instanceof in.swiggy.android.widget.rxcards.viewmodels.a) {
                        i4 += ((in.swiggy.android.widget.rxcards.viewmodels.a) aVar3).G2;
                    }
                }
            }
            int iS = (((int) this.f59097e.s(g.dimen_15dp)) * i3) + i4;
            this.f59101i = iS;
            int iI0 = dVar.Z1.I0() + iS;
            this.f59101i = iI0;
            if (aVar2 instanceof d) {
                this.f59101i = iI0 - ((((in.swiggy.android.commons.utils.contextservice.b) this.f59096d).b.c() - ((Number) ((d) aVar2).S.getF87262a()).intValue()) / 2);
            }
            this.f59095c.f(i3);
            this.f59094a.b(this, dVar.f59351a.getData().getId());
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final in.swiggy.android.mvvm.base.a k(int i2, ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        return this.f59094a.k(i2, listingCardEntity);
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void l(int i2, int i3) {
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void m() {
        ConsumerSingleObserver consumerSingleObserver = this.f59100h;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        this.f59100h = null;
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void n(ConsumerSingleObserver consumerSingleObserver) {
        ConsumerSingleObserver consumerSingleObserver2 = this.f59100h;
        if (consumerSingleObserver2 != null) {
            DisposableHelper.dispose(consumerSingleObserver2);
        }
        this.f59100h = consumerSingleObserver;
    }

    public final void o() {
        String id = this.b.f59351a.getData().getId();
        in.swiggy.android.apputils.relevance.interfaces.b bVar = this.f59094a;
        bVar.a(this, id);
        in.swiggy.android.apputils.relevance.interfaces.b.f(bVar, RelevanceType.HYBRID_RESTAURANTS_WIDGET, null, 5);
    }

    public final void p() {
        in.swiggy.android.apputils.relevance.interfaces.b.f(this, RelevanceType.HYBRID_RESTAURANTS_WIDGET, null, 5);
    }

    public final void q(in.swiggy.android.mvvm.base.a aVar) {
        if (aVar == null) {
            return;
        }
        boolean z = aVar instanceof o;
        if (z) {
            o oVar = z ? (o) aVar : null;
            if (oVar != null) {
                oVar.n();
            }
        } else {
            boolean z2 = aVar instanceof u;
            if (z2) {
                u uVar = z2 ? (u) aVar : null;
                if (uVar != null) {
                    uVar.n();
                }
            }
        }
        d dVar = this.b;
        in.swiggy.android.apputils.relevance.interfaces.b bVar = this.f59094a;
        bVar.l(bVar.i(dVar), -this.f59101i);
    }

    public final void r() {
        in.swiggy.android.mxn.feature.landing.relevancemodel.a aVar = this.f59099g;
        if (aVar != null) {
            in.swiggy.android.mvvm.base.a aVar2 = aVar.f59102a;
            int i2 = i(aVar2) + 1;
            this.b.I.remove(aVar2);
            this.f59095c.f(i2);
            this.f59099g = null;
        }
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void a(b bVar, String str) {
    }

    @Override // in.swiggy.android.apputils.relevance.interfaces.b
    public final void b(b bVar, String str) {
    }
}
