package com.moengage.core.internal.notifier.action;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.push.PushManager;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.core.internal.push.pushamp.PushAmpHandler;
import com.moengage.core.internal.push.pushkit.PushKitHandler;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24475a;

    public /* synthetic */ b(int i2) {
        this.f24475a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24475a) {
            case 0:
                return "Core_ActionNotifier onEventTracked() : ";
            case 1:
                return "Core_ActionNotifier notifyObservers() : ";
            case 2:
                return "Core_StateNotifier addObserver() : ";
            case 3:
                return "Core_StateNotifier () : ";
            case 4:
                return "Core_StateNotifier notifyObservers() : ";
            case 5:
                return "Core_SdkTrackingStateNotifier addObserver() : ";
            case 6:
                return "Core_SdkTrackingStateNotifier notifyObservers() : ";
            case 7:
                return "Core_StateNotifier addObserver() : ";
            case 8:
                return "Core_StateNotifier () : ";
            case 9:
                return "Core_StateNotifier notifyObservers() : ";
            case 10:
                PushBaseHandler pushBaseHandler = PushManager.f24487a;
                try {
                    Object objNewInstance = Class.forName("com.moengage.hms.pushkit.internal.PushKitHandlerImpl").newInstance();
                    objNewInstance.getClass();
                    return (PushKitHandler) objNewInstance;
                } catch (Throwable unused) {
                    Lazy lazy = g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new b(13), 6);
                    return null;
                }
            case 11:
                PushBaseHandler pushBaseHandler2 = PushManager.f24487a;
                return "Core_PushManager loadBaseHandler() : PushBase module not found.";
            case 12:
                PushBaseHandler pushBaseHandler3 = PushManager.f24487a;
                return "Core_PushManager loadFcmHandler() : FCM module not found";
            case 13:
                PushBaseHandler pushBaseHandler4 = PushManager.f24487a;
                return "Core_PushManager loadPushKitHandler() : PushKit module not present.";
            case 14:
                PushBaseHandler pushBaseHandler5 = PushManager.f24487a;
                return "Core_PushManager onAppOpen() : ";
            case 15:
                PushAmpHandler pushAmpHandler = com.moengage.core.internal.push.pushamp.a.f24489a;
                return "Core_PushAmpManager loadHandler() : Push Amp Module not found.";
            case 16:
                return "Core_RemoteConfigHandler loadConfig() : Loading config from Disk.";
            case 17:
                return "Core_RemoteConfigHandler loadConfig() : ";
            case 18:
                return "Core_RemoteConfigHandler syncConfig() :";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_RemoteConfigHandler syncConfig() : App id missing cannot make config api call.";
            case 20:
                return "Core_RemoteConfigHandler syncConfig() : Will try to Syncing config";
            case 21:
                return "Core_RemoteConfigHandler syncConfig() : SDK Disabled.";
            case 22:
                return "Core_RemoteConfigHandler syncConfig() : ";
            case 23:
                return "Core_CoreRepository getSyncPendingDeviceAttributeDataPoints(): ";
            case 24:
                return "Core_CoreRepository updateSyncedDeviceDataPoints(): ";
            case 25:
                return "updateSyncedDeviceDataPoints(): ";
            case 26:
                return "Core_CoreRepository syncConfig() : SDK disabled or User state check failed.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_CoreRepository syncConfig() : Syncing config";
            case 28:
                return "Core_CoreRepository syncDeviceInfo() : Syncing device info";
            default:
                return "Core_CoreRepository syncReports(): ";
        }
    }

    public /* synthetic */ b(Object obj, int i2) {
        this.f24475a = i2;
    }
}
