package in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {

    @NotNull
    private final List<c> info;

    @NotNull
    private final ItemStyle style;

    public a(ArrayList arrayList, ItemStyle itemStyle) {
        this.info = arrayList;
        this.style = itemStyle;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        Iterator<c> it = this.info.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (!StringsKt.T(it.next().a().d())) {
                i2++;
            }
        }
        return i2;
    }

    public final ItemStyle getStyle() {
        return this.style;
    }
}
