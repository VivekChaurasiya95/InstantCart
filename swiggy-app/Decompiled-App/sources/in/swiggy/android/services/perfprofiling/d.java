package in.swiggy.android.services.perfprofiling;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.juspay.hyper.constants.Labels;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\t\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010.\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0004\u001a\u0004\b3\u0010\u0006R\u001c\u00107\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006R\u001c\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010\u0004\u001a\u0004\b9\u0010\u0006R\u001c\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010\u0006R\u001c\u0010@\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010\u0004\u001a\u0004\b?\u0010\u0006¨\u0006A"}, d2 = {"Lin/swiggy/android/services/perfprofiling/d;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "", "a", "Ljava/lang/String;", "getBattery", "()Ljava/lang/String;", "battery", "b", "getFrame", "frame", "c", "getLaunch", "launch", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getMemory", Labels.Device.MEMORY, "e", "getNetwork", "network", "f", "getStorage", "storage", "g", "getAppVersionCode", "appVersionCode", "h", "getApplicationName", "applicationName", "i", "getDeviceModel", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, "j", "getDeviceId", CLConstants.SALT_FIELD_DEVICE_ID, "k", "getName", "name", "l", "getOsVersion", AnalyticsAttribute.OS_VERSION_ATTRIBUTE, "", "m", "Ljava/lang/Long;", "getClientTimestamp", "()Ljava/lang/Long;", "clientTimestamp", "n", "getUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "o", "getSid", "sid", "p", "getDate", "date", "q", "getUniqueId", "uniqueId", "r", "getPlatform", "platform", "s", "getExtraParams", "extraParams", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d extends in.swiggy.android.tejas.feature.dataplatform.model.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("battery")
    private final String battery;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("frame")
    private final String frame;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("launch")
    private final String launch;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(Labels.Device.MEMORY)
    private final String memory;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("network")
    private final String network;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("storage")
    private final String storage;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("app_version_code")
    private final String appVersionCode;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("application_name")
    private final String applicationName;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_model")
    private final String deviceModel;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("device_id")
    private final String deviceId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("name")
    private final String name = "perf_profiling_performance_log";

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("os_version")
    private final String osVersion;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName("client_timestamp")
    private final Long clientTimestamp;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("user_id")
    private final String userId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("sid")
    private final String sid;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @SerializedName("date")
    private final String date;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @SerializedName("unique_id")
    private final String uniqueId;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @SerializedName("platform")
    private final String platform;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @SerializedName("extra_params")
    private final String extraParams;

    public d(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Long l2, String str12, String str13, String str14, String str15, String str16, String str17) {
        this.battery = str;
        this.frame = str2;
        this.launch = str3;
        this.memory = str4;
        this.network = str5;
        this.storage = str6;
        this.appVersionCode = str7;
        this.applicationName = str8;
        this.deviceModel = str9;
        this.deviceId = str10;
        this.osVersion = str11;
        this.clientTimestamp = l2;
        this.userId = str12;
        this.sid = str13;
        this.date = str14;
        this.uniqueId = str15;
        this.platform = str16;
        this.extraParams = str17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.battery, dVar.battery) && Intrinsics.e(this.frame, dVar.frame) && Intrinsics.e(this.launch, dVar.launch) && Intrinsics.e(this.memory, dVar.memory) && Intrinsics.e(this.network, dVar.network) && Intrinsics.e(this.storage, dVar.storage) && Intrinsics.e(this.appVersionCode, dVar.appVersionCode) && Intrinsics.e(this.applicationName, dVar.applicationName) && Intrinsics.e(this.deviceModel, dVar.deviceModel) && Intrinsics.e(this.deviceId, dVar.deviceId) && Intrinsics.e(this.name, dVar.name) && Intrinsics.e(this.osVersion, dVar.osVersion) && Intrinsics.e(this.clientTimestamp, dVar.clientTimestamp) && Intrinsics.e(this.userId, dVar.userId) && Intrinsics.e(this.sid, dVar.sid) && Intrinsics.e(this.date, dVar.date) && Intrinsics.e(this.uniqueId, dVar.uniqueId) && Intrinsics.e(this.platform, dVar.platform) && Intrinsics.e(this.extraParams, dVar.extraParams);
    }

    public final int hashCode() {
        String str = this.battery;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.frame;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.launch;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.memory;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.network;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.storage;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.appVersionCode;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.applicationName;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceModel;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.deviceId;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.name;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.osVersion;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l2 = this.clientTimestamp;
        int iHashCode13 = (iHashCode12 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str13 = this.userId;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.sid;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.date;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.uniqueId;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.platform;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.extraParams;
        return iHashCode18 + (str18 != null ? str18.hashCode() : 0);
    }

    public final String toString() {
        String str = this.battery;
        String str2 = this.frame;
        String str3 = this.launch;
        String str4 = this.memory;
        String str5 = this.network;
        String str6 = this.storage;
        String str7 = this.appVersionCode;
        String str8 = this.applicationName;
        String str9 = this.deviceModel;
        String str10 = this.deviceId;
        String str11 = this.name;
        String str12 = this.osVersion;
        Long l2 = this.clientTimestamp;
        String str13 = this.userId;
        String str14 = this.sid;
        String str15 = this.date;
        String str16 = this.uniqueId;
        String str17 = this.platform;
        String str18 = this.extraParams;
        StringBuilder sbW = w.w("PostablePerfProfilingPerformanceLog(battery=", str, ", frame=", str2, ", launch=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", memory=", str4, ", network=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", storage=", str6, ", appVersionCode=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", applicationName=", str8, ", deviceModel=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", deviceId=", str10, ", name=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", osVersion=", str12, ", clientTimestamp=");
        sbW.append(l2);
        sbW.append(", userId=");
        sbW.append(str13);
        sbW.append(", sid=");
        androidx.compose.ui.unit.a.z(sbW, str14, ", date=", str15, ", uniqueId=");
        androidx.compose.ui.unit.a.z(sbW, str16, ", platform=", str17, ", extraParams=");
        return l.v(sbW, str18, ")");
    }
}
