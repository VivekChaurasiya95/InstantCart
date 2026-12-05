package in.swiggy.android.feature.rating.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.mvvm.base.a, in.swiggy.android.commonsui.cornerradius.a, in.swiggy.android.commonsui.padding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.commonsui.cornerradius.b f49996a;
    public final /* synthetic */ in.swiggy.android.commonsui.padding.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.rating.data.a f49997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f49998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f49999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f50000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f50002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f50003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f50004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f50005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableFloat f50006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f50007m;
    public final ObservableArrayList n;
    public final in.swiggy.android.commonsui.utils.dls.a o;
    public final ObservableFloat p;
    public androidx.databinding.b q;

    public b(in.swiggy.android.feature.rating.data.a aVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar2, e eVar, in.swiggy.android.feature.menuv2.viewmodel.c cVar, e eVar2, e eVar3, e eVar4) {
        iVar.getClass();
        jVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        this.f49996a = new in.swiggy.android.commonsui.cornerradius.b();
        this.b = new in.swiggy.android.commonsui.padding.b();
        this.f49997c = aVar;
        this.f49998d = iVar;
        this.f49999e = jVar;
        this.f50000f = kVar;
        this.f50001g = aVar2;
        this.f50002h = eVar;
        this.f50003i = eVar2;
        this.f50004j = eVar3;
        this.f50005k = new ObservableField(aVar.b);
        this.f50006l = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f50007m = new ObservableBoolean(false);
        this.n = new ObservableArrayList();
        this.o = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
        in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
        this.p = new ObservableFloat(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp));
    }

    @Override // in.swiggy.android.commonsui.padding.a
    public final void a(float f2) {
        this.b.a(f2);
    }

    @Override // in.swiggy.android.commonsui.cornerradius.a
    public final void b(float f2, float f3) {
        this.f49996a.b(f2, f3);
    }

    public final void c(float f2) {
        in.swiggy.android.feature.rating.data.a aVar;
        List<in.swiggy.android.tejas.feature.edm.model.a> list;
        ObservableFloat observableFloat = this.f50006l;
        observableFloat.f(f2);
        boolean z = f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ObservableBoolean observableBoolean = this.f50007m;
        observableBoolean.f(z);
        boolean z2 = observableBoolean.b;
        in.swiggy.android.mvvm.services.k kVar = this.f50000f;
        ObservableFloat observableFloat2 = this.p;
        if (z2) {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_12dp));
        } else {
            observableFloat2.f(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp));
        }
        ObservableArrayList observableArrayList = this.n;
        Iterator<T> it = observableArrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            aVar = this.f49997c;
            if (!zHasNext) {
                break;
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it.next();
            aVar2.getClass();
            c cVar = (c) aVar2;
            if (cVar.f50011e.b) {
                this.f50004j.invoke(aVar.f49902a, cVar.f50008a);
            }
        }
        observableArrayList.clear();
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || (list = aVar.f49906f) == null) {
            return;
        }
        for (in.swiggy.android.tejas.feature.edm.model.a aVar3 : list) {
            List possibleRatings = aVar3.getPossibleRatings();
            if (possibleRatings != null && possibleRatings.contains(Integer.valueOf((int) observableFloat.b))) {
                String strValueOf = String.valueOf(aVar3.getId());
                String text = aVar3.getText();
                if (text == null) {
                    text = "";
                }
                observableArrayList.add(new c(strValueOf, text, this.f49998d, this.f49999e, new a(this, 0), new a(this, 1)));
            }
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Float f2 = this.f49997c.f49905e;
        if (f2 != null) {
            float fFloatValue = f2.floatValue();
            if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                c(fFloatValue);
            }
        }
        androidx.databinding.b bVar = this.q;
        ObservableFloat observableFloat = this.f50006l;
        if (bVar != null) {
            observableFloat.y3(bVar);
        }
        this.q = null;
        androidx.databinding.b bVar2 = new androidx.databinding.b(this, 18);
        observableFloat.z(bVar2);
        this.q = bVar2;
        in.swiggy.android.analytics.interfaces.a aVar = this.f50001g;
        aVar.getClass();
        aVar.a(in.swiggy.android.overlays.imRatingCrouton.util.a.b("impression-delivery-rating", aVar, "store-rating-instamart", null, null, null, 56));
    }
}
