package in.swiggy.android.screenshotcapture.internal.dataplatform;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0019\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\"\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001a\u0010%\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001a\u0010(\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001a\u0010+\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001a\u00101\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00104\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b3\u00100R\u001a\u00107\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006R\u001a\u0010:\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u0004\u001a\u0004\b9\u0010\u0006¨\u0006;"}, d2 = {"Lin/swiggy/android/screenshotcapture/internal/dataplatform/a;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "", "a", "Ljava/lang/String;", "getScreenshotId", "()Ljava/lang/String;", "screenshotId", "b", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "c", "getDeviceId", CLConstants.SALT_FIELD_DEVICE_ID, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getDeviceName", "deviceName", "e", "getScreenName", "screenName", "", "f", "J", "getTimestamp", "()J", "timestamp", "g", "getCapturedDate", "capturedDate", "h", "getAppVersion", "appVersion", "i", "getOsVersion", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, "j", "getScreenshotUrl", "screenshotUrl", "k", "getSid", "sid", "l", "getPlatform", "platform", "", "m", "D", "getLat", "()D", "lat", "n", "getLng", "lng", "o", "getApplicationName", "applicationName", "p", "getExtraFields", "extraFields", "screenshot-capture"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a extends in.swiggy.android.tejas.feature.dataplatform.model.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("screenshot_id")
    @NotNull
    private final String screenshotId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("user_id")
    @NotNull
    private final String userId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_id")
    @NotNull
    private final String deviceId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_name")
    @NotNull
    private final String deviceName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("screen_name")
    @NotNull
    private final String screenName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("timestamp")
    private final long timestamp;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("captured_date")
    @NotNull
    private final String capturedDate;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("app_version")
    @NotNull
    private final String appVersion;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("os_version")
    @NotNull
    private final String osVersion;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("screenshot_url")
    @NotNull
    private final String screenshotUrl;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sid")
    @NotNull
    private final String sid;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("platform")
    @NotNull
    private final String platform;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lat")
    private final double lat;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("long")
    private final double lng;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("application_name")
    @NotNull
    private final String applicationName;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("extra_fields")
    @NotNull
    private final String extraFields;

    public a(String str, String str2, String str3, String str4, String str5, long j2, String str6, String str7, String str8, String str9, String str10, String str11, double d2, double d3, String str12, String str13) {
        androidx.compose.ui.unit.a.w(str, str3, str5, str7, str8);
        str10.getClass();
        this.screenshotId = str;
        this.userId = str2;
        this.deviceId = str3;
        this.deviceName = str4;
        this.screenName = str5;
        this.timestamp = j2;
        this.capturedDate = str6;
        this.appVersion = str7;
        this.osVersion = str8;
        this.screenshotUrl = str9;
        this.sid = str10;
        this.platform = str11;
        this.lat = d2;
        this.lng = d3;
        this.applicationName = str12;
        this.extraFields = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.screenshotId, aVar.screenshotId) && Intrinsics.e(this.userId, aVar.userId) && Intrinsics.e(this.deviceId, aVar.deviceId) && Intrinsics.e(this.deviceName, aVar.deviceName) && Intrinsics.e(this.screenName, aVar.screenName) && this.timestamp == aVar.timestamp && Intrinsics.e(this.capturedDate, aVar.capturedDate) && Intrinsics.e(this.appVersion, aVar.appVersion) && Intrinsics.e(this.osVersion, aVar.osVersion) && Intrinsics.e(this.screenshotUrl, aVar.screenshotUrl) && Intrinsics.e(this.sid, aVar.sid) && Intrinsics.e(this.platform, aVar.platform) && Double.compare(this.lat, aVar.lat) == 0 && Double.compare(this.lng, aVar.lng) == 0 && Intrinsics.e(this.applicationName, aVar.applicationName) && Intrinsics.e(this.extraFields, aVar.extraFields);
    }

    public final int hashCode() {
        return this.extraFields.hashCode() + w.b(a1.b(this.lng, a1.b(this.lat, w.b(w.b(w.b(w.b(w.b(w.b(l.c(w.b(w.b(w.b(w.b(this.screenshotId.hashCode() * 31, 31, this.userId), 31, this.deviceId), 31, this.deviceName), 31, this.screenName), 31, this.timestamp), 31, this.capturedDate), 31, this.appVersion), 31, this.osVersion), 31, this.screenshotUrl), 31, this.sid), 31, this.platform), 31), 31), 31, this.applicationName);
    }

    public final String toString() {
        String str = this.screenshotId;
        String str2 = this.userId;
        String str3 = this.deviceId;
        String str4 = this.deviceName;
        String str5 = this.screenName;
        long j2 = this.timestamp;
        String str6 = this.capturedDate;
        String str7 = this.appVersion;
        String str8 = this.osVersion;
        String str9 = this.screenshotUrl;
        String str10 = this.sid;
        String str11 = this.platform;
        double d2 = this.lat;
        double d3 = this.lng;
        String str12 = this.applicationName;
        String str13 = this.extraFields;
        StringBuilder sbW = w.w("PostableScreenshotMetadata(screenshotId=", str, ", userId=", str2, ", deviceId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", deviceName=", str4, ", screenName=");
        k.r(j2, str5, ", timestamp=", sbW);
        androidx.compose.ui.unit.a.z(sbW, ", capturedDate=", str6, ", appVersion=", str7);
        androidx.compose.ui.unit.a.z(sbW, ", osVersion=", str8, ", screenshotUrl=", str9);
        androidx.compose.ui.unit.a.z(sbW, ", sid=", str10, ", platform=", str11);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbW, ", lat=", d2, ", lng=");
        sbW.append(d3);
        sbW.append(", applicationName=");
        sbW.append(str12);
        return w.p(sbW, ", extraFields=", str13, ")");
    }
}
