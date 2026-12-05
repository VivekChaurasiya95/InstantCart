package io.reactivex;

import io.reactivex.internal.operators.flowable.FlowableInternalHelper$RequestMax;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.operators.flowable.b0;
import io.reactivex.internal.operators.flowable.m0;
import io.reactivex.internal.operators.flowable.p0;
import io.reactivex.internal.operators.flowable.w;
import io.reactivex.internal.operators.flowable.x;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscribers.StrictSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d<T> implements org.reactivestreams.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f86431a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public static d d(org.reactivestreams.a... aVarArr) {
        if (aVarArr.length == 0) {
            return io.reactivex.internal.operators.flowable.p.b;
        }
        int i2 = 0;
        if (aVarArr.length != 1) {
            return new io.reactivex.internal.operators.flowable.b(aVarArr, i2);
        }
        org.reactivestreams.a aVar = aVarArr[0];
        if (aVar instanceof d) {
            return (d) aVar;
        }
        io.reactivex.internal.functions.d.b(aVar, "source is null");
        return new io.reactivex.internal.operators.flowable.f(aVar, 2);
    }

    public static w g(long j2, long j3, TimeUnit timeUnit, s sVar) {
        io.reactivex.internal.functions.d.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new w(Math.max(0L, j2), Math.max(0L, j3), timeUnit, sVar);
    }

    public static x h(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "item is null");
        return new x(obj);
    }

    public static p0 q(long j2, TimeUnit timeUnit, s sVar) {
        io.reactivex.internal.functions.d.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new p0(Math.max(0L, j2), timeUnit, sVar);
    }

    @Override // org.reactivestreams.a
    public final void a(org.reactivestreams.b bVar) {
        if (bVar instanceof f) {
            n((f) bVar);
        } else {
            io.reactivex.internal.functions.d.b(bVar, "s is null");
            n(new StrictSubscriber(bVar));
        }
    }

    public final Object c() {
        io.reactivex.internal.subscribers.c cVar = new io.reactivex.internal.subscribers.c(1);
        n(cVar);
        if (cVar.getCount() != 0) {
            try {
                cVar.await();
            } catch (InterruptedException e2) {
                org.reactivestreams.c cVar2 = cVar.f86863c;
                cVar.f86863c = SubscriptionHelper.CANCELLED;
                if (cVar2 != null) {
                    cVar2.cancel();
                }
                throw io.reactivex.internal.util.b.d(e2);
            }
        }
        Throwable th = cVar.b;
        if (th != null) {
            throw io.reactivex.internal.util.b.d(th);
        }
        Object obj = cVar.f86862a;
        if (obj != null) {
            return obj;
        }
        retrofit2.b.a();
        return null;
    }

    public final io.reactivex.internal.operators.flowable.e e(long j2) {
        s sVar = io.reactivex.schedulers.f.b;
        io.reactivex.internal.functions.d.b(TimeUnit.MILLISECONDS, "unit is null");
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new io.reactivex.internal.operators.flowable.e(this, j2, sVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final d f(io.reactivex.functions.c cVar) throws Exception {
        int i2 = f86431a;
        io.reactivex.internal.functions.d.c(i2, "maxConcurrency");
        io.reactivex.internal.functions.d.c(i2, "bufferSize");
        if (!(this instanceof io.reactivex.internal.fuseable.e)) {
            return new io.reactivex.internal.operators.flowable.s(this, cVar, i2, i2);
        }
        Object objCall = ((io.reactivex.internal.fuseable.e) this).call();
        return objCall == null ? io.reactivex.internal.operators.flowable.p.b : in.swiggy.android.widget.multisizemxn.item.n.F(objCall, cVar);
    }

    public final a0 i(s sVar) {
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        int i2 = f86431a;
        io.reactivex.internal.functions.d.c(i2, "bufferSize");
        return new a0(this, sVar, i2);
    }

    public final b0 j() {
        int i2 = f86431a;
        io.reactivex.internal.functions.d.c(i2, "capacity");
        return new b0(this, i2);
    }

    public final io.reactivex.disposables.b k(io.reactivex.functions.b bVar) {
        return m(bVar, io.reactivex.internal.functions.c.f86443e, io.reactivex.internal.functions.c.f86441c, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    public final io.reactivex.disposables.b l(io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2) {
        return m(bVar, bVar2, io.reactivex.internal.functions.c.f86441c, FlowableInternalHelper$RequestMax.INSTANCE);
    }

    public final io.reactivex.disposables.b m(io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar, io.reactivex.functions.b bVar3) {
        io.reactivex.internal.functions.d.b(bVar3, "onSubscribe is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(bVar, bVar2, aVar, bVar3);
        n(lambdaSubscriber);
        return lambdaSubscriber;
    }

    public final void n(f fVar) {
        io.reactivex.internal.functions.d.b(fVar, "s is null");
        try {
            o(fVar);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            com.facebook.appevents.j.G(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void o(f fVar);

    public final m0 p(s sVar) {
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new m0(this, sVar, !(this instanceof io.reactivex.internal.operators.flowable.d));
    }
}
