package in.swiggy.android.tejas.feature.listing.removefilter.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends ListingCardEntity {

    @NotNull
    private final j data;

    @NotNull
    private final String widgetId;

    public i(j jVar, AnalyticsData analyticsData) {
        super(analyticsData, null, false, null, 14, null);
        this.data = jVar;
        this.widgetId = "null";
    }

    public final j a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
