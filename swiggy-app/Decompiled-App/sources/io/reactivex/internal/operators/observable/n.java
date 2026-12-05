package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends a {
    public final io.reactivex.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86724d;

    public n(io.reactivex.j jVar, io.reactivex.s sVar, boolean z, int i2) {
        super(jVar);
        this.b = sVar;
        this.f86723c = z;
        this.f86724d = i2;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        io.reactivex.s sVar = this.b;
        boolean z = sVar instanceof io.reactivex.internal.schedulers.u;
        io.reactivex.m mVar = this.f86704a;
        if (z) {
            mVar.subscribe(nVar);
        } else {
            mVar.subscribe(new ObservableObserveOn$ObserveOnObserver(nVar, sVar.a(), this.f86723c, this.f86724d));
        }
    }
}
