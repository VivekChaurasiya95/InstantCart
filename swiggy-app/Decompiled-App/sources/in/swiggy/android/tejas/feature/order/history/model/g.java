package in.swiggy.android.tejas.feature.order.history.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends ListingCardEntity {

    @NotNull
    private final in.swiggy.android.tejas.oldapi.models.order.f data;

    @NotNull
    private final String widgetId;

    public g(in.swiggy.android.tejas.oldapi.models.order.f fVar) {
        super(null, null, false, null, 15, null);
        this.data = fVar;
        this.widgetId = "null";
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
