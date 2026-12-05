package io.reactivex;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86914a;
    public final SequentialDisposable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f86916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f86917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f86918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f86919g;

    public q(r rVar, long j2, Runnable runnable, long j3, SequentialDisposable sequentialDisposable, long j4) {
        this.f86919g = rVar;
        this.f86914a = runnable;
        this.b = sequentialDisposable;
        this.f86915c = j4;
        this.f86917e = j3;
        this.f86918f = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j2;
        this.f86914a.run();
        SequentialDisposable sequentialDisposable = this.b;
        if (sequentialDisposable.isDisposed()) {
            return;
        }
        r rVar = this.f86919g;
        rVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit2.convert(jCurrentTimeMillis, timeUnit);
        long j3 = s.f86920a;
        long j4 = jConvert + j3;
        long j5 = this.f86917e;
        long j6 = this.f86915c;
        if (j4 < j5 || jConvert >= j5 + j6 + j3) {
            j2 = jConvert + j6;
            long j7 = this.f86916d + 1;
            this.f86916d = j7;
            this.f86918f = j2 - (j6 * j7);
        } else {
            long j8 = this.f86918f;
            long j9 = this.f86916d + 1;
            this.f86916d = j9;
            j2 = (j9 * j6) + j8;
        }
        this.f86917e = jConvert;
        DisposableHelper.replace(sequentialDisposable, rVar.b(this, j2 - jConvert, timeUnit2));
    }
}
