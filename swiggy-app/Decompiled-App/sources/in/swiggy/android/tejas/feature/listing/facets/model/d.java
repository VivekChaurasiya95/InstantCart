package in.swiggy.android.tejas.feature.listing.facets.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity {

    @NotNull
    private final Facet data;
    private boolean isSelected;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Facet facet, AnalyticsData analyticsData, String str) {
        super(analyticsData, null, false, null, 14, null);
        facet.getClass();
        str.getClass();
        this.data = facet;
        this.widgetId = str;
    }

    public final Facet a() {
        return this.data;
    }

    public final boolean b() {
        return this.isSelected;
    }

    public final void c(boolean z) {
        this.isSelected = z;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
