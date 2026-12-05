package io.reactivex.subjects;

import io.reactivex.n;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
final class PublishSubject$PublishDisposable<T> extends AtomicBoolean implements io.reactivex.disposables.b {
    private static final long serialVersionUID = 3562861878281475070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f86929a;
    public final c b;

    public PublishSubject$PublishDisposable(n nVar, c cVar) {
        this.f86929a = nVar;
        this.b = cVar;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.b.a(this);
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return get();
    }
}
