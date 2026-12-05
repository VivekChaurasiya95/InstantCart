package com.moengage.richnotification.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24814a;

    public /* synthetic */ i(int i2) {
        this.f24814a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24814a) {
            case 0:
                return "RichPush_6.4.1_RichPushTimerUtils dismissNotificationOnTimerExpiry(): Dismiss Notification on Timer Expiry";
            case 1:
                return "RichPush_6.4.1_RichPushTimerUtils setUpTimerAndProgressComponents(): endTime is -1";
            case 2:
                return "setProgressUpdateProperties() : total Duration  left is in notin the range of 15 minutes to 12 hours.";
            case 3:
                return "RichPush_6.4.1_RichPushUtils onLogout() : ";
            case 4:
                return "RichPush_6.4.1_RichPushUtils clearNotificationsAndCancelAlarms() : NotificationId is Blank";
            case 5:
                return "RichPush_6.4.1_RichPushUtils getTemplateLayout() : Big layout selected";
            case 6:
                return "RichPush_6.4.1_RichPushUtils getTemplateLayout() : Big small selected";
            case 7:
                return "RichPush_6.4.1_RichPushUtils getDecoratedStyleTemplateLayout(): Small layout selected";
            case 8:
                return "RichPush_6.4.1_RichPushUtils getDecoratedStyleTemplateLayout(): Default layout selected";
            case 9:
                return "RichPush_6.4.1_CarouselBuilder buildSimpleCarousel() : Does not have minimum text.";
            case 10:
                return "RichPush_6.4.1_CarouselBuilder downloadAndSaveImages() : Downloading images for template.";
            case 11:
                return "RichPush_6.4.1_CarouselBuilder downloadAndSaveImages() : ";
            case 12:
                return "RichPush_6.4.1_CarouselBuilder run() : ";
            case 13:
                return "RichPush_6.4.1_CarouselBuilder buildSimpleCarousel() : Will attempt to build carousal notification.";
            case 14:
                return "RichPush_6.4.1_CarouselBuilder buildSimpleCarousel() : ";
            case 15:
                return "RichPush_6.4.1_CarouselBuilder removeFailedImagesFromPayload() : Will remove failed images from payload.";
            case 16:
                return "RichPush_6.4.1_CarouselBuilder buildAutoStartCarousel() : Building auto start carousel.";
            case 17:
                return "RichPush_6.4.1_ImageBannerBuilder buildCollapsedImageBanner() : Will try to build image banner template";
            case 18:
                return "RichPush_6.4.1_ImageBannerBuilder buildCollapsedImageBanner() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBannerText() : Will try to build image banner text.";
            case 20:
                return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBannerText() : Unknown widget. Ignoring";
            case 21:
                return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBannerText() : ";
            case 22:
                return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBanner() : Will try to build image banner.";
            case 23:
                return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBanner() : ";
            case 24:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildCollapsedStylizedBasic() : Will try to build collapsed stylised basic template";
            case 25:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildCollapsedStylizedBasic() : Does not have minimum text.";
            case 26:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildCollapsedStylizedBasic() : ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildExpandedStylizedBasic() : Does not have minimum text.";
            case 28:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildExpandedStylizedBasic() : Will build stylized basic template.";
            default:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildExpandedStylizedBasic() : Exception ";
        }
    }
}
