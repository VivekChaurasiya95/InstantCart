package com.google.firebase.concurrent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23163a = 0;
    public final /* synthetic */ Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23164c;

    public /* synthetic */ a(CustomThreadFactory customThreadFactory, Runnable runnable) {
        this.f23164c = customThreadFactory;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f23163a;
        Object obj = this.f23164c;
        Runnable runnable = this.b;
        switch (i2) {
            case 0:
                ((CustomThreadFactory) obj).lambda$newThread$0(runnable);
                break;
            default:
                DelegatingScheduledExecutorService.lambda$schedule$0(runnable, (DelegatingScheduledFuture.Completer) obj);
                break;
        }
    }

    public /* synthetic */ a(Runnable runnable, DelegatingScheduledFuture.Completer completer) {
        this.b = runnable;
        this.f23164c = completer;
    }
}
