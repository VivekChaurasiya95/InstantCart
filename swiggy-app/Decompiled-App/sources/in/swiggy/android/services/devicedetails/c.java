package in.swiggy.android.services.devicedetails;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001a\u00101\u001a\u00020,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006R\u001c\u00107\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006¨\u00068"}, d2 = {"Lin/swiggy/android/services/devicedetails/c;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "", "a", "Ljava/lang/String;", "getAppVersionCode", "()Ljava/lang/String;", "appVersionCode", "b", "getDeviceId", CLConstants.SALT_FIELD_DEVICE_ID, "c", "getDeviceManufacturer", AnalyticsAttribute.DEVICE_MANUFACTURER_ATTRIBUTE, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getDeviceModel", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, "e", "getDeviceRooted", "deviceRooted", "", "f", "Ljava/lang/Double;", "getLatitude", "()Ljava/lang/Double;", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "g", "getLongitude", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "h", "getNetworkCarrier", "networkCarrier", "i", "getNetworkType", "networkType", "j", "getOsVersion", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, "k", "getPlatform", "platform", "l", "getPlayServiceVersion", "playServiceVersion", "", "m", "J", "getSequenceNumber", "()J", "sequenceNumber", "n", "getSid", "sid", "o", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c extends in.swiggy.android.tejas.feature.dataplatform.model.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("app_version_code")
    private final String appVersionCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("device_id")
    private final String deviceId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_manufacturer")
    private final String deviceManufacturer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_model")
    private final String deviceModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_rooted")
    private final String deviceRooted;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE)
    private final Double latitude;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)
    private final Double longitude;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("network_carrier")
    private final String networkCarrier = "-";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("network_type")
    private final String networkType;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("os_version")
    private final String osVersion;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("platform")
    private final String platform;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("play_service_version")
    private final String playServiceVersion;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sequence_number")
    private final long sequenceNumber;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("sid")
    private final String sid;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("user_id")
    private final String userId;

    public c(String str, String str2, String str3, String str4, String str5, Double d2, Double d3, String str6, String str7, String str8, String str9, long j2, String str10, String str11) {
        this.appVersionCode = str;
        this.deviceId = str2;
        this.deviceManufacturer = str3;
        this.deviceModel = str4;
        this.deviceRooted = str5;
        this.latitude = d2;
        this.longitude = d3;
        this.networkType = str6;
        this.osVersion = str7;
        this.platform = str8;
        this.playServiceVersion = str9;
        this.sequenceNumber = j2;
        this.sid = str10;
        this.userId = str11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.appVersionCode, cVar.appVersionCode) && Intrinsics.e(this.deviceId, cVar.deviceId) && Intrinsics.e(this.deviceManufacturer, cVar.deviceManufacturer) && Intrinsics.e(this.deviceModel, cVar.deviceModel) && Intrinsics.e(this.deviceRooted, cVar.deviceRooted) && Intrinsics.e(this.latitude, cVar.latitude) && Intrinsics.e(this.longitude, cVar.longitude) && Intrinsics.e(this.networkCarrier, cVar.networkCarrier) && Intrinsics.e(this.networkType, cVar.networkType) && Intrinsics.e(this.osVersion, cVar.osVersion) && Intrinsics.e(this.platform, cVar.platform) && Intrinsics.e(this.playServiceVersion, cVar.playServiceVersion) && this.sequenceNumber == cVar.sequenceNumber && Intrinsics.e(this.sid, cVar.sid) && Intrinsics.e(this.userId, cVar.userId);
    }

    public final int hashCode() {
        String str = this.appVersionCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deviceId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceManufacturer;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceModel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceRooted;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d2 = this.latitude;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        int iHashCode7 = (iHashCode6 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str6 = this.networkCarrier;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.networkType;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.osVersion;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.platform;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.playServiceVersion;
        int iC = l.c((iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.sequenceNumber);
        String str11 = this.sid;
        int iHashCode12 = (iC + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.userId;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        String str = this.appVersionCode;
        String str2 = this.deviceId;
        String str3 = this.deviceManufacturer;
        String str4 = this.deviceModel;
        String str5 = this.deviceRooted;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        String str6 = this.networkCarrier;
        String str7 = this.networkType;
        String str8 = this.osVersion;
        String str9 = this.platform;
        String str10 = this.playServiceVersion;
        long j2 = this.sequenceNumber;
        String str11 = this.sid;
        String str12 = this.userId;
        StringBuilder sbW = w.w("PostableDeviceDetails(appVersionCode=", str, ", deviceId=", str2, ", deviceManufacturer=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", deviceModel=", str4, ", deviceRooted=");
        sbW.append(str5);
        sbW.append(", latitude=");
        sbW.append(d2);
        sbW.append(", longitude=");
        sbW.append(d3);
        sbW.append(", networkCarrier=");
        sbW.append(str6);
        sbW.append(", networkType=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", osVersion=", str8, ", platform=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", playServiceVersion=", str10, ", sequenceNumber=");
        sbW.append(j2);
        sbW.append(", sid=");
        sbW.append(str11);
        return w.p(sbW, ", userId=", str12, ")");
    }
}
