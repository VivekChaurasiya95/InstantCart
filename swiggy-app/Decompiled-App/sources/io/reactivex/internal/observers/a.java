package io.reactivex.internal.observers;

import io.reactivex.n;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends CountDownLatch implements n, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f86451a;
    public Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f86453d;

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86453d = true;
        io.reactivex.disposables.b bVar = this.f86452c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86453d;
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (this.f86451a == null) {
            this.b = th;
        }
        countDown();
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        if (this.f86451a == null) {
            this.f86451a = obj;
            this.f86452c.dispose();
            countDown();
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.f86452c = bVar;
        if (this.f86453d) {
            bVar.dispose();
        }
    }
}
