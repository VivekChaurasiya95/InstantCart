package in.swiggy.android.mxn.grid.viewmodels.browsabililty;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a f59529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f59530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.c f59531m;
    public final String n;
    public final String o;
    public final in.swiggy.android.analytics.interfaces.a p;
    public final int q;
    public final int r;
    public final Lazy s;
    public final Lazy t;
    public final String u;
    public final String v;
    public final in.swiggy.android.commonsui.utils.dls.a w;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a aVar, Integer num, Integer num2, k kVar, c cVar, i iVar, j jVar, in.swiggy.android.listingkit.handlers.c cVar2, String str, String str2, in.swiggy.android.analytics.interfaces.a aVar2) {
        Integer position;
        String context;
        String value;
        String clickObjectName;
        String context2;
        String impressionObjectName;
        kVar.getClass();
        cVar.getClass();
        iVar.getClass();
        jVar.getClass();
        str2.getClass();
        aVar2.getClass();
        AnalyticsData analyticsData = aVar.f59535e;
        String str3 = (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? "-" : impressionObjectName;
        AnalyticsData analyticsData2 = aVar.f59535e;
        String value2 = analyticsData2 != null ? analyticsData2.getValue() : null;
        AnalyticsData analyticsData3 = aVar.f59535e;
        String str4 = (analyticsData3 == null || (context2 = analyticsData3.getContext()) == null) ? "-" : context2;
        AnalyticsData analyticsData4 = aVar.f59535e;
        String str5 = (analyticsData4 == null || (clickObjectName = analyticsData4.getClickObjectName()) == null) ? "-" : clickObjectName;
        AnalyticsData analyticsData5 = aVar.f59535e;
        String str6 = (analyticsData5 == null || (value = analyticsData5.getValue()) == null) ? "-" : value;
        AnalyticsData analyticsData6 = aVar.f59535e;
        String str7 = (analyticsData6 == null || (context = analyticsData6.getContext()) == null) ? "-" : context;
        AnalyticsData analyticsData7 = aVar.f59535e;
        super(aVar2, str3, value2, str4, str5, str6, str7, (analyticsData7 == null || (position = analyticsData7.getPosition()) == null) ? 9999 : position.intValue());
        this.f59529k = aVar;
        this.f59530l = cVar;
        this.f59531m = cVar2;
        this.n = str;
        this.o = str2;
        this.p = aVar2;
        this.q = num.intValue();
        this.r = num2.intValue();
        this.s = LazyKt.lazy(new x(this, 18));
        this.t = LazyKt.lazy(new in.swiggy.android.mxn.grid.nativemxn.i(4));
        this.u = aVar.b;
        this.v = l.j(aVar.f59533c, " (", ")");
        this.w = j.b(jVar, false, Integer.valueOf(kVar.n(g.dimen_96dp)), Integer.valueOf(kVar.n(g.dimen_96dp)), true, false, 496);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    public final in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a M0() {
        return this.f59529k;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.f69576h);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.o;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.n;
    }
}
