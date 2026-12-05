package in.swiggy.android.tejas.feature.search.suggestions.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ListingCardEntity {

    @NotNull
    private final b data;

    @NotNull
    private final String widgetId;

    public f(b bVar, AnalyticsData analyticsData, int i2) {
        super((i2 & 4) != 0 ? null : analyticsData, null, false, null, 14, null);
        this.data = bVar;
        this.widgetId = "null";
    }

    public final b a() {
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
