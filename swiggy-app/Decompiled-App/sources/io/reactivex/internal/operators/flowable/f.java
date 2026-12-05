package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends io.reactivex.d {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86594c;

    public /* synthetic */ f(Object obj, int i2) {
        this.b = i2;
        this.f86594c = obj;
    }

    @Override // io.reactivex.d
    public final void o(io.reactivex.f fVar) {
        int i2 = this.b;
        Object obj = this.f86594c;
        switch (i2) {
            case 0:
                try {
                    Object objCall = ((in.swiggy.android.repositories.cart.services.g) obj).call();
                    io.reactivex.internal.functions.d.b(objCall, "The publisher supplied is null");
                    ((org.reactivestreams.a) objCall).a(fVar);
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    EmptySubscription.error(th, fVar);
                    return;
                }
                break;
            case 1:
                try {
                    th = (Throwable) ((androidx.loader.content.b) obj).b;
                } catch (Throwable th2) {
                    th = th2;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                }
                EmptySubscription.error(th, fVar);
                break;
            default:
                ((org.reactivestreams.a) obj).a(fVar);
                break;
        }
    }
}
