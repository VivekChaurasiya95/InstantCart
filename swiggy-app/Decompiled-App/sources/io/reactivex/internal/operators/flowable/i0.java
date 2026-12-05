package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86609c;

    public i0(io.reactivex.d dVar) {
        super(dVar);
        this.f86609c = true;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        this.b.n(new FlowableSingle$SingleElementSubscriber(fVar, this.f86609c));
    }
}
