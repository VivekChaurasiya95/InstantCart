package in.swiggy.android.nudgeFramework.network.models;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/d;", "", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "nudgePriority", "c", "nudgeType", "e", "targetScreen", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "f", "triggerName", "Lin/swiggy/android/nudgeFramework/network/models/g;", "Lin/swiggy/android/nudgeFramework/network/models/g;", "()Lin/swiggy/android/nudgeFramework/network/models/g;", "nudgeData", "targetAddressId", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nudge_priority")
    private final String nudgePriority;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("nudge_type")
    private final String nudgeType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("target_screen")
    private final String targetScreen;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("trigger_name")
    private final String triggerName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nudge_data")
    private final g nudgeData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("target_address_id")
    private final String targetAddressId;

    public d(String str, String str2, String str3, String str4, g gVar, String str5) {
        this.nudgePriority = str;
        this.nudgeType = str2;
        this.targetScreen = str3;
        this.triggerName = str4;
        this.nudgeData = gVar;
        this.targetAddressId = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final g getNudgeData() {
        return this.nudgeData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getNudgePriority() {
        return this.nudgePriority;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getNudgeType() {
        return this.nudgeType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTargetAddressId() {
        return this.targetAddressId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTargetScreen() {
        return this.targetScreen;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.nudgePriority, dVar.nudgePriority) && Intrinsics.e(this.nudgeType, dVar.nudgeType) && Intrinsics.e(this.targetScreen, dVar.targetScreen) && Intrinsics.e(this.triggerName, dVar.triggerName) && Intrinsics.e(this.nudgeData, dVar.nudgeData) && Intrinsics.e(this.targetAddressId, dVar.targetAddressId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTriggerName() {
        return this.triggerName;
    }

    public final int hashCode() {
        String str = this.nudgePriority;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nudgeType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.targetScreen;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.triggerName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        g gVar = this.nudgeData;
        int iHashCode5 = (iHashCode4 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        String str5 = this.targetAddressId;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.nudgePriority;
        String str2 = this.nudgeType;
        String str3 = this.targetScreen;
        String str4 = this.triggerName;
        g gVar = this.nudgeData;
        String str5 = this.targetAddressId;
        StringBuilder sbW = w.w("NotificationBody(nudgePriority=", str, ", nudgeType=", str2, ", targetScreen=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", triggerName=", str4, ", nudgeData=");
        sbW.append(gVar);
        sbW.append(", targetAddressId=");
        sbW.append(str5);
        sbW.append(")");
        return sbW.toString();
    }
}
