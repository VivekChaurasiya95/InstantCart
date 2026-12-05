package in.swiggy.android.tejas.feature.listing.restaurantcollection.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final RestaurantCollectionCtaItem data;

    public a(RestaurantCollectionCtaItem restaurantCollectionCtaItem, AnalyticsData analyticsData) {
        super(analyticsData, null, false, null, 14, null);
        this.data = restaurantCollectionCtaItem;
    }

    public final RestaurantCollectionCtaItem a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
