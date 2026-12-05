package in.swiggy.android.tejas.feature.tns.model;

import android.os.Build;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001a\u0010\u001d\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/feature/tns/model/c;", "", "", "googlePlayIntegrity", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "isDxAppInstalled", "l", FirebaseAnalytics.Param.LOCATION, "h", "Lin/swiggy/android/tejas/feature/tns/model/a;", "pinLocation", "Lin/swiggy/android/tejas/feature/tns/model/a;", "i", "()Lin/swiggy/android/tejas/feature/tns/model/a;", "ipAddress", "g", "currentAppVersion", "a", "", "isRooted", "Ljava/lang/Boolean;", "n", "()Ljava/lang/Boolean;", "customerId", "b", "sessionId", "j", "userAgent", "k", "isOTPAutoRead", "m", "deviceMake", "c", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "installerPackageName", "f", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("currentAppVersion")
    private final String currentAppVersion;

    @SerializedName("customerId")
    private final String customerId;

    @SerializedName("deviceMake")
    private final String deviceMake;

    @SerializedName(AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE)
    private final String deviceModel;

    @SerializedName("googlePlayIntegrity")
    private final String googlePlayIntegrity;

    @SerializedName("installerPackageName")
    private final String installerPackageName;

    @SerializedName("ipAddress")
    private final String ipAddress;

    @SerializedName("isDxAppInstalled")
    private final String isDxAppInstalled;

    @SerializedName("isOTPAutoRead")
    private final Boolean isOTPAutoRead;

    @SerializedName("isRooted")
    private final Boolean isRooted;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private final String location;

    @SerializedName("pinLocation")
    private final a pinLocation;

    @SerializedName("sessionId")
    private final String sessionId;

    @SerializedName("userAgent")
    @NotNull
    private final String userAgent;

    public c(String str, String str2, String str3, a aVar, String str4, Boolean bool, String str5, String str6, Boolean bool2, String str7) {
        String str8 = Build.MANUFACTURER;
        String str9 = Build.MODEL;
        this.googlePlayIntegrity = str;
        this.isDxAppInstalled = str2;
        this.location = str3;
        this.pinLocation = aVar;
        this.ipAddress = str4;
        this.currentAppVersion = "1895";
        this.isRooted = bool;
        this.customerId = str5;
        this.sessionId = str6;
        this.userAgent = "Swiggy-Android";
        this.isOTPAutoRead = bool2;
        this.deviceMake = str8;
        this.deviceModel = str9;
        this.installerPackageName = str7;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCurrentAppVersion() {
        return this.currentAppVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeviceMake() {
        return this.deviceMake;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getGooglePlayIntegrity() {
        return this.googlePlayIntegrity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.googlePlayIntegrity, cVar.googlePlayIntegrity) && Intrinsics.e(this.isDxAppInstalled, cVar.isDxAppInstalled) && Intrinsics.e(this.location, cVar.location) && Intrinsics.e(this.pinLocation, cVar.pinLocation) && Intrinsics.e(this.ipAddress, cVar.ipAddress) && Intrinsics.e(this.currentAppVersion, cVar.currentAppVersion) && Intrinsics.e(this.isRooted, cVar.isRooted) && Intrinsics.e(this.customerId, cVar.customerId) && Intrinsics.e(this.sessionId, cVar.sessionId) && Intrinsics.e(this.userAgent, cVar.userAgent) && Intrinsics.e(this.isOTPAutoRead, cVar.isOTPAutoRead) && Intrinsics.e(this.deviceMake, cVar.deviceMake) && Intrinsics.e(this.deviceModel, cVar.deviceModel) && Intrinsics.e(this.installerPackageName, cVar.installerPackageName);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getInstallerPackageName() {
        return this.installerPackageName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    public final int hashCode() {
        String str = this.googlePlayIntegrity;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.isDxAppInstalled;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.location;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        a aVar = this.pinLocation;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str4 = this.ipAddress;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.currentAppVersion;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isRooted;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.customerId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sessionId;
        int iB = w.b((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.userAgent);
        Boolean bool2 = this.isOTPAutoRead;
        int iHashCode9 = (iB + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.deviceMake;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceModel;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.installerPackageName;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final a getPinLocation() {
        return this.pinLocation;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getIsDxAppInstalled() {
        return this.isDxAppInstalled;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getIsOTPAutoRead() {
        return this.isOTPAutoRead;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getIsRooted() {
        return this.isRooted;
    }

    public final String toString() {
        String str = this.googlePlayIntegrity;
        String str2 = this.isDxAppInstalled;
        String str3 = this.location;
        a aVar = this.pinLocation;
        String str4 = this.ipAddress;
        String str5 = this.currentAppVersion;
        Boolean bool = this.isRooted;
        String str6 = this.customerId;
        String str7 = this.sessionId;
        String str8 = this.userAgent;
        Boolean bool2 = this.isOTPAutoRead;
        String str9 = this.deviceMake;
        String str10 = this.deviceModel;
        String str11 = this.installerPackageName;
        StringBuilder sbW = w.w("TnsRequestData(googlePlayIntegrity=", str, ", isDxAppInstalled=", str2, ", location=");
        sbW.append(str3);
        sbW.append(", pinLocation=");
        sbW.append(aVar);
        sbW.append(", ipAddress=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", currentAppVersion=", str5, ", isRooted=");
        k.A(sbW, bool, ", customerId=", str6, ", sessionId=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", userAgent=", str8, ", isOTPAutoRead=");
        k.A(sbW, bool2, ", deviceMake=", str9, ", deviceModel=");
        return l.w(sbW, str10, ", installerPackageName=", str11, ")");
    }
}
