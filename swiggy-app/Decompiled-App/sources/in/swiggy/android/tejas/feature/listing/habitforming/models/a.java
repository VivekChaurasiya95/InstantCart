package in.swiggy.android.tejas.feature.listing.habitforming.models;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestonesWidget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final DiscoverMilestonesWidget data;

    @NotNull
    private String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(DiscoverMilestonesWidget discoverMilestonesWidget, String str) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.data = discoverMilestonesWidget;
        this.widgetId = str;
    }

    public final DiscoverMilestonesWidget a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
