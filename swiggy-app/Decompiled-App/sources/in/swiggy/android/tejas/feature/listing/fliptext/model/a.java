package in.swiggy.android.tejas.feature.listing.fliptext.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final FlipTextData data;

    @NotNull
    private final String widgetId;

    public a(FlipTextData flipTextData) {
        super(null, null, false, null, 15, null);
        this.data = flipTextData;
        this.widgetId = "null";
    }

    public final FlipTextData a() {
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
