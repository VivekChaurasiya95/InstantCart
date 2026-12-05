package com.moengage.pushbase.activities;

import android.os.Bundle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24659a;
    public final /* synthetic */ PushClickDialogTracker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f24660c;

    public /* synthetic */ c(PushClickDialogTracker pushClickDialogTracker, Bundle bundle, int i2) {
        this.f24659a = i2;
        this.b = pushClickDialogTracker;
        this.f24660c = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24659a;
        Bundle bundle = this.f24660c;
        PushClickDialogTracker pushClickDialogTracker = this.b;
        switch (i2) {
            case 0:
                return PushClickDialogTracker.onItemSelected$lambda$13(pushClickDialogTracker, bundle);
            case 1:
                return PushClickDialogTracker.storePayload$lambda$17$lambda$16(pushClickDialogTracker, bundle);
            default:
                return PushClickDialogTracker.onTimeSelected$lambda$7(pushClickDialogTracker, bundle);
        }
    }
}
