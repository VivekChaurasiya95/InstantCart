package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends p {
    public final String C2;
    public final AnalyticsData D2;
    public final float E2;
    public Integer F2;
    public int G2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(RestaurantEntity restaurantEntity, kotlin.jvm.functions.c cVar, String str, int i2, int i3, int i4, boolean z, String str2, String str3, String str4, String str5, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar) {
        String requestId;
        super(restaurantEntity, null, null, str2, null, z, 0L, null, null, aVar, 896);
        restaurantEntity.getClass();
        str.getClass();
        str2.getClass();
        aVar.getClass();
        this.C2 = str3;
        String str6 = restaurantEntity.getData().mId;
        int i5 = i2 + 1;
        CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
        String strT = in.swiggy.android.swiggylynx.utils.f.t(collectionMetadata != null ? collectionMetadata.getTheme() : null, str);
        String strA = restaurantEntity.getData().a();
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        new in.swiggy.android.analytics.attribution.b(str2, "restaurant", str6, "inline_collection", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(i5), null, strA, strT, null, null, null, str5 == null ? "null" : str5, (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) ? str4 : requestId, null, null, null, 14795), 32);
        String str7 = restaurantEntity.getData().adTrackingID;
        str7.getClass();
        String strJ = in.swiggy.android.feature.egregiouscart.d.j(str7, "impression-collection-restaurant-item");
        String str8 = restaurantEntity.getData().adTrackingID;
        str8.getClass();
        String strJ2 = in.swiggy.android.feature.egregiouscart.d.j(str8, "click-collection-restaurant-item");
        String str9 = restaurantEntity.getData().adTrackingID;
        str9.getClass();
        CollectionMetadata collectionMetadata2 = restaurantEntity.getCollectionMetadata();
        String strK = in.swiggy.android.feature.egregiouscart.d.k(str9, in.swiggy.android.swiggylynx.utils.f.t(collectionMetadata2 != null ? collectionMetadata2.getTheme() : null, str));
        String str10 = restaurantEntity.getData().mId;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata2 = restaurantEntity.getContextMetadata();
        String requestId2 = (contextMetadata2 == null || (requestId2 = contextMetadata2.getRequestId()) == null) ? str4 : requestId2;
        aVar2.getClass();
        this.D2 = new AnalyticsData(str2, str10, strK, strJ, strJ2, Integer.valueOf(i5), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, str5), 64, null);
        this.E2 = (i3 == 1 || (i2 >= (i3 + (-1)) * i4)) ? 100.0f : 90.0f;
        this.F2 = 0;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p
    public final void T0() {
        super.T0();
        init();
        this.F2 = new androidx.dynamicanimation.animation.g(this.E2, ((in.swiggy.android.commons.utils.contextservice.b) this.n).b.d()).a();
        this.G2 = this.o.n(in.swiggy.android.commonsui.ui.g.dimen_196dp);
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p
    public final boolean V0() {
        return false;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.p, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.D2;
    }
}
