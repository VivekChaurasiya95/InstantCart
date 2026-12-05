package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class b1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21348a;
    public final /* synthetic */ a1 b;

    public b1(a1 a1Var, String str) {
        this.b = a1Var;
        this.f21348a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.zzj().f21443g.c(this.f21348a, th);
    }
}
