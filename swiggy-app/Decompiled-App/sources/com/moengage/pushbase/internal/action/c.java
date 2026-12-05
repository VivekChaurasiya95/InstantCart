package com.moengage.pushbase.internal.action;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.pushbase.internal.fragments.DatePickerFragment;
import com.moengage.pushbase.internal.fragments.LaterDialogFragment;
import com.moengage.pushbase.internal.fragments.TimePickerFragment;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24672a;

    public /* synthetic */ c(int i2) {
        this.f24672a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24672a) {
            case 0:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : ";
            case 1:
                return "PushBase_9.5.0_RedirectionHandler onHandleRedirection() : Processing default notification click";
            case 2:
                return "PushBase_9.5.0_RedirectionHandler onHandleRedirection() : Will inflate deeplink";
            case 3:
                return "PushBase_9.5.0_RedirectionHandler onHandleRedirection() : building back-stack";
            case 4:
                return "PushBase_9.5.0_RedirectionHandler onHandleRedirection() : ";
            case 5:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : Not a valid action";
            case 6:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : Web View Disabled";
            case 7:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : Not a valid action.";
            case 8:
                return DatePickerFragment.lambda$onCancel$1();
            case 9:
                return DatePickerFragment.lambda$onDateSet$0();
            case 10:
                return DatePickerFragment.lambda$onDismiss$2();
            case 11:
                return LaterDialogFragment.lambda$onCreateDialog$0();
            case 12:
                return LaterDialogFragment.lambda$onCreateDialog$1();
            case 13:
                return TimePickerFragment.lambda$onTimeSet$0();
            case 14:
                return TimePickerFragment.lambda$onCancel$1();
            case 15:
                return TimePickerFragment.lambda$onDismiss$2();
            case 16:
                return "PushBase_9.5.0_PushBaseStateObserver deInitialise(): ";
            case 17:
                return "PushBase_9.5.0_PermissionHandler trackNotificationStatusChangeEvent(): ";
            case 18:
                return "PushBase_9.5.0_PermissionHandler trackNotificationStatusChangeEvent(): Tracking permission change event.";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "PushBase_9.5.0_PermissionHandler trackNotificationStatusChangeEvent() : ";
            case 20:
                return "PushBase_9.5.0_PermissionHandler onPermissionGranted() : ";
            case 21:
                return "PushBase_9.5.0_PermissionHandler notifyListeners() : ";
            case 22:
                return "PushBase_9.5.0_Parser getText() : ";
            case 23:
                return "PushBase_9.5.0_Parser hasTemplate() : ";
            case 24:
                return "PushBase_9.5.0_Parser actionButtonsFromJson() : ";
            case 25:
                return "PushBase_9.5.0_Parser buttonFromJson() : ";
            case 26:
                return "PushBase_9.5.0_DatabaseMigrationHelper migrateCampaignListTable() : will migrate data";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "PushBase_9.5.0_DatabaseMigrationHelper migrateCampaignListTable() : migration completed";
            case 28:
                return "PushBase_9.5.0_DatabaseMigrationHelper migrateCampaignListTable() : ";
            default:
                return "PushBase_9.5.0_DatabaseMigrationHelper migratePushRepostCampaignsTable() : will migrate data";
        }
    }
}
