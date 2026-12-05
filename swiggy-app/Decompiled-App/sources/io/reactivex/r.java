package io.reactivex;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements io.reactivex.disposables.b {
    public io.reactivex.disposables.b a(Runnable runnable) {
        return b(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public abstract io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit);

    public final io.reactivex.disposables.b c(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        long nanos = timeUnit.toNanos(j3);
        long jConvert = TimeUnit.NANOSECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        io.reactivex.disposables.b bVarB = b(new q(this, timeUnit.toNanos(j2) + jConvert, runnable, jConvert, sequentialDisposable2, nanos), j2, timeUnit);
        if (bVarB == EmptyDisposable.INSTANCE) {
            return bVarB;
        }
        DisposableHelper.replace(sequentialDisposable, bVarB);
        return sequentialDisposable2;
    }
}
