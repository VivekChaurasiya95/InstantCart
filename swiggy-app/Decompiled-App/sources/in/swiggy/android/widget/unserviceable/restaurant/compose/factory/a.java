package in.swiggy.android.widget.unserviceable.restaurant.compose.factory;

import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.h;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78960a;
    public final AnalyticsData b;

    public a(b bVar, in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar, h hVar) {
        this.f78960a = bVar.f78961a;
        AnalyticsData analyticsData = aVar.getAnalyticsData();
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(hVar.f69877a));
        } else {
            analyticsData = null;
        }
        this.b = analyticsData;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f78960a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.b;
    }
}
