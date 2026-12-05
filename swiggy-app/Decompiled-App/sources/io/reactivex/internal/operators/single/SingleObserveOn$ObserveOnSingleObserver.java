package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.s;
import io.reactivex.u;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class SingleObserveOn$ObserveOnSingleObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements u, io.reactivex.disposables.b, Runnable {
    private static final long serialVersionUID = 3528003840217436037L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86748a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f86749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f86750d;

    public SingleObserveOn$ObserveOnSingleObserver(u uVar, s sVar) {
        this.f86748a = uVar;
        this.b = sVar;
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
        this.f86750d = th;
        DisposableHelper.replace(this, this.b.b(this));
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            this.f86748a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        this.f86749c = obj;
        DisposableHelper.replace(this, this.b.b(this));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.f86750d;
        u uVar = this.f86748a;
        if (th != null) {
            uVar.onError(th);
        } else {
            uVar.onSuccess(this.f86749c);
        }
    }
}
