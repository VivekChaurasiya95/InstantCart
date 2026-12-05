package in.swiggy.android.tejas.feature.restaurant.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends ListingCardEntity {

    @NotNull
    private final k data;

    @NotNull
    private final String widgetId;

    public j(k kVar) {
        super(null, null, false, null, 15, null);
        this.data = kVar;
        this.widgetId = "null";
    }

    public final k a() {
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
