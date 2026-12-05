package io.reactivex.internal.operators.single;

import com.facebook.appevents.j;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import io.reactivex.u;

/* JADX INFO: loaded from: classes8.dex */
final class SingleToObservable$SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements u {
    private static final long serialVersionUID = 3786543492451018833L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86758c;

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.b
    public final void dispose() {
        super.dispose();
        this.f86758c.dispose();
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        if ((get() & 54) != 0) {
            j.G(th);
        } else {
            lazySet(2);
            this.f86447a.onError(th);
        }
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86758c, bVar)) {
            this.f86758c = bVar;
            this.f86447a.onSubscribe(this);
        }
    }
}
