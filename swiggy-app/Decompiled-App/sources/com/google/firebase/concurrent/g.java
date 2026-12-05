package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23181a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23182c;

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f23181a = i2;
        this.b = obj;
        this.f23182c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23181a;
        Object obj = this.f23182c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                DelegatingScheduledExecutorService.lambda$schedule$3((Callable) obj2, (DelegatingScheduledFuture.Completer) obj);
                break;
            default:
                ((LimitedConcurrencyExecutor) obj2).lambda$decorate$0((Runnable) obj);
                break;
        }
    }
}
