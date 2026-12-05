package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public final class n0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86636c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeUnit f86638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.s f86639f;

    public n0(x xVar, long j2, io.reactivex.s sVar) {
        super(xVar);
        this.f86637d = j2;
        this.f86638e = TimeUnit.SECONDS;
        this.f86639f = sVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        int i2 = this.f86636c;
        io.reactivex.d dVar = this.b;
        io.reactivex.s sVar = this.f86639f;
        switch (i2) {
            case 0:
                dVar.n(new FlowableThrottleFirstTimed$DebounceTimedSubscriber(new io.reactivex.subscribers.c(fVar), this.f86637d, this.f86638e, sVar.a()));
                break;
            case 1:
                FlowableTimeoutTimed$TimeoutSubscriber flowableTimeoutTimed$TimeoutSubscriber = new FlowableTimeoutTimed$TimeoutSubscriber(fVar, this.f86637d, this.f86638e, sVar.a());
                fVar.onSubscribe(flowableTimeoutTimed$TimeoutSubscriber);
                io.reactivex.disposables.b bVarB = flowableTimeoutTimed$TimeoutSubscriber.f86575d.b(new com.google.android.gms.measurement.internal.u(0L, flowableTimeoutTimed$TimeoutSubscriber), flowableTimeoutTimed$TimeoutSubscriber.b, flowableTimeoutTimed$TimeoutSubscriber.f86574c);
                SequentialDisposable sequentialDisposable = flowableTimeoutTimed$TimeoutSubscriber.f86576e;
                sequentialDisposable.getClass();
                DisposableHelper.replace(sequentialDisposable, bVarB);
                dVar.n(flowableTimeoutTimed$TimeoutSubscriber);
                break;
            default:
                dVar.n(new g(new io.reactivex.subscribers.c(fVar), this.f86637d, this.f86638e, sVar.a()));
                break;
        }
    }

    public n0(io.reactivex.d dVar, long j2, io.reactivex.s sVar) {
        super(dVar);
        this.f86637d = j2;
        this.f86638e = TimeUnit.SECONDS;
        this.f86639f = sVar;
    }

    public n0(io.reactivex.processors.c cVar, long j2, io.reactivex.s sVar) {
        super(cVar);
        this.f86637d = j2;
        this.f86638e = TimeUnit.MILLISECONDS;
        this.f86639f = sVar;
    }
}
