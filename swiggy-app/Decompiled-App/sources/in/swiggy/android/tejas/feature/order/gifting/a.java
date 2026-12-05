package in.swiggy.android.tejas.feature.order.gifting;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R(\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/feature/order/gifting/a;", "", "", "orderId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/order/gifting/m;", "tenancyInfo", "Lin/swiggy/android/tejas/feature/order/gifting/m;", "getTenancyInfo", "()Lin/swiggy/android/tejas/feature/order/gifting/m;", "Lin/swiggy/android/tejas/feature/order/gifting/o;", "vendorInfo", "Lin/swiggy/android/tejas/feature/order/gifting/o;", "getVendorInfo", "()Lin/swiggy/android/tejas/feature/order/gifting/o;", "", "Lin/swiggy/android/tejas/feature/order/gifting/h;", "orderLines", "Ljava/util/Map;", "getOrderLines", "()Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("order_id")
    private final String orderId = null;

    @SerializedName("tenancy_info")
    private final m tenancyInfo = null;

    @SerializedName("vendor_info")
    private final o vendorInfo = null;

    @SerializedName("order_lines")
    private final Map<String, h> orderLines = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.orderId, aVar.orderId) && Intrinsics.e(this.tenancyInfo, aVar.tenancyInfo) && Intrinsics.e(this.vendorInfo, aVar.vendorInfo) && Intrinsics.e(this.orderLines, aVar.orderLines);
    }

    public final int hashCode() {
        String str = this.orderId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        m mVar = this.tenancyInfo;
        int iHashCode2 = (iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31;
        o oVar = this.vendorInfo;
        int iHashCode3 = (iHashCode2 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        Map<String, h> map = this.orderLines;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "BlOrderDetail(orderId=" + this.orderId + ", tenancyInfo=" + this.tenancyInfo + ", vendorInfo=" + this.vendorInfo + ", orderLines=" + this.orderLines + ")";
    }
}
