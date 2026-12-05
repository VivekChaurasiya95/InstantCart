package in.swiggy.android.tejas.feature.discovery;

import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {

    @NotNull
    private final ItemCollectionModel data;
    private final ItemStyle style;

    @NotNull
    private final WidgetType widgetType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ItemCollectionModel itemCollectionModel, WidgetType widgetType, ItemStyle itemStyle) {
        super(null, null, false, null, 15, null);
        widgetType.getClass();
        this.data = itemCollectionModel;
        this.widgetType = widgetType;
        this.style = itemStyle;
    }

    public final ItemCollectionModel a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.data, cVar.data) && this.widgetType == cVar.widgetType && Intrinsics.e(this.style, cVar.style);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final WidgetType getWidgetType() {
        return this.widgetType;
    }

    public final int hashCode() {
        int iHashCode = (this.widgetType.hashCode() + (this.data.hashCode() * 31)) * 31;
        ItemStyle itemStyle = this.style;
        return iHashCode + (itemStyle == null ? 0 : itemStyle.hashCode());
    }

    public final String toString() {
        return "ItemCollectionWidgetEntity(data=" + this.data + ", widgetType=" + this.widgetType + ", style=" + this.style + ")";
    }
}
