package com.moengage.pushbase.activities;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24656a;
    public final /* synthetic */ PushClickDialogTracker b;

    public /* synthetic */ a(PushClickDialogTracker pushClickDialogTracker, int i2) {
        this.f24656a = i2;
        this.b = pushClickDialogTracker;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24656a;
        PushClickDialogTracker pushClickDialogTracker = this.b;
        switch (i2) {
            case 0:
                return PushClickDialogTracker.onDateDialogCancelled$lambda$11(pushClickDialogTracker);
            case 1:
                return PushClickDialogTracker.onDateSelected$lambda$3(pushClickDialogTracker);
            case 2:
                return PushClickDialogTracker.onItemSelected$lambda$15(pushClickDialogTracker);
            case 3:
                return PushClickDialogTracker.onTimeDialogCancelled$lambda$10(pushClickDialogTracker);
            case 4:
                return PushClickDialogTracker.onTimeSelected$lambda$9(pushClickDialogTracker);
            case 5:
                return PushClickDialogTracker.onCreate$lambda$0(pushClickDialogTracker);
            default:
                return PushClickDialogTracker.onCreate$lambda$1(pushClickDialogTracker);
        }
    }
}
