package com.moengage.pushbase.internal.repository.local;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24720a;

    public /* synthetic */ a(int i2) {
        this.f24720a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24720a) {
            case 0:
                return "PushBase_9.5.0_DatabaseMigrationHelper migratePushRepostCampaignsTable() : migration completed";
            case 1:
                return "PushBase_9.5.0_DatabaseMigrationHelper migratePushRepostCampaignsTable() : ";
            case 2:
                return "PushBase_9.5.0_LocalRepositoryImpl getPushPermissionRequestCount() : ";
            case 3:
                return "PushBase_9.5.0_LocalRepositoryImpl storeCampaignId() : ";
            case 4:
                return "PushBase_9.5.0_LocalRepositoryImpl updateNotificationClick() : Cannot update click, received time not present";
            case 5:
                return "PushBase_9.5.0_LocalRepositoryImpl updateNotificationClick() : ";
            case 6:
                return "PushBase_9.5.0_LocalRepositoryImpl getLastCampaignWithNotificationId() : ";
            case 7:
                return "PushBase_9.5.0_LocalRepositoryImpl getTemplatePayloadCursor() : ";
            case 8:
                return "PushBase_9.5.0_LocalRepositoryImpl doesCampaignExistInInbox() : ";
            case 9:
                return "PushBase_9.5.0_LocalRepositoryImpl getTemplatePayload() : ";
            case 10:
                return "PushBase_9.5.0_LocalRepositoryImpl updatePushPermissionRequestCount() : ";
            case 11:
                return "PushBase_9.5.0_LocalRepositoryImpl getCampaignPayloadsForActiveCampaigns() : ";
            case 12:
                return "PushBase_9.5.0_LocalRepositoryImpl clearData() : ";
            case 13:
                return "PushBase_9.5.0_LocalRepositoryImpl storeCampaign() : ";
            case 14:
                return "PushBase_9.5.0_LocalRepositoryImpl doesCampaignExists() : ";
            case 15:
                return "PushBase_9.5.0_LocalRepositoryImpl isLatestNotification() : ";
            case 16:
                return "PushBase_9.5.0_LocalRepositoryImpl getCampaignPayloadForCampaignId() : ";
            case 17:
                return "PushBase_9.5.0_MarshallingHelper cursorToTemplateCampaignEntity(): ";
            case 18:
                return "PushBase_9.5.0_MarshallingHelper jsonToBundle() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "PushBase_9.5.0_NavigationAction writeToParcel()";
            case 20:
                return "PushBase_9.5.0_PushMessageListener onSelfHandledNotificationReceived() : Callback for self-handled notification received.";
            case 21:
                return "PushBase_9.5.0_PushMessageListener onNotificationClick() : ";
            case 22:
                return "PushBase_9.5.0_PushMessageListener isNotificationRequired() : ";
            case 23:
                return "RichPush_6.4.1_DefaultActionUpdater updateDefaultAction() : Not a valid default action.";
            case 24:
                return "RichPush_6.4.1_Evaluator getExpandedType() : ";
            case 25:
                return "RichPush_6.4.1_Evaluator getCollapsedType() : ";
            case 26:
                return "RichPush_6.4.1_IntentActionHandler handleAction() : ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "RichPush_6.4.1_IntentActionHandler handleProgressUpdateAction() : will update progress value in the notification";
            case 28:
                return "RichPush_6.4.1_IntentActionHandler handleTimerExpiryAction() : ";
            default:
                return "RichPush_6.4.1_RichPushTimerUtils cancelAlarmIfAny(): ";
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f24720a = i2;
    }
}
