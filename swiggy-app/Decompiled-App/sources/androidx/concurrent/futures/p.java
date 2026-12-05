package androidx.concurrent.futures;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.common.util.concurrent.j, kotlin.coroutines.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f8885a;
    public final o b = new o();

    public p(j0 j0Var) {
        this.f8885a = j0Var;
    }

    @Override // com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        this.b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = this.b.cancel(z);
        if (zCancel) {
            this.f8885a.e(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return r.b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        o oVar = this.b;
        if (thA == null) {
            oVar.set(obj);
        } else if (thA instanceof CancellationException) {
            oVar.cancel(false);
        } else {
            oVar.setException(thA);
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return this.b.get(j2, timeUnit);
    }
}
