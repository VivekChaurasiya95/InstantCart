package in.swiggy.android.tejas.feature.search.suggestionstooltip.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final a data;

    @NotNull
    private final String widgetId;

    public b(a aVar) {
        super(null, null, false, null, 15, null);
        this.data = aVar;
        this.widgetId = "null";
    }

    public final a a() {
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
