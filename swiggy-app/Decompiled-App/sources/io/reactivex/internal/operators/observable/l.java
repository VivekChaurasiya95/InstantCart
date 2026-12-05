package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends io.reactivex.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.s f86719a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f86721d;

    public l(long j2, long j3, TimeUnit timeUnit, io.reactivex.s sVar) {
        this.b = j2;
        this.f86720c = j3;
        this.f86721d = timeUnit;
        this.f86719a = sVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        ObservableInterval$IntervalObserver observableInterval$IntervalObserver = new ObservableInterval$IntervalObserver(nVar);
        nVar.onSubscribe(observableInterval$IntervalObserver);
        io.reactivex.s sVar = this.f86719a;
        boolean z = sVar instanceof io.reactivex.internal.schedulers.u;
        TimeUnit timeUnit = this.f86721d;
        if (!z) {
            DisposableHelper.setOnce(observableInterval$IntervalObserver, sVar.d(observableInterval$IntervalObserver, this.b, this.f86720c, timeUnit));
            return;
        }
        io.reactivex.internal.schedulers.t tVar = new io.reactivex.internal.schedulers.t();
        DisposableHelper.setOnce(observableInterval$IntervalObserver, tVar);
        tVar.c(observableInterval$IntervalObserver, this.b, this.f86720c, timeUnit);
    }
}
