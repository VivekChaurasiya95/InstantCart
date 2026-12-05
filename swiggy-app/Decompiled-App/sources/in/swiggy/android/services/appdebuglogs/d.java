package in.swiggy.android.services.appdebuglogs;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010.\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u00101\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-R\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006R\u001c\u00107\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006¨\u00068"}, d2 = {"Lin/swiggy/android/services/appdebuglogs/d;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "b", "getScreenName", "screenName", "c", "getCategory", "category", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getApplicationName", "applicationName", "e", "getAppVersionCode", "appVersionCode", "f", "getAppVersion", "appVersion", "g", "getDeviceModel", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, "h", "getDeviceId", CLConstants.SALT_FIELD_DEVICE_ID, "i", "getOsVersion", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, "j", "getPlatform", "platform", "k", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "l", "getSid", "sid", "", "m", "Ljava/lang/Double;", "getLat", "()Ljava/lang/Double;", "lat", "n", "getLng", "lng", "o", "getDate", "date", "p", "getExtraParams", "extraParams", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d extends in.swiggy.android.tejas.feature.dataplatform.model.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("name")
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("screen_name")
    private final String screenName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("category")
    private final String category;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("application_name")
    private final String applicationName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("app_version_code")
    private final String appVersionCode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("app_version")
    private final String appVersion = "4.122.0";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_model")
    private final String deviceModel;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_id")
    private final String deviceId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("os_version")
    private final String osVersion;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("platform")
    private final String platform;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("user_id")
    private final String userId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sid")
    private final String sid;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lat")
    private final Double lat;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("lng")
    private final Double lng;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("date")
    private final String date;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("extra_params")
    private final String extraParams;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Double d2, Double d3, String str12, String str13) {
        this.name = str;
        this.screenName = str2;
        this.category = str3;
        this.applicationName = str4;
        this.appVersionCode = str5;
        this.deviceModel = str6;
        this.deviceId = str7;
        this.osVersion = str8;
        this.platform = str9;
        this.userId = str10;
        this.sid = str11;
        this.lat = d2;
        this.lng = d3;
        this.date = str12;
        this.extraParams = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.name, dVar.name) && Intrinsics.e(this.screenName, dVar.screenName) && Intrinsics.e(this.category, dVar.category) && Intrinsics.e(this.applicationName, dVar.applicationName) && Intrinsics.e(this.appVersionCode, dVar.appVersionCode) && Intrinsics.e(this.appVersion, dVar.appVersion) && Intrinsics.e(this.deviceModel, dVar.deviceModel) && Intrinsics.e(this.deviceId, dVar.deviceId) && Intrinsics.e(this.osVersion, dVar.osVersion) && Intrinsics.e(this.platform, dVar.platform) && Intrinsics.e(this.userId, dVar.userId) && Intrinsics.e(this.sid, dVar.sid) && Intrinsics.e(this.lat, dVar.lat) && Intrinsics.e(this.lng, dVar.lng) && Intrinsics.e(this.date, dVar.date) && Intrinsics.e(this.extraParams, dVar.extraParams);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.category;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.applicationName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.appVersionCode;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.appVersion;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deviceModel;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deviceId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.osVersion;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.platform;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.userId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.sid;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Double d2 = this.lat;
        int iHashCode13 = (iHashCode12 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.lng;
        int iHashCode14 = (iHashCode13 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str13 = this.date;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.extraParams;
        return iHashCode15 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.screenName;
        String str3 = this.category;
        String str4 = this.applicationName;
        String str5 = this.appVersionCode;
        String str6 = this.appVersion;
        String str7 = this.deviceModel;
        String str8 = this.deviceId;
        String str9 = this.osVersion;
        String str10 = this.platform;
        String str11 = this.userId;
        String str12 = this.sid;
        Double d2 = this.lat;
        Double d3 = this.lng;
        String str13 = this.date;
        String str14 = this.extraParams;
        StringBuilder sbW = w.w("PostableAppDebugLogs(name=", str, ", screenName=", str2, ", category=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", applicationName=", str4, ", appVersionCode=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", appVersion=", str6, ", deviceModel=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", deviceId=", str8, ", osVersion=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", platform=", str10, ", userId=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", sid=", str12, ", lat=");
        sbW.append(d2);
        sbW.append(", lng=");
        sbW.append(d3);
        sbW.append(", date=");
        return l.w(sbW, str13, ", extraParams=", str14, ")");
    }
}
