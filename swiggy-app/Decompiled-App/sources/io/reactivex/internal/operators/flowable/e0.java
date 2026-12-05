package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86593c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(io.reactivex.d dVar, int i2) {
        super(dVar);
        this.f86593c = i2;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        switch (this.f86593c) {
            case 0:
                this.b.n(new FlowableOnBackpressureLatest$BackpressureLatestSubscriber(fVar));
                break;
            default:
                this.b.n(new v(fVar));
                break;
        }
    }
}
