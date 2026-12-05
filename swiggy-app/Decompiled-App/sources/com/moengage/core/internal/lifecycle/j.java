package com.moengage.core.internal.lifecycle;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.data.DeviceAttributeType;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24164a;

    public /* synthetic */ j(int i2) {
        this.f24164a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24164a) {
            case 0:
                Set set = m.f24167a;
                return "Core_LifecycleManager onAppBackground() : Executing App background task";
            case 1:
                Set set2 = m.f24167a;
                return "Core_LifecycleManager onAppBackground() : Executed App background task";
            case 2:
                Set set3 = m.f24167a;
                return "Core_LifecycleManager updateFirstOpenStatus(): Updating is First App open Status";
            case 3:
                Set set4 = m.f24167a;
                return "Core_LifecycleManager updateFirstOpenStatus(): Storing isFirstAppOpen as false.";
            case 4:
                Set set5 = m.f24167a;
                return "Core_LifecycleManager updateFirstOpenStatus(): ";
            case 5:
                Set set6 = m.f24167a;
                return "Core_LifecycleManager notifyListeners() : ";
            case 6:
                Set set7 = m.f24167a;
                return "Core_LifecycleManager deInitialiseObservers(): skipping de-initialisation";
            case 7:
                Set set8 = m.f24167a;
                return "Core_LifecycleManager deInitialiseObservers(): ";
            case 8:
                r rVar = com.moengage.core.internal.logger.e.f24174a;
                return "Core__LogUtil getSerializedEncodedData():";
            case 9:
                com.moengage.core.internal.logger.m mVar = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager setupRemoteConfigLogger() : ";
            case 10:
                com.moengage.core.internal.logger.m mVar2 = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager disableLogger() : disabling remote logging";
            case 11:
                com.moengage.core.internal.logger.m mVar3 = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager disableLogger() : logs already disabled";
            case 12:
                com.moengage.core.internal.logger.m mVar4 = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager addRemoteAdaptersIfRequired() : ";
            case 13:
                com.moengage.core.internal.logger.m mVar5 = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager addRemoteAdaptersIfRequired() : initialising global remote logging";
            case 14:
                com.moengage.core.internal.logger.m mVar6 = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager addRemoteAdaptersIfRequired() : adding instance remote log adapters";
            case 15:
                return DeviceAttributeType._init_$_anonymous_();
            case 16:
                LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
                return "Core_Notifier onLogoutStarted() : ";
            case 17:
                LinkedHashMap linkedHashMap2 = com.moengage.core.internal.notifier.c.f24479a;
                return "Core_Notifier notifySdkDeInitialised() : ";
            case 18:
                LinkedHashMap linkedHashMap3 = com.moengage.core.internal.notifier.c.f24479a;
                return "Core_Notifier onLogoutCompleted() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_ActionNotifier onUserAttributeTracked() : ";
            case 20:
                return "Core_StateNotifier onLogoutStarted() : ";
            case 21:
                return "Core_StateNotifier onLogoutCompleted() : ";
            case 22:
                return "Core_CoreRepository saveCrashTrace(): ";
            case 23:
                return "Core_CoreRepository syncLogs() : Syncing logs.";
            case 24:
                return "Core_CoreRepository syncLogs() : ";
            case 25:
                return "saveCrashTrace(): ";
            case 26:
                return "Core_CoreRepository deleteSyncedCrashes(): ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "deleteSyncedCrashes(): ";
            case 28:
                return "Core_CoreRepository saveSyncedCrashData(): ";
            default:
                return "saveSyncedCrashData(): ";
        }
    }
}
