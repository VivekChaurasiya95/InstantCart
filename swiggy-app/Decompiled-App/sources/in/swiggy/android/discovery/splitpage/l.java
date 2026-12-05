package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f42554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f42555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f42557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BusinessLine f42558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f42559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f42560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f42561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f42562m;
    public final ObservableBoolean n;
    public final boolean o;
    public final ObservableBoolean p;
    public final ObservableBoolean q;
    public in.swiggy.android.commons.utils.contextservice.c r;
    public in.swiggy.android.mvvm.services.k s;
    public in.swiggy.android.analytics.interfaces.a t;
    public boolean u;
    public final Lazy v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ObservableInt observableInt, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar, AnalyticsData analyticsData, ArrayList arrayList, int i2, boolean z, BusinessLine businessLine) {
        super(fVar);
        observableInt.getClass();
        businessLine.getClass();
        this.f42554e = observableInt;
        this.f42555f = analyticsData;
        this.f42556g = i2;
        this.f42557h = z;
        this.f42558i = businessLine;
        this.f42559j = new ObservableBoolean(false);
        this.f42560k = new ObservableInt();
        this.f42561l = fVar.b().getName();
        this.f42562m = new ObservableInt(0);
        this.n = new ObservableBoolean(false);
        this.o = i2 == 0;
        this.p = new ObservableBoolean(false);
        this.q = new ObservableBoolean(false);
        this.v = LazyKt.lazy(new in.swiggy.android.dash.tracking.cards.viewmodels.l(12, this, fVar));
    }

    public final void R3(boolean z) {
        this.p.f(z);
        int i2 = this.f42554e.b;
        ObservableBoolean observableBoolean = this.q;
        ObservableInt observableInt = this.f42560k;
        ObservableInt observableInt2 = this.f42562m;
        int i3 = this.f42556g;
        ObservableBoolean observableBoolean2 = this.f42559j;
        if (i2 == i3) {
            observableBoolean2.f(true);
            in.swiggy.android.mvvm.services.k kVar = this.s;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableInt2.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_56dp));
            in.swiggy.android.mvvm.services.k kVar2 = this.s;
            if (kVar2 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableInt.f(kVar2.t(in.swiggy.android.dls.f.colorPrimarySub, in.swiggy.android.apputils.c.e(6, null, this.f42558i)));
            observableBoolean.f(true);
        } else {
            if (observableBoolean2.b) {
                in.swiggy.android.mvvm.services.k kVar3 = this.s;
                if (kVar3 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                observableInt2.f(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
            }
            observableBoolean2.f(false);
            in.swiggy.android.mvvm.services.k kVar4 = this.s;
            if (kVar4 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            observableInt.f(kVar4.a(in.swiggy.android.commonsui.ui.f.transparent));
            observableBoolean.f(false);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitCardNavigationItemViewModel$setSelection$1(this, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (!this.u) {
            n();
        }
        this.u = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f42555f;
    }
}
