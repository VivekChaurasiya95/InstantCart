package in.swiggy.android.tejas.feature.restaurant.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q extends ListingCardEntity {

    @NotNull
    private final t data;

    @NotNull
    private final String widgetId;

    public q(t tVar) {
        super(null, null, false, null, 15, null);
        this.data = tVar;
        this.widgetId = "null";
    }

    public final t a() {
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
