package in.swiggy.android.tejas.feature.payment;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/payment/d;", "", "", "amazonPayIcon", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "lazypayIcon", "getLazypayIcon", "mobikwikIcon", "c", "paytmIcon", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "phonepeIcon", "f", "paytmPostpaidIcon", "e", "simplIcon", "g", "mmtWalletIcon", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("amazon_pay_icon")
    private final String amazonPayIcon = null;

    @SerializedName("lazypay_icon")
    private final String lazypayIcon = null;

    @SerializedName("mobikwik_icon")
    private final String mobikwikIcon = null;

    @SerializedName("paytm_icon")
    private final String paytmIcon = null;

    @SerializedName("phonepe_icon")
    private final String phonepeIcon = null;

    @SerializedName("paytm_postpaid_icon")
    private final String paytmPostpaidIcon = null;

    @SerializedName("simpl_icon")
    private final String simplIcon = null;

    @SerializedName("mmt_wallet_icon")
    private final String mmtWalletIcon = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAmazonPayIcon() {
        return this.amazonPayIcon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMmtWalletIcon() {
        return this.mmtWalletIcon;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMobikwikIcon() {
        return this.mobikwikIcon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPaytmIcon() {
        return this.paytmIcon;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPaytmPostpaidIcon() {
        return this.paytmPostpaidIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.amazonPayIcon, dVar.amazonPayIcon) && Intrinsics.e(this.lazypayIcon, dVar.lazypayIcon) && Intrinsics.e(this.mobikwikIcon, dVar.mobikwikIcon) && Intrinsics.e(this.paytmIcon, dVar.paytmIcon) && Intrinsics.e(this.phonepeIcon, dVar.phonepeIcon) && Intrinsics.e(this.paytmPostpaidIcon, dVar.paytmPostpaidIcon) && Intrinsics.e(this.simplIcon, dVar.simplIcon) && Intrinsics.e(this.mmtWalletIcon, dVar.mmtWalletIcon);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getPhonepeIcon() {
        return this.phonepeIcon;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSimplIcon() {
        return this.simplIcon;
    }

    public final int hashCode() {
        String str = this.amazonPayIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lazypayIcon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobikwikIcon;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paytmIcon;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.phonepeIcon;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paytmPostpaidIcon;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.simplIcon;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.mmtWalletIcon;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        String str = this.amazonPayIcon;
        String str2 = this.lazypayIcon;
        String str3 = this.mobikwikIcon;
        String str4 = this.paytmIcon;
        String str5 = this.phonepeIcon;
        String str6 = this.paytmPostpaidIcon;
        String str7 = this.simplIcon;
        String str8 = this.mmtWalletIcon;
        StringBuilder sbW = w.w("PaymentWalletIconWPConfig(amazonPayIcon=", str, ", lazypayIcon=", str2, ", mobikwikIcon=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", paytmIcon=", str4, ", phonepeIcon=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", paytmPostpaidIcon=", str6, ", simplIcon=");
        return l.w(sbW, str7, ", mmtWalletIcon=", str8, ")");
    }
}
