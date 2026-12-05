package in.swiggy.android.swiggylynx.plugin.tns;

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
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002<;R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u0012\u0004\b\f\u0010\b\u001a\u0004\b\u000b\u0010\u0006R \u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0004\u0012\u0004\b\u000f\u0010\b\u001a\u0004\b\u000e\u0010\u0006R \u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0004\u0012\u0004\b\u0013\u0010\b\u001a\u0004\b\u0012\u0010\u0006R \u0010\u001b\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0004\u0012\u0004\b\u001e\u0010\b\u001a\u0004\b\u001d\u0010\u0006R \u0010#\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010\b\u001a\u0004\b#\u0010$R\"\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010\u0004\u0012\u0004\b(\u0010\b\u001a\u0004\b'\u0010\u0006R\"\u0010,\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b.\u0010\b\u001a\u0004\b,\u0010-R\"\u00102\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010\u0004\u0012\u0004\b1\u0010\b\u001a\u0004\b0\u0010\u0006R\"\u00106\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010\u0004\u0012\u0004\b5\u0010\b\u001a\u0004\b4\u0010\u0006R\"\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010\u0004\u0012\u0004\b9\u0010\b\u001a\u0004\b8\u0010\u0006¨\u0006="}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload;", "", "", "a", "Ljava/lang/String;", "getGooglePlayIntegrity", "()Ljava/lang/String;", "getGooglePlayIntegrity$annotations", "()V", "googlePlayIntegrity", "b", "isDxAppInstalled", "isDxAppInstalled$annotations", "c", "getCurrentAppVersion", "getCurrentAppVersion$annotations", "currentAppVersion", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getLocation", "getLocation$annotations", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/feature/tns/model/a;", "e", "Lin/swiggy/android/tejas/feature/tns/model/a;", "getPinLocation", "()Lin/swiggy/android/tejas/feature/tns/model/a;", "getPinLocation$annotations", "pinLocation", "f", "getIpAddress", "getIpAddress$annotations", "ipAddress", "", "g", "Z", "isRooted", "()Z", "isRooted$annotations", "h", "getUserAgent", "getUserAgent$annotations", "userAgent", "i", "Ljava/lang/Boolean;", "isOTPAutoRead", "()Ljava/lang/Boolean;", "isOTPAutoRead$annotations", "j", "getDeviceMake", "getDeviceMake$annotations", "deviceMake", "k", "getDeviceModel", "getDeviceModel$annotations", AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE, "l", "getInstallerPackageName", "getInstallerPackageName$annotations", "installerPackageName", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class TnsIngestionPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("googlePlayIntegrity")
    @NotNull
    private final String googlePlayIntegrity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("isDxAppInstalled")
    @NotNull
    private final String isDxAppInstalled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("currentAppVersion")
    @NotNull
    private final String currentAppVersion;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    @NotNull
    private final String location;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("pinLocation")
    @NotNull
    private final in.swiggy.android.tejas.feature.tns.model.a pinLocation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ipAddress")
    @NotNull
    private final String ipAddress;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isRooted")
    private final boolean isRooted;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("userAgent")
    private final String userAgent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isOTPAutoRead")
    private final Boolean isOTPAutoRead;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("deviceMake")
    private final String deviceMake;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE)
    private final String deviceModel;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("installerPackageName")
    private final String installerPackageName;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/tns/TnsIngestionPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return TnsIngestionPayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TnsIngestionPayload(int i2, String str, String str2, String str3, String str4, in.swiggy.android.tejas.feature.tns.model.a aVar, String str5, boolean z, String str6, Boolean bool, String str7, String str8, String str9) {
        if (4095 != (i2 & 4095)) {
            a2.b(i2, 4095, TnsIngestionPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.googlePlayIntegrity = str;
        this.isDxAppInstalled = str2;
        this.currentAppVersion = str3;
        this.location = str4;
        this.pinLocation = aVar;
        this.ipAddress = str5;
        this.isRooted = z;
        this.userAgent = str6;
        this.isOTPAutoRead = bool;
        this.deviceMake = str7;
        this.deviceModel = str8;
        this.installerPackageName = str9;
    }

    public static final /* synthetic */ void a(TnsIngestionPayload tnsIngestionPayload, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, tnsIngestionPayload.googlePlayIntegrity);
        bVar.z(serialDescriptor, 1, tnsIngestionPayload.isDxAppInstalled);
        bVar.z(serialDescriptor, 2, tnsIngestionPayload.currentAppVersion);
        bVar.z(serialDescriptor, 3, tnsIngestionPayload.location);
        bVar.C(serialDescriptor, 4, in.swiggy.android.tejas.feature.tns.model.a.C0125a.INSTANCE, tnsIngestionPayload.pinLocation);
        bVar.z(serialDescriptor, 5, tnsIngestionPayload.ipAddress);
        bVar.y(serialDescriptor, 6, tnsIngestionPayload.isRooted);
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 7, z1Var, tnsIngestionPayload.userAgent);
        bVar.i(serialDescriptor, 8, h.f88527a, tnsIngestionPayload.isOTPAutoRead);
        bVar.i(serialDescriptor, 9, z1Var, tnsIngestionPayload.deviceMake);
        bVar.i(serialDescriptor, 10, z1Var, tnsIngestionPayload.deviceModel);
        bVar.i(serialDescriptor, 11, z1Var, tnsIngestionPayload.installerPackageName);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TnsIngestionPayload)) {
            return false;
        }
        TnsIngestionPayload tnsIngestionPayload = (TnsIngestionPayload) obj;
        return Intrinsics.e(this.googlePlayIntegrity, tnsIngestionPayload.googlePlayIntegrity) && Intrinsics.e(this.isDxAppInstalled, tnsIngestionPayload.isDxAppInstalled) && Intrinsics.e(this.currentAppVersion, tnsIngestionPayload.currentAppVersion) && Intrinsics.e(this.location, tnsIngestionPayload.location) && Intrinsics.e(this.pinLocation, tnsIngestionPayload.pinLocation) && Intrinsics.e(this.ipAddress, tnsIngestionPayload.ipAddress) && this.isRooted == tnsIngestionPayload.isRooted && Intrinsics.e(this.userAgent, tnsIngestionPayload.userAgent) && Intrinsics.e(this.isOTPAutoRead, tnsIngestionPayload.isOTPAutoRead) && Intrinsics.e(this.deviceMake, tnsIngestionPayload.deviceMake) && Intrinsics.e(this.deviceModel, tnsIngestionPayload.deviceModel) && Intrinsics.e(this.installerPackageName, tnsIngestionPayload.installerPackageName);
    }

    public final int hashCode() {
        int iC = w.c(w.b((this.pinLocation.hashCode() + w.b(w.b(w.b(this.googlePlayIntegrity.hashCode() * 31, 31, this.isDxAppInstalled), 31, this.currentAppVersion), 31, this.location)) * 31, 31, this.ipAddress), 31, this.isRooted);
        String str = this.userAgent;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isOTPAutoRead;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.deviceMake;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deviceModel;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.installerPackageName;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.googlePlayIntegrity;
        String str2 = this.isDxAppInstalled;
        String str3 = this.currentAppVersion;
        String str4 = this.location;
        in.swiggy.android.tejas.feature.tns.model.a aVar = this.pinLocation;
        String str5 = this.ipAddress;
        boolean z = this.isRooted;
        String str6 = this.userAgent;
        Boolean bool = this.isOTPAutoRead;
        String str7 = this.deviceMake;
        String str8 = this.deviceModel;
        String str9 = this.installerPackageName;
        StringBuilder sbW = w.w("TnsIngestionPayload(googlePlayIntegrity=", str, ", isDxAppInstalled=", str2, ", currentAppVersion=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", location=", str4, ", pinLocation=");
        sbW.append(aVar);
        sbW.append(", ipAddress=");
        sbW.append(str5);
        sbW.append(", isRooted=");
        androidx.compose.ui.unit.a.B(sbW, z, ", userAgent=", str6, ", isOTPAutoRead=");
        k.A(sbW, bool, ", deviceMake=", str7, ", deviceModel=");
        return l.w(sbW, str8, ", installerPackageName=", str9, ")");
    }

    public TnsIngestionPayload(String str, String str2, String str3, String str4, in.swiggy.android.tejas.feature.tns.model.a aVar, String str5, boolean z, Boolean bool, String str6) {
        String str7 = Build.MANUFACTURER;
        String str8 = Build.MODEL;
        str3.getClass();
        this.googlePlayIntegrity = str;
        this.isDxAppInstalled = str2;
        this.currentAppVersion = str3;
        this.location = str4;
        this.pinLocation = aVar;
        this.ipAddress = str5;
        this.isRooted = z;
        this.userAgent = "Swiggy-Android";
        this.isOTPAutoRead = bool;
        this.deviceMake = str7;
        this.deviceModel = str8;
        this.installerPackageName = str6;
    }
}
