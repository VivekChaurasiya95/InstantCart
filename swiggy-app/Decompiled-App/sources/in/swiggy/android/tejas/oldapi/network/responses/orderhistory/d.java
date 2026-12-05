package in.swiggy.android.tejas.oldapi.network.responses.orderhistory;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.tejas.feature.order.model.network.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/d;", "", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/d;", "orderResponseBody", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/d;", "f", "()Lin/swiggy/android/tejas/feature/order/model/network/serialized/d;", "setOrderResponseBody", "(Lin/swiggy/android/tejas/feature/order/model/network/serialized/d;)V", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/c;", "orderDataV2", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/c;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/c;", "setOrderDataV2", "(Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/c;)V", "", "orderId", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setOrderId", "(Ljava/lang/String;)V", "orderType", "g", "setOrderType", "Lin/swiggy/android/tejas/feature/order/model/network/q;", "refundDetails", "Lin/swiggy/android/tejas/feature/order/model/network/q;", "h", "()Lin/swiggy/android/tejas/feature/order/model/network/q;", "setRefundDetails", "(Lin/swiggy/android/tejas/feature/order/model/network/q;)V", "historyStatus", "c", "setHistoryStatus", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", "detailItem", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", "b", "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;", "setDetailItem", "(Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/OrderHistoryDetailItem;)V", "", "creationTime", "J", "a", "()J", "setCreationTime", "(J)V", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/i;", "statusCard", "Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/i;", "i", "()Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/i;", "setStatusCard", "(Lin/swiggy/android/tejas/oldapi/network/responses/orderhistory/i;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("order_data")
    private in.swiggy.android.tejas.feature.order.model.network.serialized.d orderResponseBody = null;

    @SerializedName("order_data_v2")
    private c orderDataV2 = null;

    @SerializedName("order_id")
    private String orderId = null;

    @SerializedName(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE)
    private String orderType = null;

    @SerializedName("refund_details")
    private q refundDetails = null;

    @SerializedName("history_status")
    private String historyStatus = null;

    @SerializedName("details_text")
    private OrderHistoryDetailItem detailItem = null;

    @SerializedName("created_at")
    private long creationTime = 0;

    @SerializedName("status_card")
    private i statusCard = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final OrderHistoryDetailItem getDetailItem() {
        return this.detailItem;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getHistoryStatus() {
        return this.historyStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final c getOrderDataV2() {
        return this.orderDataV2;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.orderResponseBody, dVar.orderResponseBody) && Intrinsics.e(this.orderDataV2, dVar.orderDataV2) && Intrinsics.e(this.orderId, dVar.orderId) && Intrinsics.e(this.orderType, dVar.orderType) && Intrinsics.e(this.refundDetails, dVar.refundDetails) && Intrinsics.e(this.historyStatus, dVar.historyStatus) && Intrinsics.e(this.detailItem, dVar.detailItem) && this.creationTime == dVar.creationTime && Intrinsics.e(this.statusCard, dVar.statusCard);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final in.swiggy.android.tejas.feature.order.model.network.serialized.d getOrderResponseBody() {
        return this.orderResponseBody;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final q getRefundDetails() {
        return this.refundDetails;
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar = this.orderResponseBody;
        int iHashCode = (dVar == null ? 0 : dVar.hashCode()) * 31;
        c cVar = this.orderDataV2;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str = this.orderId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.orderType;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        q qVar = this.refundDetails;
        int iHashCode5 = (iHashCode4 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        String str3 = this.historyStatus;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        OrderHistoryDetailItem orderHistoryDetailItem = this.detailItem;
        int iC = l.c((iHashCode6 + (orderHistoryDetailItem == null ? 0 : orderHistoryDetailItem.hashCode())) * 31, 31, this.creationTime);
        i iVar = this.statusCard;
        return iC + (iVar != null ? iVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final i getStatusCard() {
        return this.statusCard;
    }

    public final String toString() {
        in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar = this.orderResponseBody;
        c cVar = this.orderDataV2;
        String str = this.orderId;
        String str2 = this.orderType;
        q qVar = this.refundDetails;
        String str3 = this.historyStatus;
        OrderHistoryDetailItem orderHistoryDetailItem = this.detailItem;
        long j2 = this.creationTime;
        i iVar = this.statusCard;
        StringBuilder sb = new StringBuilder("OrderHistoryItem(orderResponseBody=");
        sb.append(dVar);
        sb.append(", orderDataV2=");
        sb.append(cVar);
        sb.append(", orderId=");
        androidx.compose.ui.unit.a.z(sb, str, ", orderType=", str2, ", refundDetails=");
        sb.append(qVar);
        sb.append(", historyStatus=");
        sb.append(str3);
        sb.append(", detailItem=");
        sb.append(orderHistoryDetailItem);
        sb.append(", creationTime=");
        sb.append(j2);
        sb.append(", statusCard=");
        sb.append(iVar);
        sb.append(")");
        return sb.toString();
    }
}
