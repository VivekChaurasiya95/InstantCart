package com.moengage.core.internal.debugger.crashtracker;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.lifecycle.m;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24073a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24073a) {
            case 0:
                return "Core_CrashExceptionHandler uncaughtException(): processing crash";
            case 1:
                return "Core_CrashExceptionHandler uncaughtException(): ";
            case 2:
                return "Core_CrashExceptionHandler processException(): ";
            case 3:
                return "Core_CrashExceptionHandler processException(): crash tracker not enabled for instance";
            case 4:
                return "Core_CrashExceptionHandler saveCrashLogs(): ";
            case 5:
                return "Core_CrashExceptionHandler saveCrashLogs(): logs already synced or processed";
            case 6:
                return "Core_TaskHandlerImpl cancelAllJobs(): ";
            case 7:
                return "Core_DeInitialisationHandler deInitialiseSDK() : DeInitialisation started";
            case 8:
                return "Core_DeInitialisationHandler deInitialiseSDK(): DeInitialisation completed";
            case 9:
                return "Core_DeInitialisationHandler deInitialiseSDK() : ";
            case 10:
                return "Core_DeInitialisationHandler executorShutdown(): ";
            case 11:
                return "Core_DeInitialisationHandler deInitialiseModulesIfRequired() : ";
            case 12:
                return "Core_DeInitialisationHandler deInitialiseModulesIfRequired(): ";
            case 13:
                return "Core_DeInitialisationHandler removeCache() : ";
            case 14:
                return "Core_EnvironmentHandler clearCachedData() : ";
            case 15:
                return "Core_ApplicationLifecycleObserver onDestroy() : ";
            case 16:
                return "Core_ApplicationLifecycleObserver onStop() : ";
            case 17:
                return "Core_ApplicationLifecycleObserver onPause() : ";
            case 18:
                return "Core_GlobalApplicationLifecycleHandler onStop() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_GlobalApplicationLifecycleHandler onPause() : ";
            case 20:
                return "Core_GlobalApplicationLifecycleHandler onDestroy() : ";
            case 21:
                Set set = m.f24167a;
                return "Core_LifecycleManager deInitialiseObservers() : ";
            case 22:
                Set set2 = m.f24167a;
                return "Core_LifecycleManager removeProcessLifecycleObserver() : ";
            case 23:
                Set set3 = m.f24167a;
                return "Core_LifecycleManager removeProcessLifecycleObserver(): skipping removing observer";
            case 24:
                Set set4 = m.f24167a;
                return "Core_LifecycleManager removeProcessLifecycleObserver() : removing observer";
            case 25:
                Set set5 = m.f24167a;
                return "Core_LifecycleManager removeAllBackgroundListeners(): ";
            case 26:
                Set set6 = m.f24167a;
                return "Core_LifecycleManager unRegisterActivityLifecycleObserver() : ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Set set7 = m.f24167a;
                return "Core_LifecycleManager unRegisterActivityLifecycleObserver(): skipping removing observer";
            case 28:
                Set set8 = m.f24167a;
                return "Core_LifecycleManager unRegisterActivityLifecycleObserver() : removing observer";
            default:
                Set set9 = m.f24167a;
                return "Core_LifecycleManager onAppBackground() : Application goes to background.";
        }
    }
}
