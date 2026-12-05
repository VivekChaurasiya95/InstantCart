package in.swiggy.android.feature.featureFlags.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\n\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\r"}, d2 = {"Lin/swiggy/android/feature/featureFlags/model/g;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "appVersion", "b", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "killSwitch", "c", "enabledValue", "disabledValue", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("app_version")
    private final String appVersion;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("kill_switch")
    private final String killSwitch;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled_value")
    private final String enabledValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("disabled_value")
    private final String disabledValue;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisabledValue() {
        return this.disabledValue;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEnabledValue() {
        return this.enabledValue;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getKillSwitch() {
        return this.killSwitch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.appVersion, gVar.appVersion) && Intrinsics.e(this.killSwitch, gVar.killSwitch) && Intrinsics.e(this.enabledValue, gVar.enabledValue) && Intrinsics.e(this.disabledValue, gVar.disabledValue);
    }

    public final int hashCode() {
        String str = this.appVersion;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.killSwitch;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enabledValue;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.disabledValue;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.appVersion;
        String str2 = this.killSwitch;
        return l.w(w.w("VersionedFeatureFlag(appVersion=", str, ", killSwitch=", str2, ", enabledValue="), this.enabledValue, ", disabledValue=", this.disabledValue, ")");
    }
}
