package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f86584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.internal.functions.a f86585e;

    public b0(io.reactivex.d dVar, int i2) {
        super(dVar);
        this.f86583c = i2;
        this.f86584d = true;
        this.f86585e = io.reactivex.internal.functions.c.f86441c;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        this.b.n(new FlowableOnBackpressureBuffer$BackpressureBufferSubscriber(fVar, this.f86583c, this.f86584d, this.f86585e));
    }
}
