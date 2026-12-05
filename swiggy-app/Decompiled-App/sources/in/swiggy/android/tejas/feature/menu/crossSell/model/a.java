package in.swiggy.android.tejas.feature.menu.crossSell.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final c data;

    @NotNull
    private final String widgetId;

    @NotNull
    private final WidgetType widgetType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, String str, WidgetType widgetType) {
        super(null, null, false, null, 15, null);
        cVar.getClass();
        widgetType.getClass();
        this.data = cVar;
        this.widgetId = str;
        this.widgetType = widgetType;
    }

    public static a a(a aVar, c cVar) {
        String str = aVar.widgetId;
        WidgetType widgetType = aVar.widgetType;
        aVar.getClass();
        str.getClass();
        widgetType.getClass();
        return new a(cVar, str, widgetType);
    }

    public final c b() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.data, aVar.data) && Intrinsics.e(this.widgetId, aVar.widgetId) && this.widgetType == aVar.widgetType;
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

    public final int hashCode() {
        return this.widgetType.hashCode() + w.b(this.data.hashCode() * 31, 31, this.widgetId);
    }

    public final String toString() {
        return "MenuCrossSellEntity(data=" + this.data + ", widgetId=" + this.widgetId + ", widgetType=" + this.widgetType + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this((c) null, (WidgetType) (0 == true ? 1 : 0), 7);
    }

    public /* synthetic */ a(c cVar, WidgetType widgetType, int i2) {
        this((i2 & 1) != 0 ? new c(0) : cVar, "null", (i2 & 4) != 0 ? WidgetType.INVALID : widgetType);
    }
}
