package com.moengage.pushbase.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24687a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24687a) {
            case 0:
                return "PushBase_9.5.0_NotificationHandler buildTemplate() : Will try to build rich notification.";
            case 1:
                return "PushBase_9.5.0_NotificationHandler postSummaryNotificationIfRequired(): ";
            case 2:
                return "PushBase_9.5.0_NotificationHandler handleSelfHandledNotification() : Processing self-handled notification.";
            case 3:
                return "PushBase_9.5.0_NotificationHandler handleSelfHandledNotification() : Error processing self-handled notification.";
            case 4:
                return "PushBase_9.5.0_NotificationHandler cancelAlarmForPreviousNotification() : ";
            case 5:
                return "PushBase_9.5.0_NotificationHandler notifyPostNotificationReceived() : Passing onPostNotificationReceived() callback if required";
            case 6:
                return "PushBase_9.5.0_NotificationHandler processInboxOnlyCampaign() : Campaign need not be shown in notification drawer. Will be saved in inbox.";
            case 7:
                return "PushBase_9.5.0_NotificationHandler notifyNotificationReceived() : Notifying notification received if required.";
            case 8:
                return "PushBase_9.5.0_NotificationHandler buildNotification() : ";
            case 9:
                return "PushBase_9.5.0_NotificationHandler onNotificationClick() : Will process notification click.";
            case 10:
                return "PushBase_9.5.0_NotificationHandler buildNotification() : Applying Big Text Style";
            case 11:
                return "PushBase_9.5.0_NotificationHandler handleShowMultipleNotification() : showMultipleNotification is disabled, cancelling notification update.";
            case 12:
                return "PushBase_9.5.0_NotificationHandler postNotificationProcessing() : ";
            case 13:
                return "PushBase_9.5.0_NotificationHandler postNotificationProcessing() : Will add campaign to inbox if needed";
            case 14:
                return "PushBase_9.5.0_NotificationHandler postNotificationProcessing() : completed postNotificationProcessing()";
            case 15:
                return "PushBase_9.5.0_NotificationHandler removeExistingNotificationFromDrawerIfAny() : ";
            case 16:
                return "PushBase_9.5.0_NotificationHandler processServerDrivenConfig() : Processing server driven config";
            case 17:
                return "PushBase_9.5.0_NotificationHandler onNotificationClick() : SDK processing notification click";
            case 18:
                return "PushBase_9.5.0_NotificationHandler onNotificationClick() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Will process notification payload.";
            case 20:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : ";
            case 21:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Campaign should only be saved in inbox, will save and return.";
            case 22:
                return "PushBase_9.5.0_PushHelper handlePushPayload() : ";
            case 23:
                return "PushBase_9.5.0_PushHelper handlePushPayload() : MoEngage SDK is not initialised, or initialised for a different environment.";
            case 24:
                return "PushBase_9.5.0_PushHelper updatePushPermissionRequestCount(): 1";
            case 25:
                return "PushBase_9.5.0_PushHelper updatePushPermissionRequestCount() : ";
            case 26:
                return "PushBase_9.5.0_PushHelper trackPushPermissionOptInAttemptedForAllInstances(): ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "PushBase_9.5.0_PushHelper trackPushPermissionOptInAttemptedForAllInstances() : ";
            case 28:
                return "PushBase_9.5.0_PushHelper logNotificationClick() : Will process notification click";
            default:
                return "PushBase_9.5.0_PushHelper createMoEngageChannels() : ";
        }
    }
}
