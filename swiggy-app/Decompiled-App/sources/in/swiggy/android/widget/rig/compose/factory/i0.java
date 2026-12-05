package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i0 implements in.swiggy.android.widget.compact.item.compose.factory.c, in.swiggy.android.widget.compact.item.compose.factory.g, in.swiggy.android.widget.compact.item.v2.compose.factory.d, in.swiggy.android.widget.compact.item.v2.compose.factory.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77514a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ i0(k0 k0Var, int i2) {
        this.f77514a = i2;
        this.b = k0Var;
    }

    @Override // in.swiggy.android.widget.compact.item.compose.factory.g, in.swiggy.android.widget.compact.item.v2.compose.factory.g
    public void a(HashMap map) {
        int i2 = this.f77514a;
        k0 k0Var = this.b;
        switch (i2) {
            case 1:
                in.swiggy.android.listingkit.interfaces.k.v(k0Var.f77530k, "web_cart", null, map, 2);
                break;
            default:
                in.swiggy.android.listingkit.interfaces.k.v(k0Var.f77530k, "web_cart", null, map, 2);
                break;
        }
    }

    @Override // in.swiggy.android.widget.compact.item.compose.factory.c
    public void b(in.swiggy.android.widget.compact.item.compose.factory.d dVar) {
        k kVar = this.b.f77531l;
        ListingMenuItem listingMenuItem = dVar.f69667a;
        Restaurant restaurant = dVar.b;
        AnalyticsData analyticsData = dVar.f69668c;
        HashMap map = dVar.f69669d;
        RequestContextMetadata requestContextMetadata = dVar.f69670e;
        restaurant.getClass();
        g0 g0Var = kVar.f77520a;
        m mVar = kVar.b;
        if (((Boolean) g0Var.f77505c.invoke()).booleanValue()) {
            mVar.p.m(new g(listingMenuItem, requestContextMetadata, analyticsData, null, restaurant, map, null, false));
        }
    }

    @Override // in.swiggy.android.widget.compact.item.v2.compose.factory.d
    public void c(in.swiggy.android.widget.compact.item.v2.compose.factory.e eVar) {
        k kVar = this.b.f77531l;
        ListingMenuItem listingMenuItem = eVar.f69763a;
        Restaurant restaurant = eVar.b;
        AnalyticsData analyticsData = eVar.f69764c;
        HashMap map = eVar.f69765d;
        RequestContextMetadata requestContextMetadata = eVar.f69766e;
        restaurant.getClass();
        g0 g0Var = kVar.f77520a;
        m mVar = kVar.b;
        if (((Boolean) g0Var.f77505c.invoke()).booleanValue()) {
            mVar.p.m(new g(listingMenuItem, requestContextMetadata, analyticsData, null, restaurant, map, null, false));
        }
    }
}
