package com.moengage.campaigns.core.internal.utils;

import androidx.camera.camera2.internal.l;
import com.google.mlkit.genai.common.GenAiException;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23917a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(String str, int i2) {
        this.f23917a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23917a;
        String str = this.b;
        switch (i2) {
            case 0:
                return w.k("CAMPAIGNS_CORE_1.4.0_MediaUtils fetchBitmap(): actual url ", str);
            case 1:
                return w.k("CAMPAIGNS_CORE_1.4.0_MediaUtils fetchBitmap(): mapped url ", str);
            case 2:
                return w.k("CAMPAIGNS_CORE_1.4.0_MediaUtils fetchBitmap(): Image download failed: ", str);
            case 3:
                return w.k("CAMPAIGNS_CORE_1.4.0_MediaUtils fetchAndSaveFile(): actual url ", str);
            case 4:
                return w.k("CAMPAIGNS_CORE_1.4.0_MediaUtils fetchAndSaveFile(): mapped url ", str);
            case 5:
                return w.k("CAMPAIGNS_CORE_1.4.0_MediaUtils fetchAndSaveFile(): asset download or saved failed: ", str);
            case 6:
                return w.k("Core_CoreInternalHelper initialiseSDKIfNotInitialised(): ", str);
            case 7:
                return "Core_ReportsManager backgroundSync() : SyncType: ".concat(str);
            case 8:
                return "Core_SyncHandler scheduleBackgroundSyncIfRequired() : SyncType: ".concat(str);
            case 9:
                return "Core_SyncHandler scheduleBackgroundSync() : Scheduling background sync, type: ".concat(str);
            case 10:
                return w.k("Core_UserAttributeHandler processUserUniqueId(): New User is identified with Id: ", str);
            case 11:
                return w.k("Core_CrashExceptionHandler processException(): ", str);
            case 12:
                return w.k("Core_StateNotifier onUserUniqueIdSet() : ", str);
            case 13:
                return "Core_StorageUtils clearEncryptedSharedPreferences(): deleting shared preferences : ".concat(str);
            case 14:
                return "Core_DatabaseUtils isFieldExists() : TableName: MESSAGES, Field Name: ".concat(str);
            case 15:
                return l.o(str, " ------Start of bundle extras------");
            case 16:
                return l.o(str, " -------End of bundle extras-------");
            case 17:
                return "FCM_8.2.0_TokenRegistrationHandler processPushToken() : Token: ".concat(str);
            case 18:
                return w.k("PushBase_9.5.0_ImageHelper getBitmapFromUrl(): Downloading Image - ", str);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return w.k("PushBase_9.5.0_MemoryCache removeImageFromCache(): Removing image from Cache -", str);
            case 20:
                return w.k("PushBase_9.5.0_PushProcessor serverSyncIfRequired() : Request type: ", str);
            case 21:
                return w.k("PushBase_9.5.0_StatsTracker addAttributesToProperties() : Error processing key: ", str);
            case 22:
                return w.m(str, " postNotification(): Posting Notification With Tag: ", str);
            case 23:
                return "PushBase_9.5.0_PermissionHandler trackNotificationStatusChangeEvent() : Event to track: ".concat(str);
            case 24:
                return w.k("PushBase_9.5.0_ActionParser actionFromJson() : Not a supported action : ", str);
            case 25:
                return w.k("PushBase_9.5.0_LocalRepositoryImpl getTemplatePayloadCursor() : ", str);
            case 26:
                return "PushBase_9.5.0_LocalRepositoryImpl getTemplatePayload() : ".concat(str);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return w.k("PushBase_9.5.0_LocalRepositoryImpl getCampaignPayloadForCampaignId() : ", str);
            case 28:
                return w.k("RichPush_6.4.1_IntentActionHandler handleProgressUpdateAction(): Notification Tag: ", str);
            default:
                return w.D("RichPush_6.4.1_IntentActionHandler handleProgressUpdateAction() : Notification Tag: ", str, " is in dismissed state, cancelling the progress update.");
        }
    }

    public /* synthetic */ a(String str, int i2, Object obj) {
        this.f23917a = i2;
        this.b = str;
    }
}
