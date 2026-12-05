package io.reactivex.internal.operators.flowable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeUnit f86591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.s f86592e;

    public e(io.reactivex.d dVar, long j2, io.reactivex.s sVar) {
        super(dVar);
        this.f86590c = j2;
        this.f86591d = TimeUnit.MILLISECONDS;
        this.f86592e = sVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        this.b.n(new FlowableDebounceTimed$DebounceTimedSubscriber(new io.reactivex.subscribers.c(fVar), this.f86590c, this.f86591d, this.f86592e.a()));
    }
}
