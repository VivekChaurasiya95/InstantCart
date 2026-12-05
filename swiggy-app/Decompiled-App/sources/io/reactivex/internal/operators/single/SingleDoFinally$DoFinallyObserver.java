package io.reactivex.internal.operators.single;

import com.facebook.appevents.j;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
final class SingleDoFinally$DoFinallyObserver<T> extends AtomicInteger implements u, io.reactivex.disposables.b {
    private static final long serialVersionUID = 4109457741734051389L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f86745a;
    public final io.reactivex.functions.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86746c;

    public SingleDoFinally$DoFinallyObserver(u uVar, io.reactivex.functions.a aVar) {
        this.f86745a = uVar;
        this.b = aVar;
    }

    public final void a() {
        if (compareAndSet(0, 1)) {
            try {
                this.b.run();
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                j.G(th);
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86746c.dispose();
        a();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86746c.isDisposed();
    }

    @Override // io.reactivex.u
    public final void onError(Throwable th) {
        this.f86745a.onError(th);
        a();
    }

    @Override // io.reactivex.u
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86746c, bVar)) {
            this.f86746c = bVar;
            this.f86745a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.u
    public final void onSuccess(Object obj) {
        this.f86745a.onSuccess(obj);
        a();
    }
}
