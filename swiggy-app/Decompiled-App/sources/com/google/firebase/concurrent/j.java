package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23186a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ j(Runnable runnable, int i2) {
        this.f23186a = i2;
        this.b = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f23186a;
        Runnable runnable = this.b;
        switch (i2) {
            case 0:
                return LimitedConcurrencyExecutorService.lambda$submit$1(runnable);
            default:
                return PausableExecutorServiceImpl.lambda$submit$1(runnable);
        }
    }
}
