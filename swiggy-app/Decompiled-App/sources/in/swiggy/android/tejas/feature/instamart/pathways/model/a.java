package in.swiggy.android.tejas.feature.instamart.pathways.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final PathwayData data;

    public a(PathwayData pathwayData, AnalyticsData analyticsData) {
        super(analyticsData, null, false, null, 14, null);
        this.data = pathwayData;
    }

    public final PathwayData a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
