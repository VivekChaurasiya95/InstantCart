package com.moengage.pushamp.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24630a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24630a) {
            case 0:
                return "PushAmp_6.3.0_PushAmpController onLogout() : ";
            case 1:
                return "PushAmp_6.3.0_PushAmpController clearData() : ";
            case 2:
                return "PushAmp_6.3.0_PushAmpController deInitialise(): ";
            case 3:
                return "PushAmp_6.3.0_PushAmpController deInitialise() : ";
            case 4:
                return "PushAmp_6.3.0_PushAmpModuleManager onAppBackground() : ";
            case 5:
                return "PushBase_9.5.0_MoEPushHelper isFromMoEngagePlatform() : ";
            case 6:
                return "PushBase_9.5.0_MoEPushHelper isFromMoEngagePlatform() : ";
            case 7:
                return "PushBase_9.5.0_BigPictureNotificationBuilder buildNotificationWithBigPicture: Attempting to add big picture style.";
            case 8:
                return "PushBase_9.5.0_BigPictureNotificationBuilder buildNotificationWithBigPicture: No valid image style found.";
            case 9:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyImageStyleIfExists(): Image Url is null or blank";
            case 10:
                return "buildImageNotification(): Bitmap is null, cannot build Big Picture style";
            case 11:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyAnimatedImageStyle(): Animated Image URL is null or blank.";
            case 12:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyAnimatedImageStyle(): Animated Image not supported on current Android version.";
            case 13:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyAnimatedImageStyle(): Animated Image not supported on current OEM";
            case 14:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyAnimatedImageStyle():  Cannot fetch animated image url";
            case 15:
                return "PushBase_9.5.0_ConditionValidator hasMinimumDisplayCriteriaMet() : Not a valid payload.";
            case 16:
                return "PushBase_9.5.0_ConditionValidator hasMinimumDisplayCriteriaMet() : required meta to display push is missing";
            case 17:
                return "PushBase_9.5.0_ImageHelper getBitmapFromUrl(): Image Url is Blank";
            case 18:
                return "PushBase_9.5.0_MemoryCache removeImageFromCache(): Image Url is Blank";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "PushBase_9.5.0_MemoryCache removeImageFromCache() : ";
            case 20:
                return "PushBase_9.5.0_NotificationBuilder applyBigTextStyle() : Applying Big Text Style for the notification";
            case 21:
                return "PushBase_9.5.0_NotificationBuilder setNotificationLargeIcon(): Setting Large Icon Failed.";
            case 22:
                return "PushBase_9.5.0_NotificationBuilder addActionButtonToNotification() : Adding action buttons";
            case 23:
                return "PushBase_9.5.0_NotificationBuilder addActionButtonToNotification() : ";
            case 24:
                return "PushBase_9.5.0_NotificationHandler notifyNotificationCleared() : Notifying notification Clear/dismiss";
            case 25:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Collapse Failed, applying big text style";
            case 26:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Re-Rendering backup not required";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Build image notification.";
            case 28:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : re-posting not required.";
            default:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : Posting Notification Update as silent";
        }
    }
}
