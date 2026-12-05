package com.moengage.core.internal.notifier.state;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24482a;
    public final /* synthetic */ com.moengage.core.internal.notifier.action.a b;

    public /* synthetic */ a(Object obj, com.moengage.core.internal.notifier.action.a aVar, int i2) {
        this.f24482a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24482a;
        com.moengage.core.internal.notifier.action.a aVar = this.b;
        switch (i2) {
            case 0:
                return "Core_SdkTrackingStateNotifier notifyObservers() : Notifying observers - " + aVar;
            case 1:
                return "FCM_8.2.0_FcmStateObserver onStateChange(): data: " + aVar;
            default:
                return "PushBase_9.5.0_PushBaseStateObserver onStateChange(): data: " + aVar;
        }
    }
}
