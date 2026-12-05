package com.moengage.campaigns.core.internal.observers;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23885a;
    public final /* synthetic */ com.moengage.core.internal.notifier.action.a b;

    public /* synthetic */ a(Object obj, com.moengage.core.internal.notifier.action.a aVar, int i2) {
        this.f23885a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f23885a;
        com.moengage.core.internal.notifier.action.a aVar = this.b;
        switch (i2) {
            case 0:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsStateObserver onStateChange() : " + aVar;
            case 1:
                return "Core_StateNotifier notifyObservers() : Notifying observers - " + aVar;
            case 2:
                return "PushAmp_6.3.0_PushAmpStateObserver onStateChange() : " + aVar;
            default:
                return "RichPush_6.4.1_RichNotificationObserver onStateChange() : " + aVar;
        }
    }
}
