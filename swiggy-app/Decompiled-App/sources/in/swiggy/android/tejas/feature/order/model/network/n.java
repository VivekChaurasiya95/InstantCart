package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\"\u0010\u001c\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/n;", "", "", "groupId", "Ljava/lang/String;", "getGroupId", "()Ljava/lang/String;", "setGroupId", "(Ljava/lang/String;)V", "", "customerId", "J", "getCustomerId", "()J", "setCustomerId", "(J)V", "", "Lin/swiggy/android/tejas/feature/order/model/network/k;", "orders", "Ljava/util/List;", "a", "()Ljava/util/List;", "setOrders", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/order/model/network/p;", "paymentInfo", "b", "setPaymentInfo", "creationTime", "getCreationTime", "setCreationTime", "serviceLine", "getServiceLine", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class n {

    @SerializedName("creationTime")
    private long creationTime;

    @SerializedName("customerId")
    private long customerId;

    @SerializedName("groupId")
    private String groupId;

    @SerializedName("orders")
    @NotNull
    private List<k> orders;

    @SerializedName("paymentInfo")
    @NotNull
    private List<p> paymentInfo;

    @SerializedName("serviceLine")
    private final String serviceLine;

    public n(String str, long j2, ArrayList arrayList, List list, long j3, String str2) {
        this.groupId = str;
        this.customerId = j2;
        this.orders = arrayList;
        this.paymentInfo = list;
        this.creationTime = j3;
        this.serviceLine = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getOrders() {
        return this.orders;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getPaymentInfo() {
        return this.paymentInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.groupId, nVar.groupId) && this.customerId == nVar.customerId && Intrinsics.e(this.orders, nVar.orders) && Intrinsics.e(this.paymentInfo, nVar.paymentInfo) && this.creationTime == nVar.creationTime && Intrinsics.e(this.serviceLine, nVar.serviceLine);
    }

    public final int hashCode() {
        String str = this.groupId;
        int iC = androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.c((str == null ? 0 : str.hashCode()) * 31, 31, this.customerId), 31, this.orders), 31, this.paymentInfo), 31, this.creationTime);
        String str2 = this.serviceLine;
        return iC + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.groupId;
        long j2 = this.customerId;
        List<k> list = this.orders;
        List<p> list2 = this.paymentInfo;
        long j3 = this.creationTime;
        String str2 = this.serviceLine;
        StringBuilder sbO = androidx.compose.ui.unit.a.o(j2, "DashOrderResponseBody(groupId=", str, ", customerId=");
        sbO.append(", orders=");
        sbO.append(list);
        sbO.append(", paymentInfo=");
        sbO.append(list2);
        androidx.camera.camera2.internal.l.C(j3, ", creationTime=", ", serviceLine=", sbO);
        return androidx.camera.camera2.internal.l.v(sbO, str2, ")");
    }
}
