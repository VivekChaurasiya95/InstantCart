package in.swiggy.android.viewmodels;

import android.content.Context;
import androidx.databinding.ObservableBoolean;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.filterchip.inline.p;
import in.swiggy.android.dls.filterchip.inline.r;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.mvvm.base.a, in.swiggy.android.view.filtergroup.d, in.swiggy.android.view.filtergroup.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f68478a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f68479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f68481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f68482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f68483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnalyticsData f68484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f68485i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final UIType f68486j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f68487k;

    public f(n nVar, boolean z, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, BusinessLine businessLine, AnalyticsData analyticsData2, Function0 function0, UIType uIType) {
        businessLine.getClass();
        this.f68478a = nVar;
        this.b = z;
        this.f68479c = analyticsData;
        this.f68480d = aVar;
        this.f68481e = iVar;
        this.f68482f = jVar;
        this.f68483g = businessLine;
        this.f68484h = analyticsData2;
        this.f68485i = function0;
        this.f68486j = uIType;
        this.f68487k = new ObservableBoolean(true);
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final boolean E3() {
        return this.f68487k.b;
    }

    @Override // in.swiggy.android.view.filtergroup.a
    public final void L() {
        this.f68487k.f(false);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final p V(Context context) {
        context.getClass();
        n nVar = this.f68478a;
        boolean zV0 = com.google.android.play.core.appupdate.b.v0(nVar.d());
        UIType uIType = this.f68486j;
        if (zV0) {
            return new p(new in.swiggy.android.dls.filterchip.inline.b(nVar.g(), new r(nVar.d(), new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a(this.f68482f, this.f68483g, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.b(this.f68481e, BucketKey$BucketKeyValue.PASSIVE, null, 2)), false, new in.swiggy.android.tejas.feature.tracking.a(25)), "null", null), nVar.e(), uIType == UIType.SWIGGY_AI ? in.swiggy.android.dls.filterchip.inline.UIType.SWIGGY_AI : in.swiggy.android.dls.filterchip.inline.UIType.DEFAULT, new in.swiggy.android.tejas.feature.tracking.a(26), 4);
        }
        return new p(new in.swiggy.android.dls.filterchip.inline.a(nVar.g()), nVar.e(), uIType == UIType.SWIGGY_AI ? in.swiggy.android.dls.filterchip.inline.UIType.SWIGGY_AI : in.swiggy.android.dls.filterchip.inline.UIType.DEFAULT, new in.swiggy.android.tejas.feature.tracking.a(27), 4);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String getId() {
        return this.f68478a.e();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean isChecked() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f68480d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f68479c;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean m() {
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        AnalyticsData analyticsData = this.f68484h;
        f2(analyticsData, analyticsData != null ? analyticsData.getImpressionObjectName() : null, new DiscoverySortInlineViewModel$onImpression$1(1, this.f68480d, in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0), false);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final void onClick() {
        super.onClick();
        this.f68485i.invoke();
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String r0() {
        return null;
    }
}
