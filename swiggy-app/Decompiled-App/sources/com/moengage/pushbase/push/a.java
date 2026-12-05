package com.moengage.pushbase.push;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24770a;
    public final /* synthetic */ PushMessageListener b;

    public /* synthetic */ a(PushMessageListener pushMessageListener, int i2) {
        this.f24770a = i2;
        this.b = pushMessageListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24770a;
        PushMessageListener pushMessageListener = this.b;
        switch (i2) {
            case 0:
                pushMessageListener.getClass();
                return "PushBase_9.5.0_PushMessageListener onNotificationCleared() : Callback for notification cleared.";
            case 1:
                pushMessageListener.getClass();
                return "PushBase_9.5.0_PushMessageListener onNotificationReceived() : Callback for notification received.";
            case 2:
                pushMessageListener.getClass();
                return "PushBase_9.5.0_PushMessageListener onCreateNotification() : ";
            case 3:
                pushMessageListener.getClass();
                return "PushBase_9.5.0_PushMessageListener onPostNotificationReceived() : Callback after notification shown";
            default:
                pushMessageListener.getClass();
                return "PushBase_9.5.0_PushMessageListener getIntentFlags() : ";
        }
    }
}
