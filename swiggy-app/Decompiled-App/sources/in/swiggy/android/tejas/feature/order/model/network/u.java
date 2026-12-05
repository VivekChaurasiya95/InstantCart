package in.swiggy.android.tejas.feature.order.model.network;

import in.swiggy.android.tejas.feature.timeline.model.PaymentDetailUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class u {
    private final double subtotal;
    private final PaymentDetailUnit viewDetails;

    public u(double d2, PaymentDetailUnit paymentDetailUnit) {
        this.subtotal = d2;
        this.viewDetails = paymentDetailUnit;
    }

    public final double a() {
        return this.subtotal;
    }

    public final PaymentDetailUnit b() {
        return this.viewDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Double.compare(this.subtotal, uVar.subtotal) == 0 && Intrinsics.e(this.viewDetails, uVar.viewDetails);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.subtotal) * 31;
        PaymentDetailUnit paymentDetailUnit = this.viewDetails;
        return iHashCode + (paymentDetailUnit == null ? 0 : paymentDetailUnit.hashCode());
    }

    public final String toString() {
        return "OrderItemViewDetail(subtotal=" + this.subtotal + ", viewDetails=" + this.viewDetails + ")";
    }
}
