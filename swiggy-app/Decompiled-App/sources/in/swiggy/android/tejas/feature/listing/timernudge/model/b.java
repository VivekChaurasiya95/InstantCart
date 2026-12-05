package in.swiggy.android.tejas.feature.listing.timernudge.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final a data;
    private final AnalyticsData mAnalyticsData;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, String str, AnalyticsData analyticsData) {
        super(analyticsData, null, false, null, 14, null);
        str.getClass();
        this.data = aVar;
        this.widgetId = str;
        this.mAnalyticsData = analyticsData;
    }

    public final a a() {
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
