package com.moengage.firebase.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24617a;
    public final /* synthetic */ FcmHandlerImpl b;

    public /* synthetic */ c(FcmHandlerImpl fcmHandlerImpl, int i2) {
        this.f24617a = i2;
        this.b = fcmHandlerImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24617a;
        FcmHandlerImpl fcmHandlerImpl = this.b;
        switch (i2) {
            case 0:
                return FcmHandlerImpl.registerForPushToken$lambda$0(fcmHandlerImpl);
            case 1:
                return FcmHandlerImpl.setupOnAppForeground$lambda$1(fcmHandlerImpl);
            case 2:
                return FcmHandlerImpl.setup$lambda$2(fcmHandlerImpl);
            default:
                return FcmHandlerImpl.setup$lambda$3(fcmHandlerImpl);
        }
    }
}
