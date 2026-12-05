package in.swiggy.android.track.v4.data.orderdetailssummarywidget.transformer;

import com.swiggy.gandalf.widgets.v2.OrderItemGroup;
import com.swiggy.gandalf.widgets.v2.TrackOrderItemsSummary;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.b;
import in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    public static d a(TrackOrderItemsSummary trackOrderItemsSummary) {
        b bVar;
        trackOrderItemsSummary.getClass();
        b bVar2 = null;
        if (trackOrderItemsSummary.equals(new TrackOrderItemsSummary(null, null, null, null, null, 31, null))) {
            return null;
        }
        String title = trackOrderItemsSummary.getTitle();
        List<OrderItemGroup> order_item_group = trackOrderItemsSummary.getOrder_item_group();
        ArrayList arrayList = new ArrayList();
        for (OrderItemGroup orderItemGroup : order_item_group) {
            if (Intrinsics.e(orderItemGroup, new OrderItemGroup(null, null, null, null, null, null, null, null, 255, null))) {
                bVar = bVar2;
            } else {
                String left_title_text = orderItemGroup.getLeft_title_text();
                String left_title_colour = orderItemGroup.getLeft_title_colour();
                String right_title_text = orderItemGroup.getRight_title_text();
                String right_title_colour = orderItemGroup.getRight_title_colour();
                String sub_title_text = orderItemGroup.getSub_title_text();
                String sub_title_colour = orderItemGroup.getSub_title_colour();
                List<OrderItemGroup.OrderItem> items = orderItemGroup.getItems();
                ArrayList arrayList2 = new ArrayList();
                for (OrderItemGroup.OrderItem orderItem : items) {
                    Object aVar = Intrinsics.e(orderItem, new OrderItemGroup.OrderItem(null, null, null, false, null, 31, null)) ? bVar2 : new in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.a(orderItem.getIcon_id(), orderItem.getItem_text(), orderItem.getPrice_text(), orderItem.getStrike_through());
                    if (aVar != null) {
                        arrayList2.add(aVar);
                    }
                    bVar2 = null;
                }
                bVar = new b(left_title_text, left_title_colour, right_title_text, right_title_colour, sub_title_text, sub_title_colour, CollectionsKt.E0(arrayList2));
            }
            if (bVar != null) {
                arrayList.add(bVar);
            }
            bVar2 = null;
        }
        return new d(new in.swiggy.android.track.v4.data.orderdetailssummarywidget.model.c(title, trackOrderItemsSummary.getLeft_footer_text(), trackOrderItemsSummary.getRight_footer_text(), CollectionsKt.E0(arrayList)));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((TrackOrderItemsSummary) obj);
    }
}
