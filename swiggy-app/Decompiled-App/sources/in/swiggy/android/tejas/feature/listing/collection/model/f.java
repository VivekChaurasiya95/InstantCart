package in.swiggy.android.tejas.feature.listing.collection.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ListingCardEntity {

    @NotNull
    private final e data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, AnalyticsData analyticsData, String str) {
        super(analyticsData, null, false, null, 14, null);
        str.getClass();
        this.data = eVar;
        this.widgetId = str;
    }

    public final e a() {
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
