package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends z {
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41060d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TimelineState timelineState, in.swiggy.android.mvvm.services.k kVar) {
        super("item_info");
        timelineState.getClass();
        this.b = kVar;
        this.f41059c = new ObservableField();
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return this.f41060d > 0;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        ItemInfo itemInfo;
        ItemInfo itemInfo2;
        timelineState.getClass();
        MetaInfo meta = timelineState.getMeta();
        List itemList = null;
        List itemList2 = (meta == null || (itemInfo2 = meta.getItemInfo()) == null) ? null : itemInfo2.getItemList();
        if (itemList2 == null) {
            itemList2 = EmptyList.f87280a;
        }
        int size = itemList2.size();
        this.f41060d = size;
        MetaInfo meta2 = timelineState.getMeta();
        if (meta2 != null && (itemInfo = meta2.getItemInfo()) != null) {
            itemList = itemInfo.getItemList();
        }
        if (itemList == null) {
            itemList = EmptyList.f87280a;
        }
        List list = itemList;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((DashItem) it.next()).getName());
        }
        String strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
        this.f41059c.f(size + " " + this.b.j(in.swiggy.android.dash.k.itemCountPlural, size) + "  ·  " + strB0);
    }
}
