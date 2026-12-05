package com.moengage.core.internal.initialisation;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24147a;

    public /* synthetic */ g(Object obj, int i2) {
        this.f24147a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24147a) {
            case 0:
                return "Core_InitialisationHandler syncRemoteConfigIfRequired(): will try to sync config if required";
            case 1:
                return "Core_InitialisationHandler syncRemoteConfigIfRequired(): ";
            case 2:
                return "Core_InitialisationHandler updatePlatformInfoCache(): Platform Info Cache Updated, Value: " + com.moengage.core.internal.global.a.f24114d;
            case 3:
                return "Core_InitialisationHandler updatePlatformInfoCache() : ";
            case 4:
                return "Core_InitialisationHandler loadConfigurationFromDisk(): ";
            case 5:
                return "Core_InitialisationHandler loadConfigurationFromDisk(): debugger enabled";
            case 6:
                return "Core_InitialisationHandler loadConfigurationFromDisk(): debugger disabled";
            case 7:
                return "Core_InitialisationHandler onSdkInitialised(): will notify listeners";
            case 8:
                return "Core_InitialisationHandler onSdkInitialised() : ";
            case 9:
                return "Core_InitialisationHandler onSdkInitialised() : Notifying initialisation listeners";
            case 10:
                return "Core_InitialisationHandler initialiseSdk() : SDK version : " + com.moengage.core.internal.utils.d.l();
            case 11:
                return "Core_InitialisationHandler initialiseSdk(): Is SDK initialised on main thread: " + com.moengage.core.internal.utils.d.q();
            case 12:
                return "Core_InitialisationHandler initialiseSdk() : ";
            case 13:
                return "Core_InitialisationHandler initialiseSdk(): initialisation process started";
            case 14:
                return "Core_InitialisationHandler processInitialization(): ";
            case 15:
                return "Core_InitialisationHandler setupSDKEnvironment(): ";
            case 16:
                return "Core_ActivityIntentConsumer accept() : ";
            case 17:
                return "Core_ActivityIntentConsumer handleIntent() : ";
            case 18:
                return "Core_ActivityLifeCycleObserver onActivityResumed() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_ActivityLifeCycleObserver onActivityCreated() : ";
            case 20:
                return "Core_ActivityLifeCycleObserver onActivityStopped() : ";
            case 21:
                return "Core_ActivityLifeCycleObserver onActivityStarted() : ";
            case 22:
                return "Core_ActivityLifecycleHandler onStart() : ";
            case 23:
                return "Core_ActivityLifecycleHandler processActivityStart() : ";
            case 24:
                return "Core_ActivityLifecycleHandler processActivityStart() : processing app open";
            case 25:
                return "Core_ActivityLifecycleHandler onDestroyed() : ";
            case 26:
                return "Core_ActivityLifecycleHandler onStop() : ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_ActivityLifecycleHandler onCreate() : ";
            case 28:
                return "Core_ApplicationLifecycleHandler updateAdvertisingId() : ";
            default:
                return "Core_ApplicationLifecycleHandler updateFeatureConfigForOptOutIfRequired() : Sdk disabled, clear data";
        }
    }
}
