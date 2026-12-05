package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public final class w extends io.reactivex.d {
    public final io.reactivex.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeUnit f86655e;

    public w(long j2, long j3, TimeUnit timeUnit, io.reactivex.s sVar) {
        this.f86653c = j2;
        this.f86654d = j3;
        this.f86655e = timeUnit;
        this.b = sVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        FlowableInterval$IntervalSubscriber flowableInterval$IntervalSubscriber = new FlowableInterval$IntervalSubscriber(fVar);
        fVar.onSubscribe(flowableInterval$IntervalSubscriber);
        io.reactivex.s sVar = this.b;
        boolean z = sVar instanceof io.reactivex.internal.schedulers.u;
        AtomicReference atomicReference = flowableInterval$IntervalSubscriber.f86505c;
        if (!z) {
            DisposableHelper.setOnce(atomicReference, sVar.d(flowableInterval$IntervalSubscriber, this.f86653c, this.f86654d, this.f86655e));
        } else {
            io.reactivex.internal.schedulers.t tVar = new io.reactivex.internal.schedulers.t();
            DisposableHelper.setOnce(atomicReference, tVar);
            tVar.c(flowableInterval$IntervalSubscriber, this.f86653c, this.f86654d, this.f86655e);
        }
    }
}
