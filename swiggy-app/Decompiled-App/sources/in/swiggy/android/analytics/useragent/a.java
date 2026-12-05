package in.swiggy.android.analytics.useragent;

import android.os.Build;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/analytics/useragent/a;", "", "", "a", "Ljava/lang/String;", "getDeviceManufacturer", "()Ljava/lang/String;", AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, "b", "getDeviceModel", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, "c", "getOsVersion", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getDeviceFingerprint", "deviceFingerprint", "analytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_manufacturer")
    @NotNull
    private final String deviceManufacturer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("device_model")
    @NotNull
    private final String deviceModel;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_os")
    @NotNull
    private final String osVersion;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_fingerprint")
    @NotNull
    private final String deviceFingerprint;

    public a() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        String str4 = Build.FINGERPRINT;
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.deviceManufacturer = str;
        this.deviceModel = str2;
        this.osVersion = str3;
        this.deviceFingerprint = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.deviceManufacturer, aVar.deviceManufacturer) && Intrinsics.e(this.deviceModel, aVar.deviceModel) && Intrinsics.e(this.osVersion, aVar.osVersion) && Intrinsics.e(this.deviceFingerprint, aVar.deviceFingerprint);
    }

    public final int hashCode() {
        return this.deviceFingerprint.hashCode() + w.b(w.b(this.deviceManufacturer.hashCode() * 31, 31, this.deviceModel), 31, this.osVersion);
    }

    public final String toString() {
        String str = this.deviceManufacturer;
        String str2 = this.deviceModel;
        return l.w(w.w("CustomUserAgent(deviceManufacturer=", str, ", deviceModel=", str2, ", osVersion="), this.osVersion, ", deviceFingerprint=", this.deviceFingerprint, ")");
    }
}
