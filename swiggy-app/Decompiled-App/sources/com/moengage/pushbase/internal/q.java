package com.moengage.pushbase.internal;

import android.content.Intent;
import android.os.Bundle;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24712a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ q(com.google.android.gms.dynamic.d dVar, Intent intent) {
        this.f24712a = 1;
        this.b = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24712a;
        Intent intent = this.b;
        switch (i2) {
            case 0:
                return "PushBase_9.5.0_Utils cancelAlarm(): " + intent.getExtras();
            case 1:
                return "PushBase_9.5.0_ActionHandler snoozeAction() : snooze payload: " + intent.getExtras();
            default:
                Bundle extras = intent.getExtras();
                extras.getClass();
                LynxFragment lynxFragment = new LynxFragment();
                lynxFragment.setArguments(extras);
                return lynxFragment;
        }
    }

    public /* synthetic */ q(Intent intent, int i2) {
        this.f24712a = i2;
        this.b = intent;
    }
}
