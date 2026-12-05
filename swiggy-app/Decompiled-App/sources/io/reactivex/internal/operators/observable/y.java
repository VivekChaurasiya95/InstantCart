package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements io.reactivex.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableZip$ZipCoordinator f86739a;
    public final io.reactivex.internal.queue.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f86740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f86741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f86742e = new AtomicReference();

    public y(ObservableZip$ZipCoordinator observableZip$ZipCoordinator, int i2) {
        this.f86739a = observableZip$ZipCoordinator;
        this.b = new io.reactivex.internal.queue.b(i2);
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        this.f86740c = true;
        this.f86739a.b();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        this.f86741d = th;
        this.f86740c = true;
        this.f86739a.b();
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        this.b.offer(obj);
        this.f86739a.b();
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        DisposableHelper.setOnce(this.f86742e, bVar);
    }
}
