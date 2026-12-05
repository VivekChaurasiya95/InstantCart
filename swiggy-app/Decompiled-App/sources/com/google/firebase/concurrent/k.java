package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23187a;
    public final /* synthetic */ Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23188c;

    public /* synthetic */ k(Object obj, int i2, Runnable runnable) {
        this.f23187a = i2;
        this.b = runnable;
        this.f23188c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f23187a) {
            case 0:
                return LimitedConcurrencyExecutorService.lambda$submit$0(this.b, this.f23188c);
            default:
                return PausableExecutorServiceImpl.lambda$submit$0(this.b, this.f23188c);
        }
    }
}
