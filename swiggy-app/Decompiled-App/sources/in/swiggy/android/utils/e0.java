package in.swiggy.android.utils;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.airborne.ota.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/utils/e0;", "", "", "a", "Ljava/lang/String;", "getPlanType", "()Ljava/lang/String;", "planType", "b", "getPlanStatus", "planStatus", "c", "getFreeDeliveries", "freeDeliveries", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getBuyOneGetOne", "buyOneGetOne", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("plan_type")
    private final String planType = null;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("plan_status")
    private final String planStatus = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("free_deliveries")
    private final String freeDeliveries = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("b1g1")
    private final String buyOneGetOne = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.planType, e0Var.planType) && Intrinsics.e(this.planStatus, e0Var.planStatus) && Intrinsics.e(this.freeDeliveries, e0Var.freeDeliveries) && Intrinsics.e(this.buyOneGetOne, e0Var.buyOneGetOne);
    }

    public final int hashCode() {
        String str = this.planType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.planStatus;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.freeDeliveries;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buyOneGetOne;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.planType;
        String str2 = this.planStatus;
        return androidx.camera.camera2.internal.l.w(defpackage.w.w("SuperV2EventData(planType=", str, ", planStatus=", str2, ", freeDeliveries="), this.freeDeliveries, ", buyOneGetOne=", this.buyOneGetOne, ")");
    }
}
