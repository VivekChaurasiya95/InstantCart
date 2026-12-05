package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements DelegatingScheduledFuture.Resolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23173a;
    public final /* synthetic */ DelegatingScheduledExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f23174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f23175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f23177f;

    public /* synthetic */ e(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j2, long j3, TimeUnit timeUnit, int i2) {
        this.f23173a = i2;
        this.b = delegatingScheduledExecutorService;
        this.f23174c = runnable;
        this.f23175d = j2;
        this.f23176e = j3;
        this.f23177f = timeUnit;
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledFuture.Resolver
    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        switch (this.f23173a) {
            case 0:
                return this.b.lambda$scheduleAtFixedRate$8(this.f23174c, this.f23175d, this.f23176e, this.f23177f, completer);
            default:
                return this.b.lambda$scheduleWithFixedDelay$11(this.f23174c, this.f23175d, this.f23176e, this.f23177f, completer);
        }
    }
}
