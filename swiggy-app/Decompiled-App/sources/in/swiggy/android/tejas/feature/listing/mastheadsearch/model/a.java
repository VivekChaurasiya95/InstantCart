package in.swiggy.android.tejas.feature.listing.mastheadsearch.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final ListingCardEntity<Object> data;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ListingCardEntity listingCardEntity) {
        super(null, null, false, null, 15, null);
        listingCardEntity.getClass();
        this.data = listingCardEntity;
        this.widgetId = "null";
    }

    public final ListingCardEntity a() {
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
