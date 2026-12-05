package in.swiggy.android.payment;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0012R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0005R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0005R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/payment/c;", "", "", "a", "Z", "()Z", "credEnabled", "b", "getCardEnabled", "cardEnabled", "c", "getNetBankingEnabled", "netBankingEnabled", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getNativeUpiEnabled", "nativeUpiEnabled", "e", "inAppUpiEnabled", "in/swiggy/android/widget/instamart/grid/di/a", "payments"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("credEnabled")
    private final boolean credEnabled = false;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("cardEnabled")
    private final boolean cardEnabled = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("netBankingEnabled")
    private final boolean netBankingEnabled = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nativeUpiEnabled")
    private final boolean nativeUpiEnabled = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("inAppUpiEnabled")
    private final boolean inAppUpiEnabled = false;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCredEnabled() {
        return this.credEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getInAppUpiEnabled() {
        return this.inAppUpiEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.credEnabled == cVar.credEnabled && this.cardEnabled == cVar.cardEnabled && this.netBankingEnabled == cVar.netBankingEnabled && this.nativeUpiEnabled == cVar.nativeUpiEnabled && this.inAppUpiEnabled == cVar.inAppUpiEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.inAppUpiEnabled) + w.c(w.c(w.c(Boolean.hashCode(this.credEnabled) * 31, 31, this.cardEnabled), 31, this.netBankingEnabled), 31, this.nativeUpiEnabled);
    }

    public final String toString() {
        boolean z = this.credEnabled;
        boolean z2 = this.cardEnabled;
        boolean z3 = this.netBankingEnabled;
        boolean z4 = this.nativeUpiEnabled;
        boolean z5 = this.inAppUpiEnabled;
        StringBuilder sbQ = x0.q("PaymentAvailability(credEnabled=", ", cardEnabled=", ", netBankingEnabled=", z, z2);
        com.airbnb.lottie.compose.a.A(sbQ, z3, ", nativeUpiEnabled=", z4, ", inAppUpiEnabled=");
        return w.q(sbQ, z5, ")");
    }
}
