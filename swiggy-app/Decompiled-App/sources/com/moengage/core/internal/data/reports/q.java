package com.moengage.core.internal.data.reports;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24045a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ q(Object obj, boolean z, int i2) {
        this.f24045a = i2;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24045a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                return "Core_ReportsManager backgroundSync() : Did report add succeed for all instances? " + z;
            case 1:
                return "PushBase_9.5.0_ConditionValidator isTemplateSupported() : isTemplateSupported? " + z;
            case 2:
                return "PushBase_9.5.0_ConditionValidator isTemplateUpdateRequired() : is template update required? " + z;
            case 3:
                return "PushBase_9.5.0_NotificationHandler handleNotification() : isReNotification: " + z;
            case 4:
                return "RichPush_6.4.1_RichPushTimerUtils hasScheduleExactPermission() : " + z;
            case 5:
                return "RichPush_6.4.1_RichPushUtils isTemplateSupported() : Template Supported? " + z;
            case 6:
                return Integer.valueOf(z ? Integer.MAX_VALUE : 1);
            default:
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ q(boolean z, int i2) {
        this.f24045a = i2;
        this.b = z;
    }
}
