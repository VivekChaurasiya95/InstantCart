package in.swiggy.android.widget.griddishfirst;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.dishkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dishkit.interfaces.a f73060a;
    public final /* synthetic */ in.swiggy.android.dishkit.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f73061c;

    public d(in.swiggy.android.dishkit.interfaces.a aVar, e eVar) {
        this.b = aVar;
        this.f73061c = eVar;
        this.f73060a = aVar;
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        e eVar = this.f73061c;
        if (eVar.n) {
            dagger.a aVar = eVar.o;
            if (aVar == null) {
                Intrinsics.l("similarRestaurantsDriver");
                throw null;
            }
            in.swiggy.android.widget.commons.relevance.b bVar = (in.swiggy.android.widget.commons.relevance.b) aVar.get();
            bVar.f69626f.clear();
            bVar.f69624d = 0;
        }
        this.b.F(listingMenuItem, requestContextMetadata, analyticsData, analyticsData2, restaurant, map, function0, z);
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return this.f73060a.L2();
    }
}
