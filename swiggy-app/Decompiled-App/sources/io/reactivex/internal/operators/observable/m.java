package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends io.reactivex.j implements io.reactivex.internal.fuseable.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f86722a;

    public m(Object obj) {
        this.f86722a = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f86722a;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(this.f86722a, nVar);
        nVar.onSubscribe(observableScalarXMap$ScalarDisposable);
        observableScalarXMap$ScalarDisposable.run();
    }
}
