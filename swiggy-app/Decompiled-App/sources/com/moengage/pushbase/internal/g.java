package com.moengage.pushbase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24684a;
    public final /* synthetic */ MoEPushReceiver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24685c;

    public /* synthetic */ g(MoEPushReceiver moEPushReceiver, String str, int i2) {
        this.f24684a = i2;
        this.b = moEPushReceiver;
        this.f24685c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24684a;
        String str = this.f24685c;
        MoEPushReceiver moEPushReceiver = this.b;
        switch (i2) {
            case 0:
                return MoEPushReceiver.onReceive$lambda$1(moEPushReceiver, str);
            case 1:
                return MoEPushReceiver.handleNotificationDismiss$lambda$4(moEPushReceiver, str);
            default:
                return MoEPushReceiver.handleNotificationDismiss$lambda$5(moEPushReceiver, str);
        }
    }
}
