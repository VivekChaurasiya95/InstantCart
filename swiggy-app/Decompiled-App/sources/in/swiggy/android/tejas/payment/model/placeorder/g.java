package in.swiggy.android.tejas.payment.model.placeorder;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$R0\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR$\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/g;", "", "", "", "paymentMethodMeta", "Ljava/util/Map;", "getPaymentMethodMeta", "()Ljava/util/Map;", "setPaymentMethodMeta", "(Ljava/util/Map;)V", "mPhonePePaymentType", "Ljava/lang/String;", "getMPhonePePaymentType", "()Ljava/lang/String;", "setMPhonePePaymentType", "(Ljava/lang/String;)V", "mCardBinNumber", "getMCardBinNumber", "setMCardBinNumber", "Lin/swiggy/android/tejas/payment/model/placeorder/j;", "postableUPI", "Lin/swiggy/android/tejas/payment/model/placeorder/j;", "getPostableUPI", "()Lin/swiggy/android/tejas/payment/model/placeorder/j;", "setPostableUPI", "(Lin/swiggy/android/tejas/payment/model/placeorder/j;)V", "netbankingType", "getNetbankingType", "setNetbankingType", "Lin/swiggy/android/tejas/payment/model/placeorder/g$a;", "orderedMeta", "Lin/swiggy/android/tejas/payment/model/placeorder/g$a;", "getOrderedMeta", "()Lin/swiggy/android/tejas/payment/model/placeorder/g$a;", "setOrderedMeta", "(Lin/swiggy/android/tejas/payment/model/placeorder/g$a;)V", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("payment_method_meta")
    private Map<String, ? extends Object> paymentMethodMeta = null;

    @SerializedName("phonepe_payment_type")
    private String mPhonePePaymentType = null;

    @SerializedName("card_bin_number")
    private String mCardBinNumber = null;

    @SerializedName("upi_transaction_info")
    private j postableUPI = null;

    @SerializedName("payment_netbanking_type")
    private String netbankingType = null;

    @SerializedName("order_meta")
    private a orderedMeta = null;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/payment/model/placeorder/g$a;", "", "", "orderedFrom", "Ljava/lang/String;", "getOrderedFrom", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("ordered_from")
        private final String orderedFrom = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.e(this.orderedFrom, ((a) obj).orderedFrom);
        }

        public final int hashCode() {
            String str = this.orderedFrom;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return w.D("OrderMeta(orderedFrom=", this.orderedFrom, ")");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.paymentMethodMeta, gVar.paymentMethodMeta) && Intrinsics.e(this.mPhonePePaymentType, gVar.mPhonePePaymentType) && Intrinsics.e(this.mCardBinNumber, gVar.mCardBinNumber) && Intrinsics.e(this.postableUPI, gVar.postableUPI) && Intrinsics.e(this.netbankingType, gVar.netbankingType) && Intrinsics.e(this.orderedMeta, gVar.orderedMeta);
    }

    public final int hashCode() {
        Map<String, ? extends Object> map = this.paymentMethodMeta;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.mPhonePePaymentType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mCardBinNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        j jVar = this.postableUPI;
        int iHashCode4 = (iHashCode3 + (jVar == null ? 0 : jVar.hashCode())) * 31;
        String str3 = this.netbankingType;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        a aVar = this.orderedMeta;
        return iHashCode5 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }
}
