package in.swiggy.android.tejas.payment.model.payment.response;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/payment/model/payment/response/b;", "", "Lin/swiggy/android/tejas/payment/model/payment/response/c;", "pickUpAddress", "Lin/swiggy/android/tejas/payment/model/payment/response/c;", "getPickUpAddress", "()Lin/swiggy/android/tejas/payment/model/payment/response/c;", "deliveryAddress", "getDeliveryAddress", "", "deliveryType", "Ljava/lang/String;", "getDeliveryType", "()Ljava/lang/String;", "deliverySla", "getDeliverySla", "deliveryPrice", "getDeliveryPrice", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("pickUpAddress")
    private final c pickUpAddress = null;

    @SerializedName("deliveryAddress")
    private final c deliveryAddress = null;

    @SerializedName("deliveryType")
    private final String deliveryType = null;

    @SerializedName("deliverySla")
    private final String deliverySla = null;

    @SerializedName("deliveryPrice")
    private final String deliveryPrice = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.pickUpAddress, bVar.pickUpAddress) && Intrinsics.e(this.deliveryAddress, bVar.deliveryAddress) && Intrinsics.e(this.deliveryType, bVar.deliveryType) && Intrinsics.e(this.deliverySla, bVar.deliverySla) && Intrinsics.e(this.deliveryPrice, bVar.deliveryPrice);
    }

    public final int hashCode() {
        c cVar = this.pickUpAddress;
        int iHashCode = (cVar == null ? 0 : cVar.hashCode()) * 31;
        c cVar2 = this.deliveryAddress;
        int iHashCode2 = (iHashCode + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
        String str = this.deliveryType;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deliverySla;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryPrice;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        c cVar = this.pickUpAddress;
        c cVar2 = this.deliveryAddress;
        String str = this.deliveryType;
        String str2 = this.deliverySla;
        String str3 = this.deliveryPrice;
        StringBuilder sb = new StringBuilder("PresentationDetails(pickUpAddress=");
        sb.append(cVar);
        sb.append(", deliveryAddress=");
        sb.append(cVar2);
        sb.append(", deliveryType=");
        androidx.compose.ui.unit.a.z(sb, str, ", deliverySla=", str2, ", deliveryPrice=");
        return l.v(sb, str3, ")");
    }
}
