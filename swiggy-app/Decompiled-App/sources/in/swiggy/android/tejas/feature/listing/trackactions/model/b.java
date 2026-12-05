package in.swiggy.android.tejas.feature.listing.trackactions.model;

import com.swiggy.gandalf.widgets.v2.OrderDetailsBillingWidget;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final OrderDetailsBillingWidget data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(OrderDetailsBillingWidget orderDetailsBillingWidget) {
        super(null, null, false, null, 15, null);
        orderDetailsBillingWidget.getClass();
        this.data = orderDetailsBillingWidget;
    }

    public final OrderDetailsBillingWidget a() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.data, ((b) obj).data);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.data.hashCode();
    }

    public final String toString() {
        return "OrderDetailsBillingWidgetEntity(data=" + this.data + ")";
    }
}
