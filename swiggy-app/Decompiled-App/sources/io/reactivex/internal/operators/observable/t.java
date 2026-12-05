package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements io.reactivex.n, io.reactivex.disposables.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86733a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.reactivex.disposables.b f86734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f86735d;

    public t(io.reactivex.n nVar, long j2) {
        this.f86733a = nVar;
        this.f86735d = j2;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86734c.dispose();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86734c.isDisposed();
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        if (this.b) {
            return;
        }
        this.b = true;
        this.f86734c.dispose();
        this.f86733a.onComplete();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (this.b) {
            com.facebook.appevents.j.G(th);
            return;
        }
        this.b = true;
        this.f86734c.dispose();
        this.f86733a.onError(th);
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        if (this.b) {
            return;
        }
        long j2 = this.f86735d;
        long j3 = j2 - 1;
        this.f86735d = j3;
        if (j2 > 0) {
            boolean z = j3 == 0;
            this.f86733a.onNext(obj);
            if (z) {
                onComplete();
            }
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86734c, bVar)) {
            this.f86734c = bVar;
            long j2 = this.f86735d;
            io.reactivex.n nVar = this.f86733a;
            if (j2 != 0) {
                nVar.onSubscribe(this);
                return;
            }
            this.b = true;
            bVar.dispose();
            EmptyDisposable.complete(nVar);
        }
    }
}
