package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends io.reactivex.d {
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.c f86604c;

    public h0(Object obj, io.reactivex.functions.c cVar) {
        this.b = obj;
        this.f86604c = cVar;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        try {
            Object objApply = this.f86604c.apply(this.b);
            io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null Publisher");
            org.reactivestreams.a aVar = (org.reactivestreams.a) objApply;
            if (!(aVar instanceof Callable)) {
                aVar.a(fVar);
                return;
            }
            try {
                Object objCall = ((Callable) aVar).call();
                if (objCall == null) {
                    EmptySubscription.complete(fVar);
                } else {
                    fVar.onSubscribe(new ScalarSubscription(objCall, fVar));
                }
            } catch (Throwable th) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                EmptySubscription.error(th, fVar);
            }
        } catch (Throwable th2) {
            EmptySubscription.error(th2, fVar);
        }
    }
}
