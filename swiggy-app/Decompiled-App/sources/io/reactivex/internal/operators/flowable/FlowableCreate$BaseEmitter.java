package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
abstract class FlowableCreate$BaseEmitter<T> extends AtomicLong implements io.reactivex.e, org.reactivestreams.c {
    private static final long serialVersionUID = 7326289992464377023L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86462a;
    public final SequentialDisposable b = new SequentialDisposable();

    public FlowableCreate$BaseEmitter(org.reactivestreams.b bVar) {
        this.f86462a = bVar;
    }

    @Override // io.reactivex.e
    public final void b(io.reactivex.disposables.b bVar) {
        SequentialDisposable sequentialDisposable = this.b;
        sequentialDisposable.getClass();
        DisposableHelper.set(sequentialDisposable, bVar);
    }

    public final void c() {
        SequentialDisposable sequentialDisposable = this.b;
        if (sequentialDisposable.isDisposed()) {
            return;
        }
        try {
            this.f86462a.onComplete();
        } finally {
            sequentialDisposable.getClass();
            DisposableHelper.dispose(sequentialDisposable);
        }
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        SequentialDisposable sequentialDisposable = this.b;
        sequentialDisposable.getClass();
        DisposableHelper.dispose(sequentialDisposable);
        f();
    }

    public final boolean d(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        SequentialDisposable sequentialDisposable = this.b;
        if (sequentialDisposable.isDisposed()) {
            return false;
        }
        try {
            this.f86462a.onError(th);
            return true;
        } finally {
            sequentialDisposable.getClass();
            DisposableHelper.dispose(sequentialDisposable);
        }
    }

    public void e() {
    }

    public void f() {
    }

    public boolean g(Throwable th) {
        return d(th);
    }

    @Override // io.reactivex.c
    public final void onError(Throwable th) {
        if (g(th)) {
            return;
        }
        com.facebook.appevents.j.G(th);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2)) {
            com.facebook.appevents.f.d(this, j2);
            e();
        }
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return androidx.camera.camera2.internal.l.p(getClass().getSimpleName(), "{", super.toString(), "}");
    }
}
