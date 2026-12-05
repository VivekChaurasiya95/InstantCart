package in.swiggy.android.commonapp.search.compose.result.filters;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31524a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31525c;

    public d(io.ktor.client.plugins.api.c cVar, in.swiggy.android.compose.search.result.filters.b bVar) {
        this.f31524a = ((in.swiggy.android.smart_filters.g) cVar.b).c();
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar = bVar.f36679e.s;
        this.b = aVar != null ? new AnalyticsData(aVar.f70633a, aVar.f70635d, aVar.f70637f, aVar.b, aVar.f70634c, aVar.f70636e, null, aVar.f70638g, 64, null) : null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = this.b;
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        if (this.f31525c) {
            cVar.f30021g = "click-facet-deselection";
        }
        return cVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f31524a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        this.f31525c = true;
        super.onClick();
    }
}
