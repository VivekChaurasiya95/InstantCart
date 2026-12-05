package com.moengage.pushbase.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24704a;

    public /* synthetic */ n(int i2) {
        this.f24704a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24704a) {
            case 0:
                return "PushBase_9.5.0_PushHelper isSelfHandledNotification() : ";
            case 1:
                return "PushBase_9.5.0_PushHelper handleNotificationCancelled() : ";
            case 2:
                return "PushBase_9.5.0_PushHelper navigateToNotificationSettings(): ";
            case 3:
                return "PushBase_9.5.0_PushHelper navigateToSettings() : ";
            case 4:
                return "PushBase_9.5.0_PushHelper requestNotificationPermission() : requesting push permission if needed";
            case 5:
                return "PushBase_9.5.0_PushHelper requestNotificationPermission() : notification permission already granted.";
            case 6:
                return "PushBase_9.5.0_PushHelper requestPushPermission() : Cannot request permission on devices below Android 13";
            case 7:
                return "PushBase_9.5.0_PushHelper handlePushPayload(): ";
            case 8:
                return "PushBase_9.5.0_PushProcessor logNotificationClicked() : SDK Disabled.";
            case 9:
                return "PushBase_9.5.0_PushProcessor logNotificationClicked() : ";
            case 10:
                return "PushBase_9.5.0_PushProcessor serverSyncIfRequired() : Sync APIs if required.";
            case 11:
                return "PushBase_9.5.0_PushProcessor serverSyncIfRequired() : ";
            case 12:
                return "PushBase_9.5.0_PushSourceProcessor getSourceForCampaign() : ";
            case 13:
                return "PushBase_9.5.0_PushSourceProcessor getSourceForCampaign() : processing source from moe_action";
            case 14:
                return "PushBase_9.5.0_PushSourceProcessor getSourceForCampaign() : processing source for default action";
            case 15:
                return "PushBase_9.5.0_PushSourceProcessor getTrafficFromAction() : ";
            case 16:
                return "PushBase_9.5.0_StatsTracker logNotificationDismissed() : ";
            case 17:
                return "PushBase_9.5.0_StatsTracker addAttributesToProperties() : ";
            case 18:
                return "PushBase_9.5.0_StatsTracker addTemplateMetaToProperties() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "PushBase_9.5.0_StatsTracker logNotificationClick() : ";
            case 20:
                return "PushBase_9.5.0_StatsTracker logNotificationClick() : Campaign id not present";
            case 21:
                return "PushBase_9.5.0_StatsTracker logNotificationImpression() : Campaign Id empty";
            case 22:
                return "PushBase_9.5.0_StatsTracker logNotificationImpression() : ";
            case 23:
                return "PushBase_9.5.0_Utils clearData() : ";
            case 24:
                return "PushBase_9.5.0_Utils getNotificationPayload(): Parsing notification payload.";
            case 25:
                return "PushBase_9.5.0_Utils cancelRemindLaterAlarm(): ";
            case 26:
                return "PushBase_9.5.0_Utils addNotificationToInboxIfRequired() : Will not add notification to inbox. Skip enabled.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "PushBase_9.5.0_Utils addNotificationToInboxIfRequired() : ";
            case 28:
                return "PushBase_9.5.0_Utils addPayloadToUri() : ";
            default:
                return "PushBase_9.5.0_Utils cancelSnoozeAlarm(): ";
        }
    }

    public /* synthetic */ n(Object obj, int i2) {
        this.f24704a = i2;
    }
}
