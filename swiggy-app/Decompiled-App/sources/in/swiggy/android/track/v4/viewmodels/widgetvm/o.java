package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.actionableinfo.model.a f67750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f67753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f67755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.track.v4.viewmodels.q f67756j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f67757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f67758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f67759m;
    public final boolean n;
    public final String o;
    public final String p;
    public final boolean q;
    public final String r;
    public final String s;
    public final boolean t;
    public final String u;
    public final boolean v;
    public final Lazy w;
    public final boolean x;

    public o(in.swiggy.android.track.v4.data.actionableinfo.model.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.navigation.a aVar2, int i2, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.track.v4.viewmodels.q qVar) {
        cVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        this.f67750d = aVar;
        this.f67751e = kVar;
        this.f67752f = aVar2;
        this.f67753g = analyticsData;
        this.f67754h = aVar3;
        this.f67755i = bVar;
        this.f67756j = qVar;
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp);
        Lazy lazy = LazyKt.lazy(new n(this, 1 == true ? 1 : 0));
        this.f67757k = lazy;
        this.f67758l = LazyKt.lazy(new n(this, 2));
        String strL = in.swiggy.android.commons.utils.contextservice.c.l(cVar, i2, i2, aVar.f66416a, null, 56);
        this.f67759m = strL;
        this.n = strL.length() > 0;
        String str = aVar.b;
        this.o = str == null ? "" : str;
        String str2 = aVar.f66417c;
        this.p = str2;
        this.q = !(str2 == null || str2.length() == 0);
        this.r = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, ((Number) lazy.getF87262a()).intValue(), aVar.f66419e, null, 56);
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), aVar.f66424j);
        this.s = strA;
        boolean z = strA.length() > 0 && aVar.f66418d != null;
        this.t = z;
        String str3 = aVar.f66423i;
        this.u = str3;
        this.v = (z || str3 == null || StringsKt.T(str3)) ? false : true;
        this.w = LazyKt.lazy(new n(this, 3));
        this.x = false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
