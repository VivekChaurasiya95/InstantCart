package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/f;", "", "", "deBill", "Ljava/lang/Double;", "getDeBill", "()Ljava/lang/Double;", "setDeBill", "(Ljava/lang/Double;)V", "deCollect", "getDeCollect", "setDeCollect", "dePay", "getDePay", "setDePay", "systemBill", "getSystemBill", "setSystemBill", "systemCollect", "getSystemCollect", "setSystemCollect", "systemPay", "getSystemPay", "setSystemPay", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("deBill")
    private Double deBill = null;

    @SerializedName("deCollect")
    private Double deCollect = null;

    @SerializedName("dePay")
    private Double dePay = null;

    @SerializedName("systemBill")
    private Double systemBill = null;

    @SerializedName("systemCollect")
    private Double systemCollect = null;

    @SerializedName("systemPay")
    private Double systemPay = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.deBill, fVar.deBill) && Intrinsics.e(this.deCollect, fVar.deCollect) && Intrinsics.e(this.dePay, fVar.dePay) && Intrinsics.e(this.systemBill, fVar.systemBill) && Intrinsics.e(this.systemCollect, fVar.systemCollect) && Intrinsics.e(this.systemPay, fVar.systemPay);
    }

    public final int hashCode() {
        Double d2 = this.deBill;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.deCollect;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.dePay;
        int iHashCode3 = (iHashCode2 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.systemBill;
        int iHashCode4 = (iHashCode3 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.systemCollect;
        int iHashCode5 = (iHashCode4 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.systemPay;
        return iHashCode5 + (d7 != null ? d7.hashCode() : 0);
    }

    public final String toString() {
        return "DashFinanceDetails(deBill=" + this.deBill + ", deCollect=" + this.deCollect + ", dePay=" + this.dePay + ", systemBill=" + this.systemBill + ", systemCollect=" + this.systemCollect + ", systemPay=" + this.systemPay + ")";
    }
}
