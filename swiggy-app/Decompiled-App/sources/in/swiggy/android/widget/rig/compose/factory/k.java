package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f77520a;
    public final /* synthetic */ m b;

    public /* synthetic */ k(g0 g0Var, m mVar) {
        this.f77520a = g0Var;
        this.b = mVar;
    }

    @Override // in.swiggy.android.widget.rig.compose.factory.f
    public final void m(g gVar) {
        g0 g0Var = this.f77520a;
        if (((Boolean) g0Var.f77505c.invoke()).booleanValue()) {
            f fVar = this.b.p;
            Function0 function0 = gVar.f77502h;
            in.swiggy.android.widget.menu.filter.badge.compose.b bVar = function0 != null ? new in.swiggy.android.widget.menu.filter.badge.compose.b(10, g0Var, function0) : null;
            ListingMenuItem listingMenuItem = gVar.f77496a;
            Restaurant restaurant = gVar.b;
            AnalyticsData analyticsData = gVar.f77497c;
            HashMap map = gVar.f77498d;
            RequestContextMetadata requestContextMetadata = gVar.f77499e;
            AnalyticsData analyticsData2 = gVar.f77500f;
            boolean z = gVar.f77501g;
            listingMenuItem.getClass();
            restaurant.getClass();
            fVar.m(new g(listingMenuItem, requestContextMetadata, analyticsData, analyticsData2, restaurant, map, bVar, z));
        }
    }
}
