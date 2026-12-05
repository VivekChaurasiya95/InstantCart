package io.reactivex.internal.operators.observable;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends a {
    public final io.reactivex.s b;

    public x(io.reactivex.j jVar, io.reactivex.s sVar) {
        super(jVar);
        this.b = sVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        this.f86704a.subscribe(new ObservableUnsubscribeOn$UnsubscribeObserver(nVar, this.b));
    }
}
