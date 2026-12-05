package in.swiggy.android.tejas.feature.menu.freebieItem.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private a data;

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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.data, bVar.data) && Intrinsics.e(this.widgetId, bVar.widgetId);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int hashCode() {
        return this.widgetId.hashCode() + (this.data.hashCode() * 31);
    }

    public final String toString() {
        return "MenuFreebieItemEntity(data=" + this.data + ", widgetId=" + this.widgetId + ")";
    }
}
