package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49353a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f49354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f49355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.t f49356e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49357f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f49358g;

    public a0(in.swiggy.android.tejas.feature.restaurant.model.q qVar, int i2, AnalyticsData analyticsData) {
        String text;
        String string;
        qVar.getClass();
        this.f49353a = i2;
        this.b = analyticsData;
        in.swiggy.android.tejas.feature.restaurant.model.t tVarA = qVar.a();
        this.f49356e = tVarA;
        CTA ctaB = tVarA.b();
        this.f49357f = (ctaB == null || (text = ctaB.getText()) == null || (string = StringsKt.u0(text).toString()) == null) ? "" : string;
        this.f49358g = new i(this, 3);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
