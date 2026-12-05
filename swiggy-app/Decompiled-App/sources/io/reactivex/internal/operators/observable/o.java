package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends io.reactivex.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f86725a;
    public final io.reactivex.functions.c b;

    public o(Object obj, io.reactivex.functions.c cVar) {
        this.f86725a = obj;
        this.b = cVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        try {
            Object objApply = this.b.apply(this.f86725a);
            io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null ObservableSource");
            io.reactivex.m mVar = (io.reactivex.m) objApply;
            if (!(mVar instanceof Callable)) {
                mVar.subscribe(nVar);
                return;
            }
            try {
                Object objCall = ((Callable) mVar).call();
                if (objCall == null) {
                    EmptyDisposable.complete(nVar);
                    return;
                }
                ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(objCall, nVar);
                nVar.onSubscribe(observableScalarXMap$ScalarDisposable);
                observableScalarXMap$ScalarDisposable.run();
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                EmptyDisposable.error(th, nVar);
            }
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, nVar);
        }
    }
}
