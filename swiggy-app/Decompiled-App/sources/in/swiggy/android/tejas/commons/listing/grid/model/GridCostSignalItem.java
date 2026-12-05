package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridCostSignalItem;", "", "widgetId", "", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getWidgetId", "()Ljava/lang/String;", "getLink", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridCostSignalItem {

    @NotNull
    private final String link;

    @NotNull
    private final String widgetId;

    public GridCostSignalItem(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.widgetId = str;
        this.link = str2;
    }

    public static /* synthetic */ GridCostSignalItem copy$default(GridCostSignalItem gridCostSignalItem, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = gridCostSignalItem.widgetId;
        }
        if ((i2 & 2) != 0) {
            str2 = gridCostSignalItem.link;
        }
        return gridCostSignalItem.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final GridCostSignalItem copy(@NotNull String widgetId, @NotNull String link) {
        widgetId.getClass();
        link.getClass();
        return new GridCostSignalItem(widgetId, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridCostSignalItem)) {
            return false;
        }
        GridCostSignalItem gridCostSignalItem = (GridCostSignalItem) other;
        return Intrinsics.e(this.widgetId, gridCostSignalItem.widgetId) && Intrinsics.e(this.link, gridCostSignalItem.link);
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        return this.link.hashCode() + (this.widgetId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return l.q("GridCostSignalItem(widgetId=", this.widgetId, ", link=", this.link, ")");
    }
}
