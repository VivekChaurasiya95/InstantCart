package io.reactivex.internal.observers;

import com.facebook.appevents.j;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.n;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class LambdaObserver<T> extends AtomicReference<io.reactivex.disposables.b> implements n, io.reactivex.disposables.b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.functions.b f86448a;
    public final io.reactivex.functions.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.a f86449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.functions.b f86450d;

    public LambdaObserver(io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar, io.reactivex.functions.b bVar3) {
        this.f86448a = bVar;
        this.b = bVar2;
        this.f86449c = aVar;
        this.f86450d = bVar3;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.f86449c.run();
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            j.G(th);
        }
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (isDisposed()) {
            j.G(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.b.accept(th);
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            j.G(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.f86448a.accept(obj);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.setOnce(this, bVar)) {
            try {
                this.f86450d.accept(this);
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                bVar.dispose();
                onError(th);
            }
        }
    }
}
