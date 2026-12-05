package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements in.swiggy.android.widget.rig.compose.factory.f, in.swiggy.android.widget.horizontal.menu.item.compose.factory.f, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31573a;
    public final in.swiggy.android.listingkit.interfaces.x b;

    public j(in.swiggy.android.listingkit.interfaces.x xVar, int i2) {
        this.f31573a = i2;
        switch (i2) {
            case 1:
                xVar.getClass();
                this.b = xVar;
                break;
            default:
                xVar.getClass();
                this.b = xVar;
                break;
        }
    }

    @Override // in.swiggy.android.widget.rig.compose.factory.f
    public final void m(in.swiggy.android.widget.rig.compose.factory.g gVar) {
        switch (this.f31573a) {
            case 0:
                ListingMenuItem listingMenuItem = gVar.f77496a;
                Restaurant restaurant = gVar.b;
                AnalyticsData analyticsData = gVar.f77497c;
                HashMap map = gVar.f77498d;
                RequestContextMetadata requestContextMetadata = gVar.f77499e;
                Function0 aVar = gVar.f77502h;
                if (aVar == null) {
                    aVar = new in.swiggy.android.clusterwidget.themedrop.a(17);
                }
                Function0 function0 = aVar;
                this.b.t(listingMenuItem, requestContextMetadata, analyticsData, gVar.f77500f, restaurant, map, function0, gVar.f77501g);
                break;
            default:
                ListingMenuItem listingMenuItem2 = gVar.f77496a;
                Restaurant restaurant2 = gVar.b;
                AnalyticsData analyticsData2 = gVar.f77497c;
                HashMap map2 = gVar.f77498d;
                RequestContextMetadata requestContextMetadata2 = gVar.f77499e;
                Function0 fVar = gVar.f77502h;
                if (fVar == null) {
                    fVar = new in.swiggy.android.dochatbot.viewmodels.f(29);
                }
                AnalyticsData analyticsData3 = gVar.f77500f;
                boolean z = gVar.f77501g;
                this.b.t(listingMenuItem2, requestContextMetadata2, analyticsData2, analyticsData3, restaurant2, map2, fVar, z);
                break;
        }
    }

    @Override // in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.g
    public final void o(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.h hVar) {
        switch (this.f31573a) {
            case 0:
                ListingMenuItem listingMenuItem = hVar.f73278a;
                Restaurant restaurant = hVar.b;
                AnalyticsData analyticsData = hVar.f73279c;
                HashMap map = hVar.f73280d;
                RequestContextMetadata requestContextMetadata = hVar.f73281e;
                AnalyticsData analyticsData2 = hVar.f73282f;
                boolean z = hVar.f73283g;
                this.b.t(listingMenuItem, requestContextMetadata, analyticsData, analyticsData2, restaurant, map, new in.swiggy.android.clusterwidget.themedrop.a(16), z);
                break;
            default:
                ListingMenuItem listingMenuItem2 = hVar.f73278a;
                Restaurant restaurant2 = hVar.b;
                AnalyticsData analyticsData3 = hVar.f73279c;
                HashMap map2 = hVar.f73280d;
                RequestContextMetadata requestContextMetadata2 = hVar.f73281e;
                in.swiggy.android.feature.collection.compose.a aVar = new in.swiggy.android.feature.collection.compose.a(0);
                this.b.t(listingMenuItem2, requestContextMetadata2, analyticsData3, hVar.f73282f, restaurant2, map2, aVar, hVar.f73283g);
                break;
        }
    }

    @Override // in.swiggy.android.widget.horizontal.menu.item.compose.factory.f
    public final void w(in.swiggy.android.widget.horizontal.menu.item.compose.factory.g gVar) {
        switch (this.f31573a) {
            case 0:
                ListingMenuItem listingMenuItem = gVar.f73146a;
                Restaurant restaurant = gVar.b;
                AnalyticsData analyticsData = gVar.f73147c;
                HashMap map = gVar.f73148d;
                RequestContextMetadata requestContextMetadata = gVar.f73149e;
                AnalyticsData analyticsData2 = gVar.f73150f;
                boolean z = gVar.f73151g;
                this.b.t(listingMenuItem, requestContextMetadata, analyticsData, analyticsData2, restaurant, map, new in.swiggy.android.clusterwidget.themedrop.a(16), z);
                break;
            default:
                ListingMenuItem listingMenuItem2 = gVar.f73146a;
                Restaurant restaurant2 = gVar.b;
                AnalyticsData analyticsData3 = gVar.f73147c;
                HashMap map2 = gVar.f73148d;
                RequestContextMetadata requestContextMetadata2 = gVar.f73149e;
                in.swiggy.android.dochatbot.viewmodels.f fVar = new in.swiggy.android.dochatbot.viewmodels.f(28);
                this.b.t(listingMenuItem2, requestContextMetadata2, analyticsData3, gVar.f73150f, restaurant2, map2, fVar, gVar.f73151g);
                break;
        }
    }
}
