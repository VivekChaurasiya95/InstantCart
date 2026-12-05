package in.swiggy.android.tejas.payment.model.swiggypay;

import androidx.compose.ui.unit.a;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0004R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPay;", "Ljava/io/Serializable;", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "displayName", "getDisplayName", "paymentCode", "getPaymentCode", "", "enabled", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "select", "getSelect", EntityTileTextContainer.TITLE, "getTitle", "balanceString", "eligibleBalanceString", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPayMeta;", "meta", "Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPayMeta;", "getMeta", "()Lin/swiggy/android/tejas/payment/model/swiggypay/SplitPayMeta;", "couponApplicable", "getCouponApplicable", "setCouponApplicable", "(Ljava/lang/Boolean;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SplitPay implements Serializable {

    @SerializedName("balance")
    private final String balanceString;

    @SerializedName(alternate = {"couponApplicable"}, value = "coupon_applicable")
    private Boolean couponApplicable;

    @SerializedName(alternate = {"displayName"}, value = "display_name")
    private final String displayName;

    @SerializedName(alternate = {"eligibleBalance"}, value = "eligible_balance")
    private String eligibleBalanceString;

    @SerializedName("enabled")
    private final Boolean enabled;

    @SerializedName("meta")
    private final SplitPayMeta meta;

    @SerializedName("name")
    private final String name;

    @SerializedName(alternate = {"paymentCode"}, value = "payment_code")
    private final String paymentCode;

    @SerializedName("select")
    private final Boolean select;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitPay)) {
            return false;
        }
        SplitPay splitPay = (SplitPay) obj;
        return Intrinsics.e(this.name, splitPay.name) && Intrinsics.e(this.displayName, splitPay.displayName) && Intrinsics.e(this.paymentCode, splitPay.paymentCode) && Intrinsics.e(this.enabled, splitPay.enabled) && Intrinsics.e(this.select, splitPay.select) && Intrinsics.e(this.title, splitPay.title) && Intrinsics.e(this.balanceString, splitPay.balanceString) && Intrinsics.e(this.eligibleBalanceString, splitPay.eligibleBalanceString) && Intrinsics.e(this.meta, splitPay.meta) && Intrinsics.e(this.couponApplicable, splitPay.couponApplicable);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.select;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.title;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.balanceString;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.eligibleBalanceString;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SplitPayMeta splitPayMeta = this.meta;
        int iHashCode9 = (iHashCode8 + (splitPayMeta == null ? 0 : splitPayMeta.hashCode())) * 31;
        Boolean bool3 = this.couponApplicable;
        return iHashCode9 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.displayName;
        String str3 = this.paymentCode;
        Boolean bool = this.enabled;
        Boolean bool2 = this.select;
        String str4 = this.title;
        String str5 = this.balanceString;
        String str6 = this.eligibleBalanceString;
        SplitPayMeta splitPayMeta = this.meta;
        Boolean bool3 = this.couponApplicable;
        StringBuilder sbW = w.w("SplitPay(name=", str, ", displayName=", str2, ", paymentCode=");
        k.B(sbW, str3, ", enabled=", bool, ", select=");
        k.A(sbW, bool2, ", title=", str4, ", balanceString=");
        a.z(sbW, str5, ", eligibleBalanceString=", str6, ", meta=");
        sbW.append(splitPayMeta);
        sbW.append(", couponApplicable=");
        sbW.append(bool3);
        sbW.append(")");
        return sbW.toString();
    }
}
