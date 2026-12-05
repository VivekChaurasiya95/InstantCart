package com.google.firebase.concurrent;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23168a;
    public final /* synthetic */ Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f23169c;

    public /* synthetic */ c(Runnable runnable, DelegatingScheduledFuture.Completer completer, int i2) {
        this.f23168a = i2;
        this.b = runnable;
        this.f23169c = completer;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        switch (this.f23168a) {
            case 0:
                DelegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$9(this.b, this.f23169c);
                break;
            default:
                DelegatingScheduledExecutorService.lambda$scheduleAtFixedRate$6(this.b, this.f23169c);
                break;
        }
    }
}
