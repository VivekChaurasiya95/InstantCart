package in.swiggy.android.feature.dynamicAppIcon;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\t\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0010\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/feature/dynamicAppIcon/a;", "", "", "a", "Z", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Z", "enabled", "", "b", "I", "f", "()I", "osMinVersion", "", "", "c", "Ljava/util/List;", "h", "()Ljava/util/List;", "whiteListedScreens", "blackListedOEMs", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "currentIcon", "allowChangeInForeground", "g", "scheduledTimeHHmm", "immediateChange", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("enabled")
    private final boolean enabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("os_min_version")
    private final int osMinVersion;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("whitelisted_screens")
    @NotNull
    private final List<String> whiteListedScreens;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("blacklisted_oems")
    @NotNull
    private final List<String> blackListedOEMs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("current_icon")
    @NotNull
    private final String currentIcon;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("allow_change_in_foreground")
    private final boolean allowChangeInForeground;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("scheduled_time_hhmm")
    private final String scheduledTimeHHmm;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("immediate_change")
    private final boolean immediateChange;

    public a() {
        EmptyList emptyList = EmptyList.f87280a;
        String key = LauncherIcon.HomeIconClone.getKey();
        emptyList.getClass();
        emptyList.getClass();
        key.getClass();
        this.enabled = false;
        this.osMinVersion = 31;
        this.whiteListedScreens = emptyList;
        this.blackListedOEMs = emptyList;
        this.currentIcon = key;
        this.allowChangeInForeground = true;
        this.scheduledTimeHHmm = "00:00";
        this.immediateChange = false;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAllowChangeInForeground() {
        return this.allowChangeInForeground;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getBlackListedOEMs() {
        return this.blackListedOEMs;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCurrentIcon() {
        return this.currentIcon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getImmediateChange() {
        return this.immediateChange;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.enabled == aVar.enabled && this.osMinVersion == aVar.osMinVersion && Intrinsics.e(this.whiteListedScreens, aVar.whiteListedScreens) && Intrinsics.e(this.blackListedOEMs, aVar.blackListedOEMs) && Intrinsics.e(this.currentIcon, aVar.currentIcon) && this.allowChangeInForeground == aVar.allowChangeInForeground && Intrinsics.e(this.scheduledTimeHHmm, aVar.scheduledTimeHHmm) && this.immediateChange == aVar.immediateChange;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getOsMinVersion() {
        return this.osMinVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getScheduledTimeHHmm() {
        return this.scheduledTimeHHmm;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getWhiteListedScreens() {
        return this.whiteListedScreens;
    }

    public final int hashCode() {
        int iC = w.c(w.b(l.d(l.d(l.b(this.osMinVersion, Boolean.hashCode(this.enabled) * 31, 31), 31, this.whiteListedScreens), 31, this.blackListedOEMs), 31, this.currentIcon), 31, this.allowChangeInForeground);
        String str = this.scheduledTimeHHmm;
        return Boolean.hashCode(this.immediateChange) + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        boolean z = this.enabled;
        int i2 = this.osMinVersion;
        List<String> list = this.whiteListedScreens;
        List<String> list2 = this.blackListedOEMs;
        String str = this.currentIcon;
        boolean z2 = this.allowChangeInForeground;
        String str2 = this.scheduledTimeHHmm;
        boolean z3 = this.immediateChange;
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("AppIconConfigs(enabled=", ", osMinVersion=", i2, ", whiteListedScreens=", z);
        com.google.android.gms.internal.ads.a.y(sbI, list, ", blackListedOEMs=", list2, ", currentIcon=");
        androidx.compose.ui.unit.a.A(sbI, str, ", allowChangeInForeground=", z2, ", scheduledTimeHHmm=");
        return x0.n(sbI, str2, ", immediateChange=", z3, ")");
    }
}
