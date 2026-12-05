package com.moengage.pushbase.activities;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24657a;
    public final /* synthetic */ PushClickDialogTracker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24658c;

    public /* synthetic */ b(PushClickDialogTracker pushClickDialogTracker, long j2, int i2) {
        this.f24657a = i2;
        this.b = pushClickDialogTracker;
        this.f24658c = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24657a;
        long j2 = this.f24658c;
        PushClickDialogTracker pushClickDialogTracker = this.b;
        switch (i2) {
            case 0:
                return PushClickDialogTracker.onItemSelected$lambda$12(pushClickDialogTracker, j2);
            default:
                return PushClickDialogTracker.onTimeSelected$lambda$5(pushClickDialogTracker, j2);
        }
    }
}
