package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f67635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f67639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f67640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f67641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f67642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f67643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f67644m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public boolean p;
    public String q;

    public a(String str, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.track.v4.navigation.a aVar2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        str.getClass();
        aVar2.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f67635d = str;
        this.f67636e = aVar;
        this.f67637f = aVar2;
        this.f67638g = cVar;
        this.f67639h = new ObservableField();
        this.f67640i = new ObservableField();
        this.f67641j = new ObservableField();
        this.f67642k = new ObservableField();
        this.f67643l = new ObservableField();
        this.f67644m = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_38dp);
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.n = mutableLiveData;
        this.o = mutableLiveData;
        this.q = "-";
    }

    public final MutableLiveData R3() {
        return this.o;
    }

    public final void S3(in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a aVar, String str) {
        String screenName;
        String impressionObjectName;
        String context;
        CTAInfo cTAInfoB;
        MetaInfo metaInfo;
        this.q = str;
        if (aVar == null) {
            this.p = false;
        }
        this.f67639h.f(aVar);
        this.f67640i.f(aVar != null ? aVar.d() : null);
        this.f67641j.f(aVar != null ? aVar.f() : null);
        this.f67642k.f(aVar != null ? aVar.e() : null);
        this.f67643l.f(in.swiggy.android.commons.utils.contextservice.c.l(this.f67638g, this.f67644m, -1, (aVar == null || (cTAInfoB = aVar.b()) == null || (metaInfo = cTAInfoB.getMetaInfo()) == null) ? null : metaInfo.getCtaImage(), null, 56));
        this.n.setValue(Boolean.valueOf(aVar != null));
        if (aVar == null || this.p) {
            return;
        }
        AnalyticsData analyticsDataC = aVar.c();
        if (analyticsDataC == null || (screenName = analyticsDataC.getScreenName()) == null) {
            screenName = this.f67635d;
        }
        String str2 = screenName;
        AnalyticsData analyticsDataC2 = aVar.c();
        if (analyticsDataC2 == null || (impressionObjectName = analyticsDataC2.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-image-card-bottom-strip";
        }
        String str3 = impressionObjectName;
        AnalyticsData analyticsDataC3 = aVar.c();
        String value = analyticsDataC3 != null ? analyticsDataC3.getValue() : null;
        AnalyticsData analyticsDataC4 = aVar.c();
        if (analyticsDataC4 == null || (context = analyticsDataC4.getContext()) == null) {
            context = "-";
        }
        String str4 = context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str5 = this.q;
        AnalyticsData analyticsDataC5 = aVar.c();
        LinkedHashMap linkedHashMapH = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.h(aVar2, str5, analyticsDataC5 != null ? analyticsDataC5.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f67636e;
        aVar3.a(aVar3.s(str2, str3, value, 9999, str4, linkedHashMapH));
        this.p = true;
    }
}
