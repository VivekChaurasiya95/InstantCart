package in.swiggy.android.tejas.feature.fingerprint;

import android.os.Build;
import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.otpparser.Constants;
import defpackage.w;
import in.swiggy.android.tejas.feature.dataplatform.model.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b,\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001c\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R\u001a\u0010\u001e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006R\u001a\u0010 \u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001a\u0010\"\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0017\u001a\u0004\b#\u0010\u0019R\u001a\u0010$\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006R\u001a\u0010&\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001a\u0010(\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006R\u001a\u0010*\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006R\u001a\u0010,\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u001a\u0010/\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00103\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u001a\u00105\u001a\u00020.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00102R\u001a\u00107\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\u0004\u001a\u0004\b8\u0010\u0006R\u001a\u00109\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010\u0004\u001a\u0004\b:\u0010\u0006R\u001a\u0010;\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010\u0017\u001a\u0004\b<\u0010\u0019R\u001c\u0010=\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010\u0004\u001a\u0004\b>\u0010\u0006R\u001c\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010\u0004\u001a\u0004\b@\u0010\u0006R\u001c\u0010A\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010\u0004\u001a\u0004\bB\u0010\u0006R\u001c\u0010C\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\u0004\u001a\u0004\bD\u0010\u0006R\u001a\u0010E\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010\u0017\u001a\u0004\bE\u0010\u0019R\u001a\u0010F\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010\u0004\u001a\u0004\bG\u0010\u0006R\u001a\u0010H\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010\u0004\u001a\u0004\bI\u0010\u0006R\u001a\u0010J\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010\u0017\u001a\u0004\bK\u0010\u0019R\u001a\u0010L\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\u0017\u001a\u0004\bM\u0010\u0019R\u001a\u0010N\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010\u0017\u001a\u0004\bO\u0010\u0019R\u001a\u0010P\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bP\u0010\u0004\u001a\u0004\bQ\u0010\u0006R\u001a\u0010R\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010\u0004\u001a\u0004\bS\u0010\u0006R\u001a\u0010T\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010\u0017\u001a\u0004\bU\u0010\u0019R\u001a\u0010V\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u0010\u0004\u001a\u0004\bW\u0010\u0006R\u001a\u0010X\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010\u0004\u001a\u0004\bY\u0010\u0006¨\u0006Z"}, d2 = {"Lin/swiggy/android/tejas/feature/fingerprint/a;", "Lin/swiggy/android/tejas/feature/dataplatform/model/b;", "", "androidId", "Ljava/lang/String;", "getAndroidId", "()Ljava/lang/String;", "androidVersion", "getAndroidVersion", "appVersion", "getAppVersion", "buildDisplayId", "getBuildDisplayId", "buildFingerprint", "getBuildFingerprint", "primaryCarrier", "getPrimaryCarrier", "cpuProcessor", "getCpuProcessor", "cpuHardware", "getCpuHardware", "", "deAppInstalled", "Z", "getDeAppInstalled", "()Z", "manufacturerName", "getManufacturerName", "modelName", "getModelName", "internalStorage", "getInternalStorage", "memoryInformation", "getMemoryInformation", "rootStatus", "getRootStatus", "kernelName", "getKernelName", "kernelVersion", "getKernelVersion", "kernelArchitecture", "getKernelArchitecture", "localLanguage", "getLocalLanguage", "localTimezone", "getLocalTimezone", "", "screenResolutionHeight", "I", "getScreenResolutionHeight", "()I", "screenResolutionWidth", "getScreenResolutionWidth", "screenDensity", "getScreenDensity", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "getPackageName", "signature", "getSignature", "permissionLocation", "getPermissionLocation", "wifiSSID", "getWifiSSID", "wifiMacAddress", "getWifiMacAddress", "ipAddress", "getIpAddress", "googleAdvertiserId", "getGoogleAdvertiserId", "isEmulator", "sessionId", "getSessionId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "getUserId", "workProfileEnabled", "getWorkProfileEnabled", "appFilesDirPathInvalid", "getAppFilesDirPathInvalid", "deviceModelVmos", "getDeviceModelVmos", "appFilesDirPath", "getAppFilesDirPath", "profiles", "getProfiles", "developerModeEnabled", "getDeveloperModeEnabled", "integrityApiResponse", "getIntegrityApiResponse", "integrityApiError", "getIntegrityApiError", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a extends b {

    @SerializedName("android_id")
    @NotNull
    private final String androidId;

    @SerializedName("android_version")
    @NotNull
    private final String androidVersion;

    @SerializedName("app_files_dir_path")
    @NotNull
    private final String appFilesDirPath;

    @SerializedName("app_files_dir_path_invalid")
    private final boolean appFilesDirPathInvalid;

    @SerializedName("app_version")
    @NotNull
    private final String appVersion;

    @SerializedName("build_display_id")
    @NotNull
    private final String buildDisplayId;

    @SerializedName("build_fingerprint")
    @NotNull
    private final String buildFingerprint;

    @SerializedName("cpu_hardware")
    @NotNull
    private final String cpuHardware;

    @SerializedName("cpu_processor")
    @NotNull
    private final String cpuProcessor;

    @SerializedName("de_app_installed")
    private final boolean deAppInstalled;

    @SerializedName("developer_mode_enabled")
    private final boolean developerModeEnabled;

    @SerializedName("device_model_vmos")
    private final boolean deviceModelVmos;

    @SerializedName("google_advertiser_id")
    private final String googleAdvertiserId;

    @SerializedName("play_integrity_api_error_code")
    @NotNull
    private final String integrityApiError;

    @SerializedName("play_integrity_api_response")
    @NotNull
    private final String integrityApiResponse;

    @SerializedName("internal_storage")
    @NotNull
    private final String internalStorage;

    @SerializedName("ip_address")
    private final String ipAddress;

    @SerializedName("emulator_status")
    private final boolean isEmulator;

    @SerializedName("kernel_architecture")
    @NotNull
    private final String kernelArchitecture;

    @SerializedName("kernel_name")
    @NotNull
    private final String kernelName;

    @SerializedName("kernel_version")
    @NotNull
    private final String kernelVersion;

    @SerializedName("local_language")
    @NotNull
    private final String localLanguage;

    @SerializedName("local_timezone")
    @NotNull
    private final String localTimezone;

    @SerializedName("manufacturer_name")
    @NotNull
    private final String manufacturerName;

    @SerializedName("memory_information")
    @NotNull
    private final String memoryInformation;

    @SerializedName("model_name")
    @NotNull
    private final String modelName;

    @SerializedName(Constants.PACKAGE_NAME)
    @NotNull
    private final String packageName;

    @SerializedName("permission_location")
    private final boolean permissionLocation;

    @SerializedName("primary_carrier")
    private final String primaryCarrier;

    @SerializedName("profiles")
    @NotNull
    private final String profiles;

    @SerializedName("root_status")
    private final boolean rootStatus;

    @SerializedName("screen_density")
    private final int screenDensity;

    @SerializedName("screen_resolution_height")
    private final int screenResolutionHeight;

    @SerializedName("screen_resolution_width")
    private final int screenResolutionWidth;

    @SerializedName("session_id")
    @NotNull
    private final String sessionId;

    @SerializedName("signature")
    @NotNull
    private final String signature;

    @SerializedName("user_id")
    @NotNull
    private final String userId;

    @SerializedName("wifi_mac_address")
    private final String wifiMacAddress;

    @SerializedName("wifi_ssid")
    private final String wifiSSID;

    @SerializedName("work_profile_enabled")
    private final boolean workProfileEnabled;

    public a(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, String str8, boolean z2, String str9, String str10, String str11, String str12, String str13, int i2, int i3, int i4, String str14, String str15, boolean z3, String str16, String str17, String str18, String str19, boolean z4, String str20, String str21, boolean z5, boolean z6, boolean z7, String str22, String str23, boolean z8, String str24, String str25) {
        String str26 = Build.VERSION.RELEASE;
        String str27 = Build.DISPLAY;
        String str28 = Build.FINGERPRINT;
        androidx.compose.ui.unit.a.w(str, str26, str27, str28, str5);
        androidx.compose.ui.unit.a.w(str6, str9, str10, str11, str12);
        androidx.compose.ui.unit.a.w(str13, str14, str20, str21, str22);
        this.androidId = str;
        this.androidVersion = str26;
        this.appVersion = "4.122.0";
        this.buildDisplayId = str27;
        this.buildFingerprint = str28;
        this.primaryCarrier = str2;
        this.cpuProcessor = str3;
        this.cpuHardware = str4;
        this.deAppInstalled = z;
        this.manufacturerName = str5;
        this.modelName = str6;
        this.internalStorage = str7;
        this.memoryInformation = str8;
        this.rootStatus = z2;
        this.kernelName = str9;
        this.kernelVersion = str10;
        this.kernelArchitecture = str11;
        this.localLanguage = str12;
        this.localTimezone = str13;
        this.screenResolutionHeight = i2;
        this.screenResolutionWidth = i3;
        this.screenDensity = i4;
        this.packageName = str14;
        this.signature = str15;
        this.permissionLocation = z3;
        this.wifiSSID = str16;
        this.wifiMacAddress = str17;
        this.ipAddress = str18;
        this.googleAdvertiserId = str19;
        this.isEmulator = z4;
        this.sessionId = str20;
        this.userId = str21;
        this.workProfileEnabled = z5;
        this.appFilesDirPathInvalid = z6;
        this.deviceModelVmos = z7;
        this.appFilesDirPath = str22;
        this.profiles = str23;
        this.developerModeEnabled = z8;
        this.integrityApiResponse = str24;
        this.integrityApiError = str25;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.androidId, aVar.androidId) && Intrinsics.e(this.androidVersion, aVar.androidVersion) && Intrinsics.e(this.appVersion, aVar.appVersion) && Intrinsics.e(this.buildDisplayId, aVar.buildDisplayId) && Intrinsics.e(this.buildFingerprint, aVar.buildFingerprint) && Intrinsics.e(this.primaryCarrier, aVar.primaryCarrier) && Intrinsics.e(this.cpuProcessor, aVar.cpuProcessor) && Intrinsics.e(this.cpuHardware, aVar.cpuHardware) && this.deAppInstalled == aVar.deAppInstalled && Intrinsics.e(this.manufacturerName, aVar.manufacturerName) && Intrinsics.e(this.modelName, aVar.modelName) && Intrinsics.e(this.internalStorage, aVar.internalStorage) && Intrinsics.e(this.memoryInformation, aVar.memoryInformation) && this.rootStatus == aVar.rootStatus && Intrinsics.e(this.kernelName, aVar.kernelName) && Intrinsics.e(this.kernelVersion, aVar.kernelVersion) && Intrinsics.e(this.kernelArchitecture, aVar.kernelArchitecture) && Intrinsics.e(this.localLanguage, aVar.localLanguage) && Intrinsics.e(this.localTimezone, aVar.localTimezone) && this.screenResolutionHeight == aVar.screenResolutionHeight && this.screenResolutionWidth == aVar.screenResolutionWidth && this.screenDensity == aVar.screenDensity && Intrinsics.e(this.packageName, aVar.packageName) && Intrinsics.e(this.signature, aVar.signature) && this.permissionLocation == aVar.permissionLocation && Intrinsics.e(this.wifiSSID, aVar.wifiSSID) && Intrinsics.e(this.wifiMacAddress, aVar.wifiMacAddress) && Intrinsics.e(this.ipAddress, aVar.ipAddress) && Intrinsics.e(this.googleAdvertiserId, aVar.googleAdvertiserId) && this.isEmulator == aVar.isEmulator && Intrinsics.e(this.sessionId, aVar.sessionId) && Intrinsics.e(this.userId, aVar.userId) && this.workProfileEnabled == aVar.workProfileEnabled && this.appFilesDirPathInvalid == aVar.appFilesDirPathInvalid && this.deviceModelVmos == aVar.deviceModelVmos && Intrinsics.e(this.appFilesDirPath, aVar.appFilesDirPath) && Intrinsics.e(this.profiles, aVar.profiles) && this.developerModeEnabled == aVar.developerModeEnabled && Intrinsics.e(this.integrityApiResponse, aVar.integrityApiResponse) && Intrinsics.e(this.integrityApiError, aVar.integrityApiError);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(w.b(this.androidId.hashCode() * 31, 31, this.androidVersion), 31, this.appVersion), 31, this.buildDisplayId), 31, this.buildFingerprint);
        String str = this.primaryCarrier;
        int iC = w.c(w.b(w.b(l.b(this.screenDensity, l.b(this.screenResolutionWidth, l.b(this.screenResolutionHeight, w.b(w.b(w.b(w.b(w.b(w.c(w.b(w.b(w.b(w.b(w.c(w.b(w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.cpuProcessor), 31, this.cpuHardware), 31, this.deAppInstalled), 31, this.manufacturerName), 31, this.modelName), 31, this.internalStorage), 31, this.memoryInformation), 31, this.rootStatus), 31, this.kernelName), 31, this.kernelVersion), 31, this.kernelArchitecture), 31, this.localLanguage), 31, this.localTimezone), 31), 31), 31), 31, this.packageName), 31, this.signature), 31, this.permissionLocation);
        String str2 = this.wifiSSID;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.wifiMacAddress;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ipAddress;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.googleAdvertiserId;
        return this.integrityApiError.hashCode() + w.b(w.c(w.b(w.b(w.c(w.c(w.c(w.b(w.b(w.c((iHashCode3 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.isEmulator), 31, this.sessionId), 31, this.userId), 31, this.workProfileEnabled), 31, this.appFilesDirPathInvalid), 31, this.deviceModelVmos), 31, this.appFilesDirPath), 31, this.profiles), 31, this.developerModeEnabled), 31, this.integrityApiResponse);
    }

    public final String toString() {
        String str = this.androidId;
        String str2 = this.androidVersion;
        String str3 = this.appVersion;
        String str4 = this.buildDisplayId;
        String str5 = this.buildFingerprint;
        String str6 = this.primaryCarrier;
        String str7 = this.cpuProcessor;
        String str8 = this.cpuHardware;
        boolean z = this.deAppInstalled;
        String str9 = this.manufacturerName;
        String str10 = this.modelName;
        String str11 = this.internalStorage;
        String str12 = this.memoryInformation;
        boolean z2 = this.rootStatus;
        String str13 = this.kernelName;
        String str14 = this.kernelVersion;
        String str15 = this.kernelArchitecture;
        String str16 = this.localLanguage;
        String str17 = this.localTimezone;
        int i2 = this.screenResolutionHeight;
        int i3 = this.screenResolutionWidth;
        int i4 = this.screenDensity;
        String str18 = this.packageName;
        String str19 = this.signature;
        boolean z3 = this.permissionLocation;
        String str20 = this.wifiSSID;
        String str21 = this.wifiMacAddress;
        String str22 = this.ipAddress;
        String str23 = this.googleAdvertiserId;
        boolean z4 = this.isEmulator;
        String str24 = this.sessionId;
        String str25 = this.userId;
        boolean z5 = this.workProfileEnabled;
        boolean z6 = this.appFilesDirPathInvalid;
        boolean z7 = this.deviceModelVmos;
        String str26 = this.appFilesDirPath;
        String str27 = this.profiles;
        boolean z8 = this.developerModeEnabled;
        String str28 = this.integrityApiResponse;
        String str29 = this.integrityApiError;
        StringBuilder sbW = w.w("PostableDeviceFingerprint(androidId=", str, ", androidVersion=", str2, ", appVersion=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", buildDisplayId=", str4, ", buildFingerprint=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", primaryCarrier=", str6, ", cpuProcessor=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", cpuHardware=", str8, ", deAppInstalled=");
        androidx.compose.ui.unit.a.B(sbW, z, ", manufacturerName=", str9, ", modelName=");
        androidx.compose.ui.unit.a.z(sbW, str10, ", internalStorage=", str11, ", memoryInformation=");
        androidx.compose.ui.unit.a.A(sbW, str12, ", rootStatus=", z2, ", kernelName=");
        androidx.compose.ui.unit.a.z(sbW, str13, ", kernelVersion=", str14, ", kernelArchitecture=");
        androidx.compose.ui.unit.a.z(sbW, str15, ", localLanguage=", str16, ", localTimezone=");
        androidx.compose.ui.unit.a.y(sbW, str17, ", screenResolutionHeight=", i2, ", screenResolutionWidth=");
        l.B(i3, i4, ", screenDensity=", ", packageName=", sbW);
        androidx.compose.ui.unit.a.z(sbW, str18, ", signature=", str19, ", permissionLocation=");
        androidx.compose.ui.unit.a.B(sbW, z3, ", wifiSSID=", str20, ", wifiMacAddress=");
        androidx.compose.ui.unit.a.z(sbW, str21, ", ipAddress=", str22, ", googleAdvertiserId=");
        androidx.compose.ui.unit.a.A(sbW, str23, ", isEmulator=", z4, ", sessionId=");
        androidx.compose.ui.unit.a.z(sbW, str24, ", userId=", str25, ", workProfileEnabled=");
        com.airbnb.lottie.compose.a.A(sbW, z5, ", appFilesDirPathInvalid=", z6, ", deviceModelVmos=");
        androidx.compose.ui.unit.a.B(sbW, z7, ", appFilesDirPath=", str26, ", profiles=");
        androidx.compose.ui.unit.a.A(sbW, str27, ", developerModeEnabled=", z8, ", integrityApiResponse=");
        return l.w(sbW, str28, ", integrityApiError=", str29, ")");
    }
}
