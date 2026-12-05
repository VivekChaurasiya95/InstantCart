package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class ObservableFlatMap$InnerObserver<T, U> extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.n {
    private static final long serialVersionUID = -4606175640614850599L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86668a;
    public final ObservableFlatMap$MergeObserver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile io.reactivex.internal.fuseable.g f86670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86671e;

    public ObservableFlatMap$InnerObserver(ObservableFlatMap$MergeObserver observableFlatMap$MergeObserver, long j2) {
        this.f86668a = j2;
        this.b = observableFlatMap$MergeObserver;
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        this.f86669c = true;
        this.b.c();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        AtomicThrowable atomicThrowable = this.b.f86678h;
        atomicThrowable.getClass();
        if (!io.reactivex.internal.util.b.a(atomicThrowable, th)) {
            com.facebook.appevents.j.G(th);
            return;
        }
        ObservableFlatMap$MergeObserver observableFlatMap$MergeObserver = this.b;
        if (!observableFlatMap$MergeObserver.f86673c) {
            observableFlatMap$MergeObserver.b();
        }
        this.f86669c = true;
        this.b.c();
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        int i2 = this.f86671e;
        ObservableFlatMap$MergeObserver observableFlatMap$MergeObserver = this.b;
        if (i2 != 0) {
            observableFlatMap$MergeObserver.c();
            return;
        }
        if (observableFlatMap$MergeObserver.get() == 0 && observableFlatMap$MergeObserver.compareAndSet(0, 1)) {
            observableFlatMap$MergeObserver.f86672a.onNext(obj);
            if (observableFlatMap$MergeObserver.decrementAndGet() == 0) {
                return;
            }
        } else {
            io.reactivex.internal.fuseable.g bVar = this.f86670d;
            if (bVar == null) {
                bVar = new io.reactivex.internal.queue.b(observableFlatMap$MergeObserver.f86675e);
                this.f86670d = bVar;
            }
            bVar.offer(obj);
            if (observableFlatMap$MergeObserver.getAndIncrement() != 0) {
                return;
            }
        }
        observableFlatMap$MergeObserver.d();
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof io.reactivex.internal.fuseable.b)) {
            io.reactivex.internal.fuseable.b bVar2 = (io.reactivex.internal.fuseable.b) bVar;
            int iRequestFusion = bVar2.requestFusion(7);
            if (iRequestFusion == 1) {
                this.f86671e = iRequestFusion;
                this.f86670d = bVar2;
                this.f86669c = true;
                this.b.c();
                return;
            }
            if (iRequestFusion == 2) {
                this.f86671e = iRequestFusion;
                this.f86670d = bVar2;
            }
        }
    }
}
