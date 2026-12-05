package io.reactivex.internal.operators.observable;

import io.reactivex.internal.observers.DeferredScalarDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends io.reactivex.j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable f86716a;

    public g(Callable callable) {
        this.f86716a = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        Object objCall = this.f86716a.call();
        io.reactivex.internal.functions.d.b(objCall, "The callable returned a null value");
        return objCall;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        DeferredScalarDisposable deferredScalarDisposable = new DeferredScalarDisposable(nVar);
        nVar.onSubscribe(deferredScalarDisposable);
        if (deferredScalarDisposable.isDisposed()) {
            return;
        }
        try {
            Object objCall = this.f86716a.call();
            io.reactivex.internal.functions.d.b(objCall, "Callable returned null");
            deferredScalarDisposable.a(objCall);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            if (deferredScalarDisposable.isDisposed()) {
                com.facebook.appevents.j.G(th);
            } else {
                nVar.onError(th);
            }
        }
    }
}
