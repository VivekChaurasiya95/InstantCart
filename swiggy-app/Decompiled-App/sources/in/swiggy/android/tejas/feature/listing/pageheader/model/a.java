package in.swiggy.android.tejas.feature.listing.pageheader.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final GridHeaderData data;

    @NotNull
    private final String widgetId;

    public a(GridHeaderData gridHeaderData) {
        super(null, null, false, null, 15, null);
        this.data = gridHeaderData;
        this.widgetId = "null";
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final GridHeaderData getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
