package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49396a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f49397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f49399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f49400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f49401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f49402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f49403i;

    public l(in.swiggy.android.tejas.feature.listing.faq.model.a aVar, int i2, String str, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.listingkit.interfaces.k kVar2) {
        aVar.getClass();
        str.getClass();
        aVar2.getClass();
        dVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        this.f49396a = str;
        this.b = aVar2;
        this.f49397c = dVar;
        this.f49398d = kVar;
        this.f49399e = kVar2;
        String strB = aVar.a().b();
        String str2 = strB == null ? "" : strB;
        this.f49400f = str2;
        this.f49401g = new ArrayList();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        String widgetId = aVar.getWidgetId();
        aVar3.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        this.f49402h = mapC;
        this.f49403i = new AnalyticsData(str, null, str2, "impression-faq-widget", null, Integer.valueOf(i2), null, mapC, 82, null);
        int i3 = 0;
        for (Object obj : aVar.a().a()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            this.f49401g.add(new k((in.swiggy.android.tejas.feature.listing.faq.model.b) obj, i3, this.f49396a, this.b, this.f49402h, this.f49397c, this.f49398d, this.f49399e));
            i3 = i4;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f49403i;
    }
}
