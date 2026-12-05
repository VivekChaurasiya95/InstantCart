package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class ObservableCreate$CreateEmitter<T> extends AtomicReference<io.reactivex.disposables.b> implements io.reactivex.k, io.reactivex.disposables.b {
    private static final long serialVersionUID = -3434801548987643227L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86667a;

    public ObservableCreate$CreateEmitter(io.reactivex.n nVar) {
        this.f86667a = nVar;
    }

    @Override // io.reactivex.k
    public final void a(in.swiggy.swiggylytics.core.jobs.a aVar) {
        DisposableHelper.set(this, new CancellableDisposable(aVar));
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.k, io.reactivex.disposables.b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.c
    public final void onError(Throwable th) {
        if (isDisposed()) {
            com.facebook.appevents.j.G(th);
            return;
        }
        try {
            this.f86667a.onError(th);
        } finally {
            DisposableHelper.dispose(this);
        }
    }

    @Override // io.reactivex.c
    public final void onNext(Object obj) {
        if (obj == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        } else {
            if (isDisposed()) {
                return;
            }
            this.f86667a.onNext(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return androidx.camera.camera2.internal.l.p(ObservableCreate$CreateEmitter.class.getSimpleName(), "{", super.toString(), "}");
    }
}
