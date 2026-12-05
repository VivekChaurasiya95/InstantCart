package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public class f implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78628a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f78629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f78630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f78631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f78632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f78633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f78634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f78635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f78636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f78637k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f78638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.j f78639m;

    public f(String str, String str2, ObservableInt observableInt, int i2, BusinessLine businessLine, AnalyticsData analyticsData) {
        observableInt.getClass();
        businessLine.getClass();
        this.f78628a = str;
        this.b = str2;
        this.f78629c = observableInt;
        this.f78630d = i2;
        this.f78631e = businessLine;
        this.f78632f = analyticsData;
        this.f78635i = in.swiggy.dls.im.componentkit.c.instamart_placeholder;
        this.f78636j = new ObservableBoolean();
        this.f78637k = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.reels.b(this, 21));
        this.f78639m = new in.swiggy.android.mvvm.viewmodels.j(this, 16);
    }

    public final void a() {
        ObservableInt observableInt = this.f78629c;
        int i2 = observableInt.b;
        int i3 = this.f78630d;
        if (i2 != i3) {
            observableInt.f(i3);
            this.f78636j.f(true);
            onClick();
        }
    }

    public void b() {
        this.f78636j.f(this.f78629c.b == this.f78630d);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        b();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f78633g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f78632f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.f78638l) {
            return;
        }
        this.f78638l = true;
        super.n();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.f78629c.y3(this.f78639m);
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        n();
    }
}
