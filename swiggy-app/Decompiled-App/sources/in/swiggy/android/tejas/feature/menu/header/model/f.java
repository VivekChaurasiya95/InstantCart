package in.swiggy.android.tejas.feature.menu.header.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ListingCardEntity {

    @NotNull
    private final e data;

    @NotNull
    private String widgetId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, String str) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.data = eVar;
        this.widgetId = str;
    }

    public final e a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.data, fVar.data) && Intrinsics.e(this.widgetId, fVar.widgetId);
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
        return "MenuHeaderEntity(data=" + this.data + ", widgetId=" + this.widgetId + ")";
    }
}
