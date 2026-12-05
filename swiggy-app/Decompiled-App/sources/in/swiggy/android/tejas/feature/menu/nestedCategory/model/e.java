package in.swiggy.android.tejas.feature.menu.nestedCategory.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ListingCardEntity {

    @NotNull
    private final d data;
    private final SeparatorStyle separatorStyle;

    @NotNull
    private final String widgetId;

    public e(d dVar, SeparatorStyle separatorStyle, String str) {
        super(null, null, false, null, 15, null);
        this.data = dVar;
        this.separatorStyle = separatorStyle;
        this.widgetId = str;
    }

    public static e a(e eVar, d dVar) {
        SeparatorStyle separatorStyle = eVar.separatorStyle;
        String str = eVar.widgetId;
        eVar.getClass();
        str.getClass();
        return new e(dVar, separatorStyle, str);
    }

    public final d b() {
        return this.data;
    }

    public final SeparatorStyle c() {
        return this.separatorStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.data, eVar.data) && Intrinsics.e(this.separatorStyle, eVar.separatorStyle) && Intrinsics.e(this.widgetId, eVar.widgetId);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final String getWidgetId() {
        return this.widgetId;
    }

    public final int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        SeparatorStyle separatorStyle = this.separatorStyle;
        return this.widgetId.hashCode() + ((iHashCode + (separatorStyle == null ? 0 : separatorStyle.hashCode())) * 31);
    }

    public final String toString() {
        d dVar = this.data;
        SeparatorStyle separatorStyle = this.separatorStyle;
        String str = this.widgetId;
        StringBuilder sb = new StringBuilder("MenuNestedCategoryItemEntity(data=");
        sb.append(dVar);
        sb.append(", separatorStyle=");
        sb.append(separatorStyle);
        sb.append(", widgetId=");
        return l.v(sb, str, ")");
    }
}
