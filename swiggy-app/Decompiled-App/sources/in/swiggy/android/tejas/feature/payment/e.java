package in.swiggy.android.tejas.feature.payment;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/payment/e;", "", "", "amazonPayName", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "lazypayName", "getLazypayName", "mobikwikName", "c", "paytmName", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "phonepeName", "f", "paytmPostpaidName", "e", "simplName", "g", "mmtWalletName", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("amazon_pay_name")
    private final String amazonPayName = null;

    @SerializedName("lazypay_name")
    private final String lazypayName = null;

    @SerializedName("mobikwik_name")
    private final String mobikwikName = null;

    @SerializedName("paytm_name")
    private final String paytmName = null;

    @SerializedName("phonepe_name")
    private final String phonepeName = null;

    @SerializedName("paytm_postpaid_name")
    private final String paytmPostpaidName = null;

    @SerializedName("simpl_name")
    private final String simplName = null;

    @SerializedName("mmt_wallet_name")
    private final String mmtWalletName = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAmazonPayName() {
        return this.amazonPayName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMmtWalletName() {
        return this.mmtWalletName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMobikwikName() {
        return this.mobikwikName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPaytmName() {
        return this.paytmName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPaytmPostpaidName() {
        return this.paytmPostpaidName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.amazonPayName, eVar.amazonPayName) && Intrinsics.e(this.lazypayName, eVar.lazypayName) && Intrinsics.e(this.mobikwikName, eVar.mobikwikName) && Intrinsics.e(this.paytmName, eVar.paytmName) && Intrinsics.e(this.phonepeName, eVar.phonepeName) && Intrinsics.e(this.paytmPostpaidName, eVar.paytmPostpaidName) && Intrinsics.e(this.simplName, eVar.simplName) && Intrinsics.e(this.mmtWalletName, eVar.mmtWalletName);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPhonepeName() {
        return this.phonepeName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSimplName() {
        return this.simplName;
    }

    public final int hashCode() {
        String str = this.amazonPayName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lazypayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobikwikName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paytmName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phonepeName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paytmPostpaidName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.simplName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mmtWalletName;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        String str = this.amazonPayName;
        String str2 = this.lazypayName;
        String str3 = this.mobikwikName;
        String str4 = this.paytmName;
        String str5 = this.phonepeName;
        String str6 = this.paytmPostpaidName;
        String str7 = this.simplName;
        String str8 = this.mmtWalletName;
        StringBuilder sbW = w.w("PaymentWalletNameWPConfig(amazonPayName=", str, ", lazypayName=", str2, ", mobikwikName=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", paytmName=", str4, ", phonepeName=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", paytmPostpaidName=", str6, ", simplName=");
        return l.w(sbW, str7, ", mmtWalletName=", str8, ")");
    }
}
