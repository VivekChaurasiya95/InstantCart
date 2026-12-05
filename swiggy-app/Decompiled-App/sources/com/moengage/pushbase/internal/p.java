package com.moengage.pushbase.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24711a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24711a) {
            case 0:
                return "PushBase_9.5.0_Utils cancelAlarm(): ";
            case 1:
                return "PushBase_9.5.0_Utils getActionsFromBundle() : ";
            case 2:
                return "PushBase_9.5.0_Utils notifyTokenAvailable() : ";
            case 3:
                return "PushBase_9.5.0_Utils isValidAnimatedImageFormat() : ";
            case 4:
                return "PushBase_9.5.0_Utils scaleLandscapeBitmap() : ";
            case 5:
                return "PushBase_9.5.0_Utils deleteCachedImagesAsync() : ";
            case 6:
                return "PushBase_9.5.0_Utils deleteCachedImages(): Cannot proceed further campaignId is empty.";
            case 7:
                return "PushBase_9.5.0_Utils deleteCachedImages(): Deletion not required for persistent push notification clicked.";
            case 8:
                return "PushBase_9.5.0_Utils deleteCachedImages() : ";
            case 9:
                return "PushBase_9.5.0_Utils convertBundleToJsonString() : ";
            case 10:
                return "PushBase_9.5.0_ActionHandler trackAction() : Not a track action.";
            case 11:
                return "PushBase_9.5.0_ActionHandler trackAction() : Not a valid track type.";
            case 12:
                return "PushBase_9.5.0_ActionHandler navigationAction() : Not a navigation action";
            case 13:
                return "PushBase_9.5.0_ActionHandler snoozeAction() : Not a snooze action.";
            case 14:
                return "PushBase_9.5.0_ActionHandler remindLaterAction() : Not a remind later action";
            case 15:
                return "PushBase_9.5.0_ActionHandler onActionPerformed() : Did not find a suitable action";
            case 16:
                return "PushBase_9.5.0_ActionHandler customAction() : Not a custom action";
            case 17:
                return "PushBase_9.5.0_ActionHandler shareAction() : Not a share action.";
            case 18:
                return "PushBase_9.5.0_ActionHandler onActionPerformed() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "PushBase_9.5.0_ActionHandler copyAction() : Not a copy action";
            case 20:
                return "PushBase_9.5.0_ActionHandler dismissAction() : Not a dismiss action";
            case 21:
                return "PushBase_9.5.0_ActionHandler callAction() : Not a call action.";
            case 22:
                return "PushBase_9.5.0_ActionHandler callAction() : Not a valid phone number";
            case 23:
                return "PushBase_9.5.0_ClickHandler onClick() : ";
            case 24:
                return "PushBase_9.5.0_ClickHandler dismissNotificationAfterClick() : ";
            case 25:
                return "PushBase_9.5.0_ClickHandler dismissNotificationAfterClick() : Notification dismiss is disabled, will not dismiss";
            case 26:
                return "PushBase_9.5.0_ClickHandler dismissNotificationAfterClick() : Persistent notification, will not dismiss.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "PushBase_9.5.0_ClickHandler getClickIntentFlags() : ";
            case 28:
                return "PushBase_9.5.0_RedirectionHandler onHandleRedirection() : Will redirect user";
            default:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : synthesizing back-stack";
        }
    }
}
