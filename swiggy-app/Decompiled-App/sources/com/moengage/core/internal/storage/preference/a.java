package com.moengage.core.internal.storage.preference;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24598a;

    public /* synthetic */ a(int i2) {
        this.f24598a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24598a) {
            case 0:
                return "Core_EncryptedSharedPreferenceImpl putStringSet(): ";
            case 1:
                return "Core_EncryptedSharedPreferenceImpl getStringSet(): ";
            case 2:
                return "Core_EncryptedSharedPreferenceImpl putString(): ";
            case 3:
                return "Core_EncryptedSharedPreferenceImpl getString(): ";
            case 4:
                return "Core_EncryptedSharedPreferenceImpl getLong(): ";
            case 5:
                return "Core_EncryptedSharedPreferenceImpl putInt(): ";
            case 6:
                return "Core_EncryptedSharedPreferenceImpl putLong(): ";
            case 7:
                return "Core_EncryptedSharedPreferenceImpl getInt(): ";
            case 8:
                return "Core_EncryptedSharedPreferenceImpl getBoolean(): ";
            case 9:
                return "Core_EncryptedSharedPreferenceImpl putFloat(): ";
            case 10:
                return "Core_EncryptedSharedPreferenceImpl putBoolean(): ";
            case 11:
                Lazy lazy = com.moengage.core.internal.triggerevaluator.a.f24602a;
                return "Core_TriggerEvaluatorManager onDatabaseMigration() : ";
            case 12:
                return "Core_Utils jsonToMap() : ";
            case 13:
                return "Core_Utils jsonToBundle() : ";
            case 14:
                return "Core_DeviceUtils getAndroidId()";
            case 15:
                return "FCM_8.2.0_MoEFireBaseHelper passPushPayload() : ";
            case 16:
                return "FCM_8.2.0_FcmModuleManager onAppBackground() : ";
            case 17:
                return "FCM_8.2.0_TokenRegistrationHandler registerForPush() : ";
            case 18:
                return "FCM_8.2.0_TokenRegistrationHandler scheduleTokenRegistrationRetry() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "FCM_8.2.0_TokenRegistrationHandler processTokenRegistrationResult() : Task<InstanceIdResult> failed. ";
            case 20:
                return "FCM_8.2.0_TokenRegistrationHandler run() : Will attempt to register for token";
            case 21:
                return "FCM_8.2.0_TokenRegistrationHandler cancelTokenRegistrationRetry() : ";
            case 22:
                return "FCM_8.2.0_FcmStateObserver deInitialise(): ";
            case 23:
                return "PushAmp_6.3.0_BackgroundSyncManager scheduleBackgroundSync() : ";
            case 24:
                return "PushAmp_6.3.0_BackgroundSyncManager scheduleSyncWorker() : ";
            case 25:
                return "PushAmp_6.3.0_BackgroundSyncManager scheduleSyncJob() : ";
            case 26:
                return "PushAmp_6.3.0_BackgroundSyncManager scheduleSyncWorker() : complete";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "PushAmp_6.3.0_BackgroundSyncManager syncCampaigns() : ";
            case 28:
                return "PushAmp_6.3.0_BackgroundSyncManager syncCampaigns() : cannot trigger background sync, app is in foreground.";
            default:
                return "PushAmp_6.3.0_CampaignHandler showCampaigns() : ";
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f24598a = i2;
    }
}
