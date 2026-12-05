package com.moengage.pushbase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24686a;
    public final /* synthetic */ MoEPushWorker b;

    public /* synthetic */ h(MoEPushWorker moEPushWorker, int i2) {
        this.f24686a = i2;
        this.b = moEPushWorker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24686a;
        MoEPushWorker moEPushWorker = this.b;
        switch (i2) {
            case 0:
                return MoEPushWorker.dismissNotification$lambda$2(moEPushWorker);
            case 1:
                return MoEPushWorker.onHandleIntent$lambda$1(moEPushWorker);
            default:
                return MoEPushWorker.handleNotificationCleared$lambda$3(moEPushWorker);
        }
    }
}
