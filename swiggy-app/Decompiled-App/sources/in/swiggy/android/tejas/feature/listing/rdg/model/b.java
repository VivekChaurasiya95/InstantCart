package in.swiggy.android.tejas.feature.listing.rdg.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final RIGItem dishGroup;

    @NotNull
    private final String widgetId;

    @NotNull
    private final WidgetType widgetType;

    public b(RIGItem rIGItem, WidgetType widgetType, String str) {
        widgetType.getClass();
        this.dishGroup = rIGItem;
        this.widgetType = widgetType;
        this.widgetId = str;
    }

    public final RIGItem a() {
        return this.dishGroup;
    }

    public final String b() {
        return this.widgetId;
    }

    public final WidgetType c() {
        return this.widgetType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.dishGroup, bVar.dishGroup) && this.widgetType == bVar.widgetType && Intrinsics.e(this.widgetId, bVar.widgetId);
    }

    public final int hashCode() {
        return this.widgetId.hashCode() + ((this.widgetType.hashCode() + (this.dishGroup.hashCode() * 31)) * 31);
    }

    public final String toString() {
        RIGItem rIGItem = this.dishGroup;
        WidgetType widgetType = this.widgetType;
        String str = this.widgetId;
        StringBuilder sb = new StringBuilder("RDGItem(dishGroup=");
        sb.append(rIGItem);
        sb.append(", widgetType=");
        sb.append(widgetType);
        sb.append(", widgetId=");
        return l.v(sb, str, ")");
    }
}
