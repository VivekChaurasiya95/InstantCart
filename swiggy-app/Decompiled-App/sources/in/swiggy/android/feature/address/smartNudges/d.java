package in.swiggy.android.feature.address.smartNudges;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/feature/address/smartNudges/d;", "", "", "a", "Ljava/lang/String;", "getTriggerName", "()Ljava/lang/String;", "triggerName", "b", "getTargetScreen", "targetScreen", "c", "getNudgeType", "nudgeType", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("trigger_name")
    @NotNull
    private final String triggerName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("target_screen")
    @NotNull
    private final String targetScreen;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("nudge_type")
    @NotNull
    private final String nudgeType;

    public d(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.triggerName = str;
        this.targetScreen = str2;
        this.nudgeType = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.triggerName, dVar.triggerName) && Intrinsics.e(this.targetScreen, dVar.targetScreen) && Intrinsics.e(this.nudgeType, dVar.nudgeType);
    }

    public final int hashCode() {
        return this.nudgeType.hashCode() + w.b(this.triggerName.hashCode() * 31, 31, this.targetScreen);
    }

    public final String toString() {
        String str = this.triggerName;
        String str2 = this.targetScreen;
        return l.v(w.w("SmartNudgeAddressAnalytics(triggerName=", str, ", targetScreen=", str2, ", nudgeType="), this.nudgeType, ")");
    }
}
