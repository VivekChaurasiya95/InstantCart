package in.swiggy.android.tejas.commons.reminderWidgetV2.models;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends GridWidgetItem {

    @NotNull
    private final List<ReminderWidgetV2Entity> reminderNudgeList;

    @NotNull
    private final ItemStyle style;

    @NotNull
    private final String widgetId = "null";

    public e(ArrayList arrayList, ItemStyle itemStyle) {
        this.reminderNudgeList = arrayList;
        this.style = itemStyle;
    }

    public final List a() {
        return this.reminderNudgeList;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.reminderNudgeList.size();
    }

    public final ItemStyle getStyle() {
        return this.style;
    }
}
