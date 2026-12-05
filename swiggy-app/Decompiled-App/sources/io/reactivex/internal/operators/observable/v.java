package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends io.reactivex.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.s f86736a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f86737c;

    public v(long j2, TimeUnit timeUnit, io.reactivex.s sVar) {
        this.b = j2;
        this.f86737c = timeUnit;
        this.f86736a = sVar;
    }

    @Override // io.reactivex.j
    public final void subscribeActual(io.reactivex.n nVar) {
        ObservableTimer$TimerObserver observableTimer$TimerObserver = new ObservableTimer$TimerObserver(nVar);
        nVar.onSubscribe(observableTimer$TimerObserver);
        DisposableHelper.trySet(observableTimer$TimerObserver, this.f86736a.c(observableTimer$TimerObserver, this.b, this.f86737c));
    }
}
