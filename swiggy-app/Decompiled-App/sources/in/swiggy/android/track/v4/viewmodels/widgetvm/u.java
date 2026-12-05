package in.swiggy.android.track.v4.viewmodels.widgetvm;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class u implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.faq.model.a f67791a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f67793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f67796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f67797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f67798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f67799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f67800k;

    public u(in.swiggy.android.tejas.feature.listing.faq.model.a aVar, int i2, String str, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.track.v4.navigation.a aVar3) {
        String context;
        String impressionObjectName;
        aVar.getClass();
        str.getClass();
        aVar2.getClass();
        dVar.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.f67791a = aVar;
        this.b = str;
        this.f67792c = aVar2;
        this.f67793d = dVar;
        this.f67794e = kVar;
        this.f67795f = aVar3;
        String strB = aVar.a().b();
        strB = strB == null ? "" : strB;
        this.f67796g = strB;
        this.f67797h = new ArrayList();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = aVar.getWidgetId();
        aVar4.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        this.f67798i = mapC;
        AnalyticsData analyticsData = aVar.getAnalyticsData();
        String str2 = (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? "impression-faq-details" : impressionObjectName;
        AnalyticsData analyticsData2 = aVar.getAnalyticsData();
        this.f67799j = new AnalyticsData(str, null, (analyticsData2 == null || (context = analyticsData2.getContext()) == null) ? strB : context, str2, null, Integer.valueOf(i2), null, mapC, 82, null);
        this.f67800k = new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.o.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.dls.h.corner_radius_large), in.swiggy.android.dls.cardcontainer.h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
        int i3 = 0;
        for (Object obj : aVar.a().a()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.listing.faq.model.b bVar = (in.swiggy.android.tejas.feature.listing.faq.model.b) obj;
            ArrayList arrayList = this.f67797h;
            String str3 = this.b;
            in.swiggy.android.analytics.interfaces.a aVar5 = this.f67792c;
            HashMap map = this.f67798i;
            in.swiggy.android.commonsui.view.fonts.d dVar2 = this.f67793d;
            in.swiggy.android.mvvm.services.k kVar2 = this.f67794e;
            in.swiggy.android.track.v4.navigation.a aVar6 = this.f67795f;
            AnalyticsData analyticsData3 = this.f67791a.getAnalyticsData();
            arrayList.add(new t(bVar, i3, str3, aVar5, map, dVar2, kVar2, aVar6, analyticsData3 != null ? analyticsData3.getClickObjectName() : null));
            i3 = i4;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f67792c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f67799j;
    }
}
