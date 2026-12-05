package in.swiggy.android.tejas.feature.listing.trackactions.transformers;

import com.swiggy.gandalf.widgets.v2.OrderDetailsBillingWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
        orderDetailsBillingWidget.getClass();
        return new in.swiggy.android.tejas.feature.listing.trackactions.model.b(orderDetailsBillingWidget);
    }
}
