package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends a {
    public final long b;

    public u(io.reactivex.j jVar, long j2) {
        super(jVar);
        this.b = j2;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        this.f86704a.subscribe(new t(nVar, this.b));
    }
}
