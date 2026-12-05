package in.swiggy.android.tejas.feature.order.model.network.serialized;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.order.model.network.p;
import in.swiggy.android.tejas.feature.order.model.network.s;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\"\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR6\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\n\u0012\u0004\u0012\u00020 \u0018\u0001`!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/serialized/d;", "", "", "groupId", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setGroupId", "(Ljava/lang/String;)V", "", "customerId", "J", "b", "()J", "setCustomerId", "(J)V", "", "Lin/swiggy/android/tejas/feature/order/model/network/serialized/a;", "orders", "Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/util/List;", "setOrders", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/order/model/network/p;", "paymentInfo", "getPaymentInfo", "setPaymentInfo", "creationTime", "a", "setCreationTime", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/order/model/network/s;", "Lkotlin/collections/ArrayList;", "transactionDetails", "Ljava/util/ArrayList;", "getTransactionDetails", "()Ljava/util/ArrayList;", "setTransactionDetails", "(Ljava/util/ArrayList;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("order_group_id")
    private String groupId = null;

    @SerializedName(PaymentConstants.CUSTOMER_ID)
    private long customerId = 0;

    @SerializedName("orders")
    private List<a> orders = null;

    @SerializedName("payment_info")
    private List<p> paymentInfo = null;

    @SerializedName("created_at")
    private long creationTime = 0;

    @SerializedName("transaction_payment_details")
    private ArrayList<s> transactionDetails = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getCreationTime() {
        return this.creationTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getOrders() {
        return this.orders;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.groupId, dVar.groupId) && this.customerId == dVar.customerId && Intrinsics.e(this.orders, dVar.orders) && Intrinsics.e(this.paymentInfo, dVar.paymentInfo) && this.creationTime == dVar.creationTime && Intrinsics.e(this.transactionDetails, dVar.transactionDetails);
    }

    public final int hashCode() {
        String str = this.groupId;
        int iC = l.c((str == null ? 0 : str.hashCode()) * 31, 31, this.customerId);
        List<a> list = this.orders;
        int iHashCode = (iC + (list == null ? 0 : list.hashCode())) * 31;
        List<p> list2 = this.paymentInfo;
        int iC2 = l.c((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31, 31, this.creationTime);
        ArrayList<s> arrayList = this.transactionDetails;
        return iC2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        String str = this.groupId;
        long j2 = this.customerId;
        List<a> list = this.orders;
        List<p> list2 = this.paymentInfo;
        long j3 = this.creationTime;
        ArrayList<s> arrayList = this.transactionDetails;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "DashSerializedOrderResponseBody(groupId=", str, ", customerId=");
        sbO.append(", orders=");
        sbO.append(list);
        sbO.append(", paymentInfo=");
        sbO.append(list2);
        l.C(j3, ", creationTime=", ", transactionDetails=", sbO);
        return androidx.activity.a.l(")", sbO, arrayList);
    }
}
