package com.moengage.core.internal.lifecycle;

import androidx.compose.runtime.snapshots.x;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24157a;
    public final /* synthetic */ x b;

    public /* synthetic */ c(x xVar, int i2) {
        this.f24157a = i2;
        this.b = xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24157a;
        x xVar = this.b;
        switch (i2) {
            case 0:
                xVar.getClass();
                return "Core_ActivityLifecycleHandler onResume() : ";
            case 1:
                xVar.getClass();
                return "Core_ActivityLifecycleHandler onResume() : ";
            default:
                return "Core_ActivityLifecycleHandler onStop() : Activity Counter: " + xVar.f6788a;
        }
    }
}
