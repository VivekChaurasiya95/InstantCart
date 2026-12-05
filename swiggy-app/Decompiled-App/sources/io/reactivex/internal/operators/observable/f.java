package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends a {
    public final io.reactivex.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86715e;

    public f(io.reactivex.j jVar, io.reactivex.functions.c cVar, boolean z, int i2, int i3) {
        super(jVar);
        this.b = cVar;
        this.f86713c = z;
        this.f86714d = i2;
        this.f86715e = i3;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        io.reactivex.m mVar = this.f86704a;
        boolean z = mVar instanceof Callable;
        io.reactivex.functions.c cVar = this.b;
        if (!z) {
            mVar.subscribe(new ObservableFlatMap$MergeObserver(nVar, cVar, this.f86713c, this.f86714d, this.f86715e));
            return;
        }
        try {
            Object objCall = ((Callable) mVar).call();
            if (objCall == null) {
                EmptyDisposable.complete(nVar);
                return;
            }
            try {
                Object objApply = cVar.apply(objCall);
                io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null ObservableSource");
                io.reactivex.m mVar2 = (io.reactivex.m) objApply;
                if (!(mVar2 instanceof Callable)) {
                    mVar2.subscribe(nVar);
                    return;
                }
                try {
                    Object objCall2 = ((Callable) mVar2).call();
                    if (objCall2 == null) {
                        EmptyDisposable.complete(nVar);
                        return;
                    }
                    ObservableScalarXMap$ScalarDisposable observableScalarXMap$ScalarDisposable = new ObservableScalarXMap$ScalarDisposable(objCall2, nVar);
                    nVar.onSubscribe(observableScalarXMap$ScalarDisposable);
                    observableScalarXMap$ScalarDisposable.run();
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    EmptyDisposable.error(th, nVar);
                }
            } catch (Throwable th2) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
                EmptyDisposable.error(th2, nVar);
            }
        } catch (Throwable th3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
            EmptyDisposable.error(th3, nVar);
        }
    }
}
