package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements io.reactivex.n, org.reactivestreams.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86651a;
    public io.reactivex.disposables.b b;

    public u(org.reactivestreams.b bVar) {
        this.f86651a = bVar;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        this.b.dispose();
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        this.f86651a.onComplete();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        this.f86651a.onError(th);
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        this.f86651a.onNext(obj);
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        this.b = bVar;
        this.f86651a.onSubscribe(this);
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
    }
}
