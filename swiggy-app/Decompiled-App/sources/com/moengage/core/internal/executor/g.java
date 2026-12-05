package com.moengage.core.internal.executor;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24089a;
    public final /* synthetic */ h b;

    public /* synthetic */ g(h hVar, int i2) {
        this.f24089a = i2;
        this.b = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24089a;
        h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.getClass();
                return "Core_TaskHandlerImpl execute() : ";
            default:
                hVar.getClass();
                return "Core_TaskHandlerImpl submit() : ";
        }
    }
}
