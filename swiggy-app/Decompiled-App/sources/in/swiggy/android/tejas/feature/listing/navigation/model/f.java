package in.swiggy.android.tejas.feature.listing.navigation.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ListingCardEntity {

    @NotNull
    private final e data;

    @NotNull
    private final String widgetId;

    public f(e eVar) {
        super(null, null, false, null, 15, null);
        this.data = eVar;
        this.widgetId = "null";
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
