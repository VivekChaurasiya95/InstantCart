package in.swiggy.android.tejas.feature.order.history.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ListingCardEntity {

    @NotNull
    private final Order data;

    @NotNull
    private final String widgetId;

    public e(Order order) {
        super(null, null, false, null, 15, null);
        this.data = order;
        this.widgetId = "null";
    }

    public final Order a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
