package in.swiggy.android.widget.inlineFilters.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends in.swiggy.android.mvvm.lifecycle.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73573a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f73574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f73576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f73577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f73578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f73579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f73580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f73581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f73582k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f73583l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f73584m;
    public u1 n;

    public a(String str, String str2, ObservableInt observableInt, int i2, boolean z, int i3, e eVar, AnalyticsData analyticsData) {
        str.getClass();
        str2.getClass();
        this.f73573a = str;
        this.b = str2;
        this.f73574c = observableInt;
        this.f73575d = i2;
        this.f73576e = z;
        this.f73577f = eVar;
        this.f73578g = analyticsData;
        this.f73580i = new ObservableBoolean(false);
        this.f73582k = i3;
        this.f73583l = new ObservableBoolean(i3 > 0);
        this.f73584m = new ObservableBoolean(true);
    }

    public final void F0(int i2, String str) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        str.getClass();
        if (Intrinsics.e(this.b, str)) {
            this.f73583l.f(i2 > 0);
            this.f73582k = i2;
            if (!this.f73580i.b || i2 > 1) {
                return;
            }
            WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
            u1 u1VarW = null;
            if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                u1VarW = n.w(lifecycleScope, null, null, new FacetTabItemViewModel$updateTabGroupSelectedSubItemsCount$1(this, null), 3);
            }
            this.n = u1VarW;
        }
    }

    public final void I0(int i2) {
        boolean z = i2 == this.f73575d;
        this.f73584m.f(z);
        this.f73580i.f(z);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        I0(this.f73574c.b);
        F0(this.f73582k, this.b);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f73579h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f73578g;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.f73581j) {
            return;
        }
        super.n();
        this.f73581j = true;
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.n;
        if (u1Var != null) {
            u1Var.e(null);
        }
        super.onRelease();
    }
}
