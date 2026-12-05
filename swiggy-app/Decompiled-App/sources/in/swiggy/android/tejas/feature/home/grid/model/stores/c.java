package in.swiggy.android.tejas.feature.home.grid.model.stores;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends GridWidgetItem {

    @NotNull
    private final List<h> info;

    public c(ArrayList arrayList) {
        this.info = arrayList;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }
}
