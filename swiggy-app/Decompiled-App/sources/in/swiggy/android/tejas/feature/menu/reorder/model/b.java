package in.swiggy.android.tejas.feature.menu.reorder.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final a data;
    private final d header;

    @NotNull
    private final String widgetId;
    private final WidgetType widgetType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, a aVar, String str, WidgetType widgetType) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.header = dVar;
        this.data = aVar;
        this.widgetId = str;
        this.widgetType = widgetType;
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

    public final WidgetType getWidgetType() {
        return this.widgetType;
    }
}
