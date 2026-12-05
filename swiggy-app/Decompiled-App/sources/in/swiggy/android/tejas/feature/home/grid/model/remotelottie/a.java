package in.swiggy.android.tejas.feature.home.grid.model.remotelottie;

import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {

    @NotNull
    private final List<RemoteLottieEntity> info;

    @NotNull
    private final ItemStyle itemStyle;

    public a(ArrayList arrayList, ItemStyle itemStyle) {
        itemStyle.getClass();
        this.info = arrayList;
        this.itemStyle = itemStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.info, aVar.info) && Intrinsics.e(this.itemStyle, aVar.itemStyle);
    }

    public final List getInfo() {
        return this.info;
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }

    public final int hashCode() {
        return this.itemStyle.hashCode() + (this.info.hashCode() * 31);
    }

    public final String toString() {
        return "GridRemoteLottieSection(info=" + this.info + ", itemStyle=" + this.itemStyle + ")";
    }
}
