package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/d;", "", "", "cityId", "Ljava/lang/Long;", "getCityId", "()Ljava/lang/Long;", "setCityId", "(Ljava/lang/Long;)V", "Lin/swiggy/android/tejas/feature/order/model/network/c;", "customerAddress", "Lin/swiggy/android/tejas/feature/order/model/network/c;", "getCustomerAddress", "()Lin/swiggy/android/tejas/feature/order/model/network/c;", "setCustomerAddress", "(Lin/swiggy/android/tejas/feature/order/model/network/c;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("city_id")
    private Long cityId = null;

    @SerializedName("customer_address")
    private c customerAddress = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.cityId, dVar.cityId) && Intrinsics.e(this.customerAddress, dVar.customerAddress);
    }

    public final int hashCode() {
        Long l2 = this.cityId;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        c cVar = this.customerAddress;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "DashCustomerInfo(cityId=" + this.cityId + ", customerAddress=" + this.customerAddress + ")";
    }
}
