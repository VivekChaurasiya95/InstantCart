package in.swiggy.android.tejas.feature.order.history.transformer;

import com.swiggy.gandalf.widgets.v2.PastOrderCTA;
import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import com.swiggy.gandalf.widgets.v2.ProductOrderDetails;
import com.swiggy.gandalf.widgets.v2.ProductShipment;
import com.swiggy.gandalf.widgets.v2.RefundDetails;
import com.swiggy.gandalf.widgets.v2.RefundDetailsCTAMeta;
import com.swiggy.gandalf.widgets.v2.RefundStatus;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c shipmentTransformer;

    public d(f fVar) {
        this.shipmentTransformer = fVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RefundStatus refund_status;
        ProductOrderDetails productOrderDetails = (ProductOrderDetails) obj;
        productOrderDetails.getClass();
        String order_id = productOrderDetails.getOrder_id();
        String ordered_time = productOrderDetails.getOrdered_time();
        String title = productOrderDetails.getTitle();
        String subtitle = productOrderDetails.getSubtitle();
        String total_amount = productOrderDetails.getTotal_amount();
        List<ProductShipment> shipments = productOrderDetails.getShipments();
        ArrayList arrayList = new ArrayList(b0.q(shipments, 10));
        Iterator<T> it = shipments.iterator();
        while (it.hasNext()) {
            h.c cVar = (h.c) this.shipmentTransformer.transform((ProductShipment) it.next());
            if (cVar == null) {
                cVar = new h.c(null, null, null, null, null, null, 255);
            }
            arrayList.add(cVar);
        }
        RefundDetails refund_details = productOrderDetails.getRefund_details();
        if (refund_details == null || (refund_status = refund_details.getRefund_status()) == null) {
            refund_status = RefundStatus.REFUND_STATUS_INVALID.INSTANCE;
        }
        RefundStatus refundStatus = refund_status;
        ArrayList<PastOrderCTA> arrayListG0 = CollectionsKt.G0(productOrderDetails.getActions());
        ArrayList arrayList2 = new ArrayList(b0.q(arrayListG0, 10));
        for (PastOrderCTA pastOrderCTA : arrayListG0) {
            PastOrderCTAEnum type = pastOrderCTA.getType();
            int priority = pastOrderCTA.getPriority();
            String title2 = pastOrderCTA.getTitle();
            String sub_title = pastOrderCTA.getSub_title();
            String super_script_text = pastOrderCTA.getSuper_script_text();
            boolean is_enabled = pastOrderCTA.getIs_enabled();
            String link = pastOrderCTA.getLink();
            RefundDetailsCTAMeta refund_details_meta = pastOrderCTA.getRefund_details_meta();
            ProductOrderDetails productOrderDetails2 = productOrderDetails;
            arrayList2.add(new in.swiggy.android.tejas.feature.order.history.model.a(type, priority, title2, sub_title, super_script_text, is_enabled, link, refund_details_meta != null ? new in.swiggy.android.tejas.feature.order.history.model.b.c(refund_details_meta.getComposite_refund_id()) : null));
            productOrderDetails = productOrderDetails2;
        }
        ProductOrderDetails productOrderDetails3 = productOrderDetails;
        boolean is_active = productOrderDetails3.getIs_active();
        List<PastOrderCTA> actions = productOrderDetails3.getActions();
        boolean z = true;
        if (!(actions instanceof Collection) || !actions.isEmpty()) {
            Iterator<T> it2 = actions.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.e(((PastOrderCTA) it2.next()).getType(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_HELP.INSTANCE)) {
                    z = false;
                    break;
                }
            }
        }
        return new in.swiggy.android.tejas.oldapi.models.order.f(order_id, productOrderDetails3.getOffset_timestamp(), ordered_time, title, subtitle, total_amount, arrayList, refundStatus, arrayList2, is_active, z, productOrderDetails3.getOrder_status());
    }
}
