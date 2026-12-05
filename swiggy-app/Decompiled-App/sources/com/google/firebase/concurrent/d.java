package com.google.firebase.concurrent;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23170a;
    public final /* synthetic */ DelegatingScheduledExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f23171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f23172d;

    public /* synthetic */ d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer, int i2) {
        this.f23170a = i2;
        this.b = delegatingScheduledExecutorService;
        this.f23171c = runnable;
        this.f23172d = completer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23170a;
        DelegatingScheduledFuture.Completer completer = this.f23172d;
        Runnable runnable = this.f23171c;
        DelegatingScheduledExecutorService delegatingScheduledExecutorService = this.b;
        switch (i2) {
            case 0:
                delegatingScheduledExecutorService.lambda$scheduleWithFixedDelay$10(runnable, completer);
                break;
            case 1:
                delegatingScheduledExecutorService.lambda$scheduleAtFixedRate$7(runnable, completer);
                break;
            default:
                delegatingScheduledExecutorService.lambda$schedule$1(runnable, completer);
                break;
        }
    }
}
