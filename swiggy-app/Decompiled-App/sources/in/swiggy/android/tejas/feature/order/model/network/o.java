package in.swiggy.android.tejas.feature.order.model.network;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class o {
    private m dashOrderResponse;
    private q dashRefundDetails;
    private final in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d orderHistoryItem;

    public /* synthetic */ o(m mVar, int i2) {
        this((i2 & 1) != 0 ? null : mVar, null, null);
    }

    public final m a() {
        return this.dashOrderResponse;
    }

    public final q b() {
        return this.dashRefundDetails;
    }

    public final in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d c() {
        return this.orderHistoryItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.dashOrderResponse, oVar.dashOrderResponse) && Intrinsics.e(this.dashRefundDetails, oVar.dashRefundDetails) && Intrinsics.e(this.orderHistoryItem, oVar.orderHistoryItem);
    }

    public final int hashCode() {
        m mVar = this.dashOrderResponse;
        int iHashCode = (mVar == null ? 0 : mVar.hashCode()) * 31;
        q qVar = this.dashRefundDetails;
        int iHashCode2 = (iHashCode + (qVar == null ? 0 : qVar.hashCode())) * 31;
        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVar = this.orderHistoryItem;
        return iHashCode2 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "DashOrderResponseRefundDetailsPair(dashOrderResponse=" + this.dashOrderResponse + ", dashRefundDetails=" + this.dashRefundDetails + ", orderHistoryItem=" + this.orderHistoryItem + ")";
    }

    public o() {
        this(null, 7);
    }

    public o(m mVar, q qVar, in.swiggy.android.tejas.oldapi.network.responses.orderhistory.d dVar) {
        this.dashOrderResponse = mVar;
        this.dashRefundDetails = qVar;
        this.orderHistoryItem = dVar;
    }
}
