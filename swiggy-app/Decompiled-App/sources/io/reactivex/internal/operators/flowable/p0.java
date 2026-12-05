package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class p0 extends io.reactivex.d {
    public final io.reactivex.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f86644d;

    public p0(long j2, TimeUnit timeUnit, io.reactivex.s sVar) {
        this.f86643c = j2;
        this.f86644d = timeUnit;
        this.b = sVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        FlowableTimer$TimerSubscriber flowableTimer$TimerSubscriber = new FlowableTimer$TimerSubscriber(fVar);
        fVar.onSubscribe(flowableTimer$TimerSubscriber);
        DisposableHelper.trySet(flowableTimer$TimerSubscriber, this.b.c(flowableTimer$TimerSubscriber, this.f86643c, this.f86644d));
    }
}
