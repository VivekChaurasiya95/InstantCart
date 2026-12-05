package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends a implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f86587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f86588d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(b bVar) {
        super(bVar);
        this.f86587c = 0;
        this.f86588d = this;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        int i2 = this.f86587c;
        io.reactivex.d dVar = this.b;
        Object obj = this.f86588d;
        switch (i2) {
            case 0:
                dVar.n(new FlowableOnBackpressureDrop$BackpressureDropSubscriber(fVar, (c0) obj));
                break;
            case 1:
                io.reactivex.subscribers.c cVar = new io.reactivex.subscribers.c(fVar);
                io.reactivex.processors.d dVarR = new io.reactivex.processors.e().r();
                try {
                    org.reactivestreams.a aVar = (org.reactivestreams.a) ((in.swiggy.android.tejas.payment.manager.b) obj).apply(dVarR);
                    FlowableRepeatWhen$WhenReceiver flowableRepeatWhen$WhenReceiver = new FlowableRepeatWhen$WhenReceiver(dVar);
                    FlowableRetryWhen$RetryWhenSubscriber flowableRetryWhen$RetryWhenSubscriber = new FlowableRetryWhen$RetryWhenSubscriber(cVar, dVarR, flowableRepeatWhen$WhenReceiver);
                    flowableRepeatWhen$WhenReceiver.f86544d = flowableRetryWhen$RetryWhenSubscriber;
                    fVar.onSubscribe(flowableRetryWhen$RetryWhenSubscriber);
                    aVar.a(flowableRepeatWhen$WhenReceiver);
                    flowableRepeatWhen$WhenReceiver.onNext(0);
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    EmptySubscription.error(th, fVar);
                    return;
                }
                break;
            default:
                io.reactivex.functions.d dVar2 = (io.reactivex.functions.d) obj;
                if (!(fVar instanceof io.reactivex.internal.fuseable.a)) {
                    dVar.n(new r(fVar, dVar2));
                } else {
                    dVar.n(new q((io.reactivex.internal.fuseable.a) fVar, dVar2, 0));
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(io.reactivex.d dVar, Object obj, int i2) {
        super(dVar);
        this.f86587c = i2;
        this.f86588d = obj;
    }
}
