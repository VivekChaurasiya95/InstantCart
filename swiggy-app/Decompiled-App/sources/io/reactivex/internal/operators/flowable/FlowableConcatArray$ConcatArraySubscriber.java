package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
final class FlowableConcatArray$ConcatArraySubscriber<T> extends SubscriptionArbiter implements io.reactivex.f {
    private static final long serialVersionUID = -8158322871608889516L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final org.reactivestreams.b f86457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final org.reactivestreams.a[] f86458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f86459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f86460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f86461m;

    public FlowableConcatArray$ConcatArraySubscriber(org.reactivestreams.a[] aVarArr, org.reactivestreams.b bVar) {
        super(false);
        this.f86457i = bVar;
        this.f86458j = aVarArr;
        this.f86459k = new AtomicInteger();
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        AtomicInteger atomicInteger = this.f86459k;
        if (atomicInteger.getAndIncrement() == 0) {
            org.reactivestreams.a[] aVarArr = this.f86458j;
            int length = aVarArr.length;
            int i2 = this.f86460l;
            do {
                org.reactivestreams.b bVar = this.f86457i;
                if (i2 == length) {
                    bVar.onComplete();
                    return;
                }
                org.reactivestreams.a aVar = aVarArr[i2];
                if (aVar == null) {
                    bVar.onError(new NullPointerException("A Publisher entry is null"));
                    return;
                }
                long j2 = this.f86461m;
                if (j2 != 0) {
                    this.f86461m = 0L;
                    d(j2);
                }
                aVar.a(this);
                i2++;
                this.f86460l = i2;
            } while (atomicInteger.decrementAndGet() != 0);
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        this.f86457i.onError(th);
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        this.f86461m++;
        this.f86457i.onNext(obj);
    }
}
