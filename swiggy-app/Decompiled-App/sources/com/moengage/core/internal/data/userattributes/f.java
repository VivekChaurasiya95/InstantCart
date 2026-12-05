package com.moengage.core.internal.data.userattributes;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.sdk.debugger.internal.SDKDebuggerHandlerImpl;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24064a;

    public /* synthetic */ f(int i2) {
        this.f24064a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24064a) {
            case 0:
                return "Core_UserAttributeHandler setUniqueId() : Not a supported Datatype. Supported Data-types: String, Int, Long, Double.";
            case 1:
                return "Core_UserAttributeHandler trackUserAttribute() : ";
            case 2:
                return "Core_UserAttributeHandler trackUserAttribute()";
            case 3:
                return "Core_UserAttributeHandler trackUserAttribute() : Filtering null values in Array if exists";
            case 4:
                return "Core_UserIdentityHandler onRemoteConfigUpdate() : ";
            case 5:
                return "Core_UserIdentityHandler onRemoteConfigUpdate() : No identifiers to update.";
            case 6:
                return "Core_UserIdentityHandler onRemoteConfigUpdate() : uid is not an identifier, nothing to copy.";
            case 7:
                return "Core_UserIdentityHandler onRemoteConfigUpdate() : USER_ATTRIBUTE_UNIQUE_ID is null or blank, nothing to copy";
            case 8:
                return "Core_UserIdentityHandler onRemoteConfigUpdate() : uid already present in stored identifiers, nothing to copy.";
            case 9:
                try {
                    Object objNewInstance = SDKDebuggerHandlerImpl.class.newInstance();
                    if (objNewInstance instanceof SDKDebuggerHandlerImpl) {
                        return (SDKDebuggerHandlerImpl) objNewInstance;
                    }
                    return null;
                } catch (Throwable unused) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new f(10), 6);
                    return null;
                }
            case 10:
                Lazy lazy2 = com.moengage.core.internal.debugger.b.f24072a;
                return "Core_SDKDebuggerManager loadHandler() : SDKDebugger module not found";
            case 11:
                return "Core_CrashSyncHandler syncPendingCrashLogs(): ";
            case 12:
                return "Core_CrashSyncHandler syncPendingCrashLogs(): Crash tracker not enabled";
            case 13:
                return "Core_CrashSyncHandler syncPendingCrashLogs(): no remaining crashes to sync";
            case 14:
                return "Core_CrashSyncHandler syncPendingCrashLogs(): failed to sync log";
            case 15:
                return "Core_CrashSyncHandler syncPendingCrashLogs(): ";
            case 16:
            case 17:
                return "Core_CrashSyncHandler syncPendingCrashLogsAsync(): ";
            case 18:
                return "Core_CrashTrackerManager register(): ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_CrashTrackerManager registerUnCaughtExceptionHandler(): ";
            case 20:
                return "Core_AsyncHandler submit() : Executor is shutdown";
            case 21:
                return "Core_AsyncHandler submit() : ";
            case 22:
                return "Core_AsyncHandler execute() : Executor is shutdown";
            case 23:
                return "Core_AsyncHandler execute() : ";
            case 24:
                return "Core_TaskHandlerImpl submitRunnable() : ";
            case 25:
                return "Core_TaskHandlerImpl executeRunnable() : ";
            case 26:
                return "Core_CoreFeaturesProvider trackInitialisationConfigUsage(): ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_FeaturesUsageTracker getUsage(): ";
            case 28:
                return "Core_FeaturesUsageTracker setupUsageTracker(): ";
            default:
                return "Core_FeaturesUsageTracker setupUsageTracker(): resetting feature usage tracking";
        }
    }

    public /* synthetic */ f(Object obj, int i2) {
        this.f24064a = i2;
    }
}
