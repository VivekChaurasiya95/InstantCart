package in.swiggy.android.tejas.feature.listing.rdg.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.listing.trackImmersiveAds.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {

    @NotNull
    private final f data;

    @NotNull
    private final String widgetId;

    public c(f fVar) {
        super(null, null, false, null, 15, null);
        this.data = fVar;
        this.widgetId = "null";
    }

    public final f a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
