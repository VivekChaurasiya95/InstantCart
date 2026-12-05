package com.moengage.pushbase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24668a;
    public final /* synthetic */ com.moengage.pushbase.model.d b;

    public /* synthetic */ a(com.moengage.pushbase.model.d dVar, int i2) {
        this.f24668a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24668a;
        com.moengage.pushbase.model.d dVar = this.b;
        switch (i2) {
            case 0:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyAnimatedImageStyle(): Applied Big Picture with Animated Image : " + dVar.f24763k;
            case 1:
                return "buildImageNotification(): Applied Big Picture with Image : " + dVar.f24758f;
            case 2:
                return "PushBase_9.5.0_BigPictureNotificationBuilder applyAnimatedImageStyle(): Animated Image URL is not in a supported format , " + dVar.f24763k;
            case 3:
                boolean z = dVar.f24762j.f24725d;
                return Boolean.valueOf(!z || (z && com.moengage.pushbase.internal.richnotification.a.f24722a != null));
            case 4:
                return "PushBase_9.5.0_ConditionValidator hasMinimumDisplayCriteriaMet() : Validating minimum display criteria, campaign-id: ".concat((String) dVar.f24753a);
            case 5:
                return "PushBase_9.5.0_ConditionValidator hasMinimumDisplayCriteriaMet() : Minimum display criteria met, campaign-id: ".concat((String) dVar.f24753a);
            case 6:
                return "PushBase_9.5.0_NotificationHandler getNotificationIntent() : Fetching notification intent. " + dVar;
            case 7:
                return "PushBase_9.5.0_NotificationHandler storeCampaignId() : Storing campaign id: ".concat((String) dVar.f24753a);
            default:
                return "PushBase_9.5.0_ClickHandler dismissNotificationAfterClick() : Campaign-id: ".concat((String) dVar.f24753a);
        }
    }

    public /* synthetic */ a(Object obj, com.moengage.pushbase.model.d dVar, int i2) {
        this.f24668a = i2;
        this.b = dVar;
    }
}
