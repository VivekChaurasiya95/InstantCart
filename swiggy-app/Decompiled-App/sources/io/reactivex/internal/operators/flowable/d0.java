package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends a {
    public d0(b bVar) {
        super(bVar);
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        this.b.n(new FlowableOnBackpressureError$BackpressureErrorSubscriber(fVar));
    }
}
