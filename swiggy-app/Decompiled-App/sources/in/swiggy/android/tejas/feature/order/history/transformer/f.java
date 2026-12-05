package in.swiggy.android.tejas.feature.order.history.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.gandalf.widgets.v2.OrderItem;
import com.swiggy.gandalf.widgets.v2.ProductShipment;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);
    private static final double DEFAULT_QUANTITY = 0.0d;

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ProductShipment productShipment = (ProductShipment) obj;
        productShipment.getClass();
        List<OrderItem> order_items = productShipment.getOrder_items();
        ArrayList arrayList = new ArrayList(b0.q(order_items, 10));
        for (OrderItem orderItem : order_items) {
            String name = orderItem.getName();
            Double dF = w.f(orderItem.getQuantity());
            arrayList.add(new in.swiggy.android.tejas.oldapi.models.order.e(name, dF != null ? dF.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        }
        return new h.c(productShipment.getOrder_id(), productShipment.getTitle(), productShipment.getBusiness_line(), productShipment.getOrder_status(), arrayList, productShipment.getSummary(), 96);
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
