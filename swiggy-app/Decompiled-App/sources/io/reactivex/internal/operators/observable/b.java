package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends io.reactivex.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.l f86705a;

    public b(io.reactivex.l lVar) {
        this.f86705a = lVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        ObservableCreate$CreateEmitter observableCreate$CreateEmitter = new ObservableCreate$CreateEmitter(nVar);
        nVar.onSubscribe(observableCreate$CreateEmitter);
        try {
            this.f86705a.d(observableCreate$CreateEmitter);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            observableCreate$CreateEmitter.onError(th);
        }
    }
}
