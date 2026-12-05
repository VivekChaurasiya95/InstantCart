package in.swiggy.android.tejas.feature.listing.sharebutton.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final b data;

    @NotNull
    private final String widgetId;

    public a(b bVar) {
        super(null, null, false, null, 15, null);
        this.data = bVar;
        this.widgetId = "null";
    }

    public final b a() {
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
