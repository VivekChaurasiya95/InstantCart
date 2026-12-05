package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.functions.c f86648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86650e;

    public s(io.reactivex.d dVar, io.reactivex.functions.c cVar, int i2, int i3) {
        super(dVar);
        this.f86648c = cVar;
        this.f86649d = i2;
        this.f86650e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        io.reactivex.d dVar = this.b;
        boolean z = dVar instanceof Callable;
        io.reactivex.functions.c cVar = this.f86648c;
        if (!z) {
            dVar.n(new FlowableFlatMap$MergeSubscriber(fVar, cVar, this.f86649d, this.f86650e));
            return;
        }
        try {
            Object objCall = ((Callable) dVar).call();
            if (objCall == null) {
                EmptySubscription.complete(fVar);
                return;
            }
            try {
                Object objApply = cVar.apply(objCall);
                io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null Publisher");
                org.reactivestreams.a aVar = (org.reactivestreams.a) objApply;
                if (!(aVar instanceof Callable)) {
                    aVar.a(fVar);
                    return;
                }
                try {
                    Object objCall2 = ((Callable) aVar).call();
                    if (objCall2 == null) {
                        EmptySubscription.complete(fVar);
                    } else {
                        fVar.onSubscribe(new ScalarSubscription(objCall2, fVar));
                    }
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    EmptySubscription.error(th, fVar);
                }
            } catch (Throwable th2) {
                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
                EmptySubscription.error(th2, fVar);
            }
        } catch (Throwable th3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th3);
            EmptySubscription.error(th3, fVar);
        }
    }
}
