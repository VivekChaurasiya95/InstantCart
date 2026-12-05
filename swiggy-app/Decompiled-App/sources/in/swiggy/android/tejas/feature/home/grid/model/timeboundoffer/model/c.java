package in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {

    @NotNull
    private final b data;

    @NotNull
    private final OfferBannerType offerBannerType;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, OfferBannerType offerBannerType) {
        super(null, null, false, null, 14, null);
        offerBannerType.getClass();
        this.data = bVar;
        this.offerBannerType = offerBannerType;
        this.widgetId = "null";
    }

    public final b a() {
        return this.data;
    }

    public final OfferBannerType b() {
        return this.offerBannerType;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
