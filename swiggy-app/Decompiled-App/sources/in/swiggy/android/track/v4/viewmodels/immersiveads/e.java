package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.feature.listing.doubleverifytracker.model.ThirdPartyAdsTracker;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f67535a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f67538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f67539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn_common.helpers.d f67540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f67541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LiveData f67542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f67543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f67544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f67545l = new ObservableField(Float.valueOf(16.0f));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f67546m = new ObservableField(200);
    public final ObservableField n = new ObservableField(0);

    public e(int i2, Object obj, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.mvvm.services.k kVar, int i3, String str, in.swiggy.android.mxn_common.helpers.d dVar, n nVar, LiveData liveData, boolean z, int i4) {
        this.f67535a = i2;
        this.b = obj;
        this.f67536c = aVar;
        this.f67537d = kVar;
        this.f67538e = i3;
        this.f67539f = str;
        this.f67540g = dVar;
        this.f67541h = nVar;
        this.f67542i = liveData;
        this.f67543j = i4;
        this.f67544k = new ObservableBoolean(z);
    }

    public abstract Integer a();

    public abstract String b();

    public abstract String c();

    public abstract boolean d();

    public final void e(String str) {
        in.swiggy.android.track.v4.navigation.a.b(this.f67536c, str, null, 6);
        f();
    }

    public final void f() {
        String pixelClickUrl;
        n nVar = this.f67541h;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
        Object obj = this.b;
        boolean z = obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b;
        int i2 = this.f67535a;
        int i3 = this.f67538e;
        String str = this.f67539f;
        if (z || (obj instanceof VideoCard) || (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) || (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a)) {
            aVar.d(nVar.p("click-banner-button", obj, i2, i3, str, null));
        }
        ThirdPartyAdsTracker thirdPartyAdsTrackerO = n.o(obj);
        if (thirdPartyAdsTrackerO == null || (pixelClickUrl = thirdPartyAdsTrackerO.getPixelClickUrl()) == null) {
            return;
        }
        this.f67540g.b(pixelClickUrl, n.k(obj), n.t(obj));
    }

    public final void g(boolean z) {
        String strN;
        String context;
        String strN2;
        String context2;
        String strN3;
        String context3;
        String strN4;
        String context4;
        String pixelSeenImpressionUrl;
        n nVar = this.f67541h;
        nVar.getClass();
        Object obj = this.b;
        ThirdPartyAdsTracker thirdPartyAdsTrackerO = n.o(obj);
        if (thirdPartyAdsTrackerO != null && (pixelSeenImpressionUrl = thirdPartyAdsTrackerO.getPixelSeenImpressionUrl()) != null) {
            this.f67540g.c(pixelSeenImpressionUrl, n.k(obj), n.t(obj));
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
        boolean z2 = obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b;
        int i2 = this.f67535a;
        int i3 = this.f67538e;
        String str = this.f67539f;
        LiveData liveData = this.f67542i;
        if (z2) {
            in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b bVar = (in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b) obj;
            AnalyticsData analyticsDataC = bVar.c();
            if (analyticsDataC == null || (context4 = analyticsDataC.getContext()) == null) {
                strN4 = null;
            } else {
                strN4 = n.n(n.w(context4, z), Intrinsics.e(liveData != null ? (Boolean) liveData.getValue() : null, Boolean.TRUE));
            }
            in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) nVar.b;
            AnalyticsData analyticsDataC2 = bVar.c();
            String screenName = analyticsDataC2 != null ? analyticsDataC2.getScreenName() : null;
            AnalyticsData analyticsDataC3 = bVar.c();
            String value = analyticsDataC3 != null ? analyticsDataC3.getValue() : null;
            AnalyticsData analyticsDataC4 = bVar.c();
            in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(screenName, "impression-image-card-item", value, i2, strN4, nVar.q(str, i3, n.g(bVar), analyticsDataC4 != null ? analyticsDataC4.getExtraData() : null));
            cVarS.getClass();
            aVar.a(cVarS);
            aVar.a(nVar.p("impression-banner-button", obj, i2, i3, str, liveData != null ? (Boolean) liveData.getValue() : null));
            return;
        }
        if (obj instanceof VideoCard) {
            VideoCard videoCard = (VideoCard) obj;
            AnalyticsData analytics = videoCard.getAnalytics();
            if (analytics == null || (context3 = analytics.getContext()) == null) {
                strN3 = null;
            } else {
                strN3 = n.n(n.w(context3, z), Intrinsics.e(liveData != null ? (Boolean) liveData.getValue() : null, Boolean.TRUE));
            }
            in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) nVar.b;
            AnalyticsData analytics2 = videoCard.getAnalytics();
            String screenName2 = analytics2 != null ? analytics2.getScreenName() : null;
            AnalyticsData analytics3 = videoCard.getAnalytics();
            String value2 = analytics3 != null ? analytics3.getValue() : null;
            AnalyticsData analytics4 = videoCard.getAnalytics();
            in.swiggy.android.analytics.gtm.c cVarS2 = aVar3.s(screenName2, "impression-image-card-item", value2, i2, strN3, nVar.q(str, i3, n.g(videoCard), analytics4 != null ? analytics4.getExtraData() : null));
            cVarS2.getClass();
            aVar.a(cVarS2);
            aVar.a(nVar.p("impression-banner-button", obj, i2, i3, str, liveData != null ? (Boolean) liveData.getValue() : null));
            return;
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) {
            in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c cVar = (in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c) obj;
            AnalyticsData analyticsDataB = cVar.b();
            if (analyticsDataB == null || (context2 = analyticsDataB.getContext()) == null) {
                strN2 = null;
            } else {
                strN2 = n.n(n.w(context2, z), Intrinsics.e(liveData != null ? (Boolean) liveData.getValue() : null, Boolean.TRUE));
            }
            in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) nVar.b;
            AnalyticsData analyticsDataB2 = cVar.b();
            String screenName3 = analyticsDataB2 != null ? analyticsDataB2.getScreenName() : null;
            AnalyticsData analyticsDataB3 = cVar.b();
            String value3 = analyticsDataB3 != null ? analyticsDataB3.getValue() : null;
            AnalyticsData analyticsDataB4 = cVar.b();
            in.swiggy.android.analytics.gtm.c cVarS3 = aVar4.s(screenName3, "impression-immersive-banner", value3, i2, strN2, nVar.q(str, i3, n.g(cVar), analyticsDataB4 != null ? analyticsDataB4.getExtraData() : null));
            cVarS3.getClass();
            aVar.a(cVarS3);
            aVar.a(nVar.p("impression-banner-button", obj, i2, i3, str, liveData != null ? (Boolean) liveData.getValue() : null));
            return;
        }
        if (obj instanceof in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) {
            in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a aVar5 = (in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a) obj;
            AnalyticsData analyticsDataB5 = aVar5.b();
            if (analyticsDataB5 == null || (context = analyticsDataB5.getContext()) == null) {
                strN = null;
            } else {
                strN = n.n(n.w(context, z), Intrinsics.e(liveData != null ? (Boolean) liveData.getValue() : null, Boolean.TRUE));
            }
            in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) nVar.b;
            AnalyticsData analyticsDataB6 = aVar5.b();
            String screenName4 = analyticsDataB6 != null ? analyticsDataB6.getScreenName() : null;
            AnalyticsData analyticsDataB7 = aVar5.b();
            String value4 = analyticsDataB7 != null ? analyticsDataB7.getValue() : null;
            AnalyticsData analyticsDataB8 = aVar5.b();
            in.swiggy.android.analytics.gtm.c cVarS4 = aVar6.s(screenName4, "impression-immersive-banner", value4, i2, strN, nVar.q(str, i3, n.g(aVar5), analyticsDataB8 != null ? analyticsDataB8.getExtraData() : null));
            cVarS4.getClass();
            aVar.a(cVarS4);
            aVar.a(nVar.p("impression-banner-button", obj, i2, i3, str, liveData != null ? (Boolean) liveData.getValue() : null));
        }
    }

    public void h(float f2, int i2) {
    }

    public void i(int i2) {
        ObservableBoolean observableBoolean = this.f67544k;
        boolean z = observableBoolean.b;
        in.swiggy.android.mvvm.services.k kVar = this.f67537d;
        ObservableField observableField = this.f67546m;
        if (z) {
            observableField.f(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp) + i2));
        } else {
            observableField.f(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_112dp) + i2));
        }
        this.f67545l.f(Float.valueOf(i2 + (observableBoolean.b ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_31dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_11dp))));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
    }

    public void j(int i2) {
        in.swiggy.android.mvvm.services.k kVar = this.f67537d;
        this.n.f(Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_30dp) + kVar.p() + i2));
    }
}
