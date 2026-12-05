package com.moengage.pushbase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24683a;
    public final /* synthetic */ MoEPushReceiver b;

    public /* synthetic */ f(MoEPushReceiver moEPushReceiver, int i2) {
        this.f24683a = i2;
        this.b = moEPushReceiver;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24683a;
        MoEPushReceiver moEPushReceiver = this.b;
        switch (i2) {
            case 0:
                return MoEPushReceiver.onReceive$lambda$0(moEPushReceiver);
            case 1:
                return MoEPushReceiver.onReceive$lambda$2(moEPushReceiver);
            case 2:
                return MoEPushReceiver.onReceive$lambda$3(moEPushReceiver);
            default:
                return MoEPushReceiver.handleNotification$lambda$6(moEPushReceiver);
        }
    }
}
