package in.swiggy.android.tejas.feature.order.history.transformer;

import com.swiggy.gandalf.widgets.v2.OrderDetails;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final b orderDetailTransformer;

    public a(b bVar) {
        this.orderDetailTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OrderDetails orderDetails = (OrderDetails) obj;
        orderDetails.getClass();
        this.orderDetailTransformer.getClass();
        return new in.swiggy.android.tejas.feature.order.history.model.e(b.d(orderDetails));
    }
}
