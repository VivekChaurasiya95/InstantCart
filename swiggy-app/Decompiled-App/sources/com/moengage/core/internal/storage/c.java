package com.moengage.core.internal.storage;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.storage.encrypted.EncryptedStorageHandler;
import com.moengage.core.model.IntegrationPartner;
import com.moengage.core.model.data.UserAttributeLevel;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24574a;

    public /* synthetic */ c(com.moengage.core.internal.system.a aVar, com.moengage.core.internal.utils.b bVar) {
        this.f24574a = 8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24574a) {
            case 0:
                return "Core_EncryptionHandler setUpStorage(): disabling storage encryption ";
            case 1:
                return "Core_EncryptionHandler setUpStorage(): enabling storage encryption ";
            case 2:
                return "Core_EncryptionHandler setUpStorage(): migrating shared pref ";
            case 3:
                return "Core_EncryptionHandler setUpStorage(): storage setup completed ";
            case 4:
                return "Core_EncryptionHandler setUpStorage() ";
            case 5:
                return "Core_EncryptionHandler storeCurrentState(): ";
            case 6:
                return new com.moengage.core.internal.repository.a();
            case 7:
                EncryptedStorageHandler encryptedStorageHandler = com.moengage.core.internal.storage.encrypted.a.f24594a;
                return "Core_EncryptedStorageManager loadHandler() : Encrypted Storage module not found.";
            case 8:
                return androidx.compose.ui.unit.a.m(com.moengage.core.internal.utils.b.class, "Core_AndroidMainThreadHandler handle() : executing: ");
            case 9:
                return "Core_AndroidMainThreadHandler handle() : ";
            case 10:
                return new com.moengage.core.internal.system.a();
            case 11:
                try {
                    Class.forName("com.moengage.trigger.evaluator.internal.TriggerEvaluatorHandlerImpl").newInstance().getClass();
                    throw new ClassCastException();
                } catch (Throwable unused) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new c(12), 6);
                    return null;
                }
            case 12:
                Lazy lazy2 = com.moengage.core.internal.triggerevaluator.a.f24602a;
                return "Core_TriggerEvaluatorManager loadHandler() : TriggerEvaluator module not integrated";
            case 13:
                return "Core_Utils cancelPendingJobSchedulers() : ";
            case 14:
                return "Core_Utils isUserRegistered(): User registration is enabled, but the user is not registered.";
            case 15:
                return "Core_Utils isUserRegistered(): User registration is enabled, all checks passed.";
            case 16:
                return "Core_Utils isUserRegistered(): User registration is not enabled, the check is not required.";
            case 17:
                return "Core_Utils getNetworkType() : ";
            case 18:
                return "Core_Utils hasPermission() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_Utils getIntegratedModuleInfo : failed loading modules";
            case 20:
                return "Core_Utils isMainThread() : ";
            case 21:
                return "Core_Utils getAppVersionMeta() : ";
            case 22:
                return IntegrationPartner._init_$_anonymous_();
            case 23:
                return UserAttributeLevel._init_$_anonymous_();
            case 24:
                return "FCM_8.2.0_MoEFireBaseHelper passPushToken() : Instance not initialised, cannot process further";
            case 25:
                return "FCM_8.2.0_FcmController processToken() : ";
            case 26:
                return "FCM_8.2.0_FcmModuleManager setupOnAppForeground() : Starting setup for FCM module";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "FCM_8.2.0_TokenRegistrationHandler registerForPush() : Will try to register for push";
            case 28:
                return "FCM_8.2.0_TokenRegistrationHandler registerForPush() : ";
            default:
                return "FCM_8.2.0_FcmStateObserver onStateChange(): ";
        }
    }

    public /* synthetic */ c(int i2) {
        this.f24574a = i2;
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f24574a = i2;
    }
}
