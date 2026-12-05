package com.facebook.internal;

import android.R;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b7\b\u0086\u0001\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=¨\u0006>"}, d2 = {"com/facebook/internal/FeatureManager$Feature", "", "Lcom/facebook/internal/FeatureManager$Feature;", "", "code", "<init>", "(Ljava/lang/String;II)V", "", "toString", "()Ljava/lang/String;", "toKey", "I", "getParent", "()Lcom/facebook/internal/FeatureManager$Feature;", "parent", "Companion", "com/facebook/internal/h", "Unknown", "Core", "AppEvents", "CodelessEvents", "CloudBridge", "RestrictiveDataFiltering", "AAM", "PrivacyProtection", "SuggestedEvents", "IntelligentIntegrity", "ModelRequest", "ProtectedMode", "MACARuleMatching", "BlocklistEvents", "FilterRedactedEvents", "FilterSensitiveParams", "StdParamEnforcement", "BannedParamFiltering", "EventDeactivation", "OnDeviceEventProcessing", "OnDevicePostInstallEventProcessing", "IapLogging", "IapLoggingLib2", "IapLoggingLib5To7", "AndroidManualImplicitPurchaseDedupe", "AndroidManualImplicitSubsDedupe", "AndroidIAPSubscriptionAutoLogging", "Instrument", "CrashReport", "CrashShield", "ThreadCheck", "ErrorReport", "AnrReport", "Monitoring", "ServiceUpdateCompliance", "Megatron", "Elora", "GPSARATriggers", "GPSPACAProcessing", "GPSTopicsObservation", "Login", "ChromeCustomTabsPrefetching", "IgnoreAppSwitchToLoggedOut", "BypassAppSwitch", "Share", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum FeatureManager$Feature {
    Unknown(-1),
    Core(0),
    AppEvents(Streams.DEFAULT_BUFFER_SIZE),
    CodelessEvents(65792),
    CloudBridge(67584),
    RestrictiveDataFiltering(66048),
    AAM(66304),
    PrivacyProtection(66560),
    SuggestedEvents(66561),
    IntelligentIntegrity(66562),
    ModelRequest(66563),
    ProtectedMode(66564),
    MACARuleMatching(66565),
    BlocklistEvents(66566),
    FilterRedactedEvents(66567),
    FilterSensitiveParams(66568),
    StdParamEnforcement(R.attr.trimPathEnd),
    BannedParamFiltering(R.attr.trimPathOffset),
    EventDeactivation(66816),
    OnDeviceEventProcessing(67072),
    OnDevicePostInstallEventProcessing(67073),
    IapLogging(67328),
    IapLoggingLib2(67329),
    IapLoggingLib5To7(67330),
    AndroidManualImplicitPurchaseDedupe(67331),
    AndroidManualImplicitSubsDedupe(67332),
    AndroidIAPSubscriptionAutoLogging(67333),
    Instrument(131072),
    CrashReport(131328),
    CrashShield(131329),
    ThreadCheck(131330),
    ErrorReport(131584),
    AnrReport(131840),
    Monitoring(196608),
    ServiceUpdateCompliance(196864),
    Megatron(262144),
    Elora(327680),
    GPSARATriggers(393216),
    GPSPACAProcessing(458752),
    GPSTopicsObservation(524288),
    Login(16777216),
    ChromeCustomTabsPrefetching(R.attr.theme),
    IgnoreAppSwitchToLoggedOut(R.id.background),
    BypassAppSwitch(R.style.Animation),
    Share(33554432);


    @NotNull
    public static final h Companion = new h();
    private final int code;

    FeatureManager$Feature(int i2) {
        this.code = i2;
    }

    @NotNull
    public final FeatureManager$Feature getParent() {
        int i2 = this.code;
        if ((i2 & 255) > 0) {
            Companion.getClass();
            return h.a(i2 & (-256));
        }
        if ((65280 & i2) > 0) {
            Companion.getClass();
            return h.a(i2 & (-65536));
        }
        if ((16711680 & i2) > 0) {
            Companion.getClass();
            return h.a(i2 & (-16777216));
        }
        Companion.getClass();
        return h.a(0);
    }

    @NotNull
    public final String toKey() {
        return "FBSDKFeature" + this;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        switch (i.f16280a[ordinal()]) {
            case 1:
                return "CoreKit";
            case 2:
                return "AppEvents";
            case 3:
                return "CodelessEvents";
            case 4:
                return "RestrictiveDataFiltering";
            case 5:
                return "Instrument";
            case 6:
                return "CrashReport";
            case 7:
                return "CrashShield";
            case 8:
                return "ThreadCheck";
            case 9:
                return "ErrorReport";
            case 10:
                return "AnrReport";
            case 11:
                return "AAM";
            case 12:
                return "AppEventsCloudbridge";
            case 13:
                return "PrivacyProtection";
            case 14:
                return "SuggestedEvents";
            case 15:
                return "IntelligentIntegrity";
            case 16:
                return "StdParamEnforcement";
            case 17:
                return "ProtectedMode";
            case 18:
                return "BannedParamFiltering";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "MACARuleMatching";
            case 20:
                return "BlocklistEvents";
            case 21:
                return "FilterRedactedEvents";
            case 22:
                return "FilterSensitiveParams";
            case 23:
                return "ModelRequest";
            case 24:
                return "EventDeactivation";
            case 25:
                return "OnDeviceEventProcessing";
            case 26:
                return "OnDevicePostInstallEventProcessing";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "IAPLogging";
            case 28:
                return "IAPLoggingLib2";
            case 29:
                return "IAPLoggingLib5To7";
            case 30:
                return "AndroidManualImplicitPurchaseDedupe";
            case 31:
                return "AndroidManualImplicitSubsDedupe";
            case 32:
                return "AndroidIAPSubscriptionAutoLogging";
            case 33:
                return "Monitoring";
            case 34:
                return "Megatron";
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                return "Elora";
            case 36:
                return "GPSARATriggers";
            case 37:
                return "GPSPACAProcessing";
            case 38:
                return "GPSTopicsObservation";
            case 39:
                return "ServiceUpdateCompliance";
            case 40:
                return "LoginKit";
            case RequestError.NO_DEV_KEY /* 41 */:
                return "ChromeCustomTabsPrefetching";
            case 42:
                return "IgnoreAppSwitchToLoggedOut";
            case 43:
                return "BypassAppSwitch";
            case 44:
                return "ShareKit";
            default:
                return "unknown";
        }
    }
}
