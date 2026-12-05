package in.swiggy.android.tejas.feature.menu.carousel.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {

    @NotNull
    private final a data;
    private final d header;

    @NotNull
    private final String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, d dVar, String str) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.data = aVar;
        this.header = dVar;
        this.widgetId = str;
    }

    public final a a() {
        return this.data;
    }

    public final d b() {
        return this.header;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }
}
