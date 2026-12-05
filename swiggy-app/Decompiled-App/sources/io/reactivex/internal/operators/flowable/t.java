package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends io.reactivex.d implements Callable {
    public final Callable b;

    public t(Callable callable) {
        this.b = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        Object objCall = this.b.call();
        io.reactivex.internal.functions.d.b(objCall, "The callable returned a null value");
        return objCall;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(fVar);
        fVar.onSubscribe(deferredScalarSubscription);
        try {
            Object objCall = this.b.call();
            io.reactivex.internal.functions.d.b(objCall, "The callable returned a null value");
            deferredScalarSubscription.a(objCall);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            if (deferredScalarSubscription.get() == 4) {
                com.facebook.appevents.j.G(th);
            } else {
                fVar.onError(th);
            }
        }
    }
}
