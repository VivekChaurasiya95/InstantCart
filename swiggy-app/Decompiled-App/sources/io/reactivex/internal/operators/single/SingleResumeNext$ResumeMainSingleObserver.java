package io.reactivex.internal.operators.single;

import in.swiggy.android.mndutils.n;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.u;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class SingleResumeNext$ResumeMainSingleObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements u, io.reactivex.disposables.b {
    private static final long serialVersionUID = -5314538511045349925L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86751a;
    public final io.reactivex.functions.c b;

    public SingleResumeNext$ResumeMainSingleObserver(u uVar, io.reactivex.functions.c cVar) {
        this.f86751a = uVar;
        this.b = cVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        u uVar = this.f86751a;
        try {
            Object objApply = this.b.apply(th);
            io.reactivex.internal.functions.d.b(objApply, "The nextFunction returned a null SingleSource.");
            ((t) objApply).c(new n(this, uVar, false, 26));
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            uVar.onError(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.f86751a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        this.f86751a.onSuccess(obj);
    }
}
