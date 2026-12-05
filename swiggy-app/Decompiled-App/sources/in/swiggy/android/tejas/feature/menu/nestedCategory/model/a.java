package in.swiggy.android.tejas.feature.menu.nestedCategory.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final in.swiggy.android.tejas.feature.menu.itemcategory.models.c data;
    private final SeparatorStyle separatorStyle;

    @NotNull
    private final String widgetId;

    public a(in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVar, SeparatorStyle separatorStyle, String str) {
        super(null, null, false, null, 15, null);
        this.data = cVar;
        this.separatorStyle = separatorStyle;
        this.widgetId = str;
    }

    public static a a(a aVar, in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVar) {
        SeparatorStyle separatorStyle = aVar.separatorStyle;
        String str = aVar.widgetId;
        aVar.getClass();
        str.getClass();
        return new a(cVar, separatorStyle, str);
    }

    public final in.swiggy.android.tejas.feature.menu.itemcategory.models.c b() {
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
        return Intrinsics.e(this.data, aVar.data) && Intrinsics.e(this.separatorStyle, aVar.separatorStyle) && Intrinsics.e(this.widgetId, aVar.widgetId);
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
        in.swiggy.android.tejas.feature.menu.itemcategory.models.c cVar = this.data;
        SeparatorStyle separatorStyle = this.separatorStyle;
        String str = this.widgetId;
        StringBuilder sb = new StringBuilder("MenuNestedCategoryEntity(data=");
        sb.append(cVar);
        sb.append(", separatorStyle=");
        sb.append(separatorStyle);
        sb.append(", widgetId=");
        return l.v(sb, str, ")");
    }
}
