package in.swiggy.android.tejas.im.topPicks;

import com.swiggy.im.v1.TopPicksCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends GridWidgetItem {

    @NotNull
    private final List<in.swiggy.android.tejas.im.analytics.c> data;

    @NotNull
    private final TopPicksCard.ViewType viewType;

    public c(ArrayList arrayList, TopPicksCard.ViewType viewType) {
        viewType.getClass();
        this.data = arrayList;
        this.viewType = viewType;
    }

    public final List a() {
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
        return Intrinsics.e(this.data, cVar.data) && Intrinsics.e(this.viewType, cVar.viewType);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.data.size();
    }

    public final int hashCode() {
        return this.viewType.hashCode() + (this.data.hashCode() * 31);
    }

    public final String toString() {
        return "TopPicksSection(data=" + this.data + ", viewType=" + this.viewType + ")";
    }
}
