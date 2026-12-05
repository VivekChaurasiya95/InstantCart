package io.reactivex.internal.operators.single;

import in.swiggy.android.widget.compact.item.compose.factory.j;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.t;
import io.reactivex.u;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class SingleFlatMap$SingleFlatMapCallback<T, R> extends AtomicReference<io.reactivex.disposables.b> implements u, io.reactivex.disposables.b {
    private static final long serialVersionUID = 3258103020495908596L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86747a;
    public final io.reactivex.functions.c b;

    public SingleFlatMap$SingleFlatMapCallback(u uVar, io.reactivex.functions.c cVar) {
        this.f86747a = uVar;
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
        this.f86747a.onError(th);
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.f86747a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        u uVar = this.f86747a;
        try {
            Object objApply = this.b.apply(obj);
            io.reactivex.internal.functions.d.b(objApply, "The single returned by the mapper is null");
            t tVar = (t) objApply;
            if (isDisposed()) {
                return;
            }
            tVar.c(new j(24, this, uVar));
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            uVar.onError(th);
        }
    }
}
