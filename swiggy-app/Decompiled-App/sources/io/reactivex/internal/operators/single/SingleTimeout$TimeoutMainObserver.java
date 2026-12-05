package io.reactivex.internal.operators.single;

import com.facebook.appevents.j;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class SingleTimeout$TimeoutMainObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements u, Runnable, io.reactivex.disposables.b {
    private static final long serialVersionUID = 37497744973048446L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86754a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86755c = 5000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f86756d = TimeUnit.MILLISECONDS;
    public final AtomicReference b = new AtomicReference();

    public SingleTimeout$TimeoutMainObserver(u uVar) {
        this.f86754a = uVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
        DisposableHelper.dispose(this.b);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        io.reactivex.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
            j.G(th);
        } else {
            DisposableHelper.dispose(this.b);
            this.f86754a.onError(th);
        }
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this, bVar);
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        io.reactivex.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
            return;
        }
        DisposableHelper.dispose(this.b);
        this.f86754a.onSuccess(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        io.reactivex.disposables.b bVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar == disposableHelper || !compareAndSet(bVar, disposableHelper)) {
            return;
        }
        if (bVar != null) {
            bVar.dispose();
        }
        this.f86754a.onError(new TimeoutException(io.reactivex.internal.util.b.c(this.f86755c, this.f86756d)));
    }
}
