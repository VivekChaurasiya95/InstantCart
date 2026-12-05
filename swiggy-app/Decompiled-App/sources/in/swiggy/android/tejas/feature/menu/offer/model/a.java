package in.swiggy.android.tejas.feature.menu.offer.model;

import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.listing.habitforming.models.HabitMilestoneInfo;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {
    private final HabitMilestoneInfo habitMilestoneInfo;

    @NotNull
    private final List<c> info;
    private final SwiggyOneInfo swiggyOneInfo;

    public a(ArrayList arrayList, SwiggyOneInfo swiggyOneInfo, HabitMilestoneInfo habitMilestoneInfo) {
        this.info = arrayList;
        this.swiggyOneInfo = swiggyOneInfo;
        this.habitMilestoneInfo = habitMilestoneInfo;
    }

    public final HabitMilestoneInfo a() {
        return this.habitMilestoneInfo;
    }

    public final SwiggyOneInfo b() {
        return this.swiggyOneInfo;
    }

    public final List getInfo() {
        return this.info;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.info.size();
    }
}
