package io.reactivex.internal.operators.flowable;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends io.reactivex.d {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86582c;

    public /* synthetic */ b(Object obj, int i2) {
        this.b = i2;
        this.f86582c = obj;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        int i2 = this.b;
        Object obj = this.f86582c;
        switch (i2) {
            case 0:
                FlowableConcatArray$ConcatArraySubscriber flowableConcatArray$ConcatArraySubscriber = new FlowableConcatArray$ConcatArraySubscriber((org.reactivestreams.a[]) obj, fVar);
                fVar.onSubscribe(flowableConcatArray$ConcatArraySubscriber);
                flowableConcatArray$ConcatArraySubscriber.onComplete();
                break;
            default:
                ((io.reactivex.j) obj).subscribe(new u(fVar));
                break;
        }
    }
}
