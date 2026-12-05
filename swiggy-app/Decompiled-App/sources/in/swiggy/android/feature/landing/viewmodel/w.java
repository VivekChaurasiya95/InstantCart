package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49446a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f49447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.k f49448d;

    public w(in.swiggy.android.tejas.feature.restaurant.model.j jVar, int i2, AnalyticsData analyticsData) {
        jVar.getClass();
        this.f49446a = i2;
        this.b = analyticsData;
        this.f49448d = jVar.a();
    }

    public final void a() throws JSONException {
        in.swiggy.android.analytics.interfaces.a aVar = this.f49447c;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        AnalyticsData analyticsData = this.b;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        JSONObject jSONObject = new JSONObject();
        for (in.swiggy.android.tejas.feature.restaurant.model.l lVar : this.f49448d.b()) {
            jSONObject.put(defpackage.w.m(lVar.b(), " ", lVar.a()), kotlin.jvm.internal.m.t().c(p0.g(new Pair("Total Available", Integer.valueOf(lVar.d())), new Pair("Total Used", Integer.valueOf(lVar.c())))));
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, in.swiggy.android.network.interceptors.v.q(jSONObject), this.f49446a, "-", analyticsData != null ? analyticsData.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f49447c;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar2.a(cVarS);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
