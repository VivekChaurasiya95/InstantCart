package in.swiggy.android.feature.progressivebanner;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.juspay.airborne.ota.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/feature/progressivebanner/c;", "", "", "a", "Ljava/lang/Integer;", "getDisableFilterTriggerCount", "()Ljava/lang/Integer;", "disableFilterTriggerCount", "b", "getEnableFilterTriggerCount", "enableFilterTriggerCount", "Lin/swiggy/android/feature/progressivebanner/a;", "c", "Lin/swiggy/android/feature/progressivebanner/a;", "getEndState", "()Lin/swiggy/android/feature/progressivebanner/a;", "endState", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getInProgressState", "inProgressState", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("disableFilterTriggerCount")
    private final Integer disableFilterTriggerCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("enableFilterTriggerCount")
    private final Integer enableFilterTriggerCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("endState")
    private final a endState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("inProgressState")
    private final a inProgressState;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.disableFilterTriggerCount, cVar.disableFilterTriggerCount) && Intrinsics.e(this.enableFilterTriggerCount, cVar.enableFilterTriggerCount) && Intrinsics.e(this.endState, cVar.endState) && Intrinsics.e(this.inProgressState, cVar.inProgressState);
    }

    public final int hashCode() {
        Integer num = this.disableFilterTriggerCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.enableFilterTriggerCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        a aVar = this.endState;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.inProgressState;
        return iHashCode3 + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ProgressiveBannerConfig(disableFilterTriggerCount=" + this.disableFilterTriggerCount + ", enableFilterTriggerCount=" + this.enableFilterTriggerCount + ", endState=" + this.endState + ", inProgressState=" + this.inProgressState + ")";
    }
}
