package in.swiggy.android.tejas.feature.listing.cta.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final in.swiggy.android.tejas.feature.restaurant.model.a data;

    @NotNull
    private final String widgetId;

    public a(in.swiggy.android.tejas.feature.restaurant.model.a aVar) {
        super(null, null, false, null, 15, null);
        this.data = aVar;
        this.widgetId = "null";
    }

    public final in.swiggy.android.tejas.feature.restaurant.model.a a() {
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
