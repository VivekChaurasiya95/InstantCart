package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends io.reactivex.r {
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f86825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f86826d = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.disposables.a f86824a = new io.reactivex.disposables.a();

    public k(j jVar) {
        l lVar;
        l lVar2;
        this.b = jVar;
        if (jVar.f86820c.b) {
            lVar2 = m.f86831f;
        } else {
            do {
                if (jVar.b.isEmpty()) {
                    lVar = new l(jVar.f86823f);
                    jVar.f86820c.b(lVar);
                    break;
                }
                lVar = (l) jVar.b.poll();
            } while (lVar == null);
            lVar2 = lVar;
        }
        this.f86825c = lVar2;
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit) {
        return this.f86824a.b ? EmptyDisposable.INSTANCE : this.f86825c.d(runnable, j2, timeUnit, this.f86824a);
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86826d.compareAndSet(false, true)) {
            this.f86824a.dispose();
            j jVar = this.b;
            jVar.getClass();
            long jNanoTime = System.nanoTime() + jVar.f86819a;
            l lVar = this.f86825c;
            lVar.f86827c = jNanoTime;
            jVar.b.offer(lVar);
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86826d.get();
    }
}
