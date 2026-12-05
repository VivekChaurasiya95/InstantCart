package io.reactivex;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f86920a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public abstract r a();

    public io.reactivex.disposables.b b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public io.reactivex.disposables.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        r rVarA = a();
        o oVar = new o(runnable, rVarA);
        rVarA.b(oVar, j2, timeUnit);
        return oVar;
    }

    public io.reactivex.disposables.b d(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        r rVarA = a();
        p pVar = new p(runnable, rVarA);
        io.reactivex.disposables.b bVarC = rVarA.c(pVar, j2, j3, timeUnit);
        return bVarC == EmptyDisposable.INSTANCE ? bVarC : pVar;
    }
}
