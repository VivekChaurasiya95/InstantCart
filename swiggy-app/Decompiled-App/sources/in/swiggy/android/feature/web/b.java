package in.swiggy.android.feature.web;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\t\u0010\u0005¨\u0006\r"}, d2 = {"Lin/swiggy/android/feature/web/b;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "editProfile", "b", "logoutOptions", "c", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "refundStatus", "paymentModes", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("edit_profile")
    private final String editProfile = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("logout_options")
    private final String logoutOptions = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("refund_status")
    private final String refundStatus = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("payment_modes")
    private final String paymentModes = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEditProfile() {
        return this.editProfile;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLogoutOptions() {
        return this.logoutOptions;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPaymentModes() {
        return this.paymentModes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getRefundStatus() {
        return this.refundStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.editProfile, bVar.editProfile) && Intrinsics.e(this.logoutOptions, bVar.logoutOptions) && Intrinsics.e(this.refundStatus, bVar.refundStatus) && Intrinsics.e(this.paymentModes, bVar.paymentModes);
    }

    public final int hashCode() {
        String str = this.editProfile;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.logoutOptions;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.refundStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.paymentModes;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.editProfile;
        String str2 = this.logoutOptions;
        return l.w(w.w("WebEndPointsWPConfig(editProfile=", str, ", logoutOptions=", str2, ", refundStatus="), this.refundStatus, ", paymentModes=", this.paymentModes, ")");
    }
}
