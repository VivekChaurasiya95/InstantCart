package io.reactivex;

import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.d0;
import io.reactivex.internal.operators.flowable.e0;
import io.reactivex.internal.operators.observable.v;
import io.reactivex.internal.operators.observable.x;
import io.reactivex.internal.operators.observable.z;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements m {
    public static int bufferSize() {
        return d.f86431a;
    }

    public static <T> j create(l lVar) {
        io.reactivex.internal.functions.d.b(lVar, "source is null");
        return new io.reactivex.internal.operators.observable.b(lVar);
    }

    public static <T> j empty() {
        return io.reactivex.internal.operators.observable.d.f86707a;
    }

    public static <T> j fromCallable(Callable<? extends T> callable) {
        io.reactivex.internal.functions.d.b(callable, "supplier is null");
        return new io.reactivex.internal.operators.observable.g(callable);
    }

    public static j interval(long j2, long j3, TimeUnit timeUnit, s sVar) {
        io.reactivex.internal.functions.d.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new io.reactivex.internal.operators.observable.l(Math.max(0L, j2), Math.max(0L, j3), timeUnit, sVar);
    }

    public static <T> j just(T t) {
        io.reactivex.internal.functions.d.b(t, "item is null");
        return new io.reactivex.internal.operators.observable.m(t);
    }

    public static j timer(long j2, TimeUnit timeUnit, s sVar) {
        io.reactivex.internal.functions.d.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new v(Math.max(j2, 0L), timeUnit, sVar);
    }

    public static <T, R> j zip(Iterable<? extends m> iterable, io.reactivex.functions.c cVar) {
        io.reactivex.internal.functions.d.b(cVar, "zipper is null");
        io.reactivex.internal.functions.d.b(iterable, "sources is null");
        return new z(iterable, cVar, bufferSize());
    }

    public final Object blockingFirst(Object obj) {
        io.reactivex.internal.observers.a aVar = new io.reactivex.internal.observers.a(1);
        subscribe(aVar);
        if (aVar.getCount() != 0) {
            try {
                aVar.await();
            } catch (InterruptedException e2) {
                aVar.dispose();
                throw io.reactivex.internal.util.b.d(e2);
            }
        }
        Throwable th = aVar.b;
        if (th != null) {
            throw io.reactivex.internal.util.b.d(th);
        }
        Object obj2 = aVar.f86451a;
        return obj2 != null ? obj2 : obj;
    }

    public final <U> j cast(Class<U> cls) {
        io.reactivex.internal.functions.d.b(cls, "clazz is null");
        return map(new com.google.android.play.core.integrity.d(cls));
    }

    public final <U> j delaySubscription(m mVar) {
        io.reactivex.internal.functions.d.b(mVar, "other is null");
        return new io.reactivex.internal.operators.observable.c(this, mVar);
    }

    public final j filter(io.reactivex.functions.d dVar) {
        io.reactivex.internal.functions.d.b(dVar, "predicate is null");
        return new io.reactivex.internal.operators.observable.s(this, dVar, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> j flatMap(io.reactivex.functions.c cVar, boolean z, int i2, int i3) throws Exception {
        io.reactivex.internal.functions.d.b(cVar, "mapper is null");
        io.reactivex.internal.functions.d.c(i2, "maxConcurrency");
        io.reactivex.internal.functions.d.c(i3, "bufferSize");
        if (!(this instanceof io.reactivex.internal.fuseable.e)) {
            return new io.reactivex.internal.operators.observable.f(this, cVar, z, i2, i3);
        }
        Object objCall = ((io.reactivex.internal.fuseable.e) this).call();
        return objCall == null ? empty() : in.swiggy.android.widget.list.expandable.cta.di.a.R(objCall, cVar);
    }

    public final j hide() {
        return new io.reactivex.internal.operators.observable.i(this);
    }

    public final a ignoreElements() {
        return new io.reactivex.internal.operators.observable.k(this);
    }

    public final <R> j map(io.reactivex.functions.c cVar) {
        io.reactivex.internal.functions.d.b(cVar, "mapper is null");
        return new io.reactivex.internal.operators.observable.s(this, cVar, 2);
    }

    public final j observeOn(s sVar, boolean z, int i2) {
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        io.reactivex.internal.functions.d.c(i2, "bufferSize");
        return new io.reactivex.internal.operators.observable.n(this, sVar, z, i2);
    }

    public final <U> j ofType(Class<U> cls) {
        io.reactivex.internal.functions.d.b(cls, "clazz is null");
        return filter(new com.moengage.core.internal.utils.f(cls)).cast(cls);
    }

    public final g singleElement() {
        return new io.reactivex.internal.operators.observable.q(this);
    }

    public final t<Object> singleOrError() {
        return new io.reactivex.internal.operators.maybe.e(this, 1);
    }

    public final io.reactivex.disposables.b subscribe(io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar, io.reactivex.functions.b bVar3) {
        io.reactivex.internal.functions.d.b(bVar, "onNext is null");
        io.reactivex.internal.functions.d.b(bVar2, "onError is null");
        io.reactivex.internal.functions.d.b(aVar, "onComplete is null");
        io.reactivex.internal.functions.d.b(bVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(bVar, bVar2, aVar, bVar3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    public abstract void subscribeActual(n nVar);

    public final j subscribeOn(s sVar) {
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new io.reactivex.internal.operators.observable.s(this, sVar, 0);
    }

    public final j take(long j2) {
        if (j2 >= 0) {
            return new io.reactivex.internal.operators.observable.u(this, j2);
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j2, "count >= 0 required but it was "));
        return null;
    }

    public final d<Object> toFlowable(BackpressureStrategy backpressureStrategy) {
        io.reactivex.internal.operators.flowable.b bVar = new io.reactivex.internal.operators.flowable.b(this, 1);
        int i2 = i.f86437a[backpressureStrategy.ordinal()];
        if (i2 == 1) {
            return new c0(bVar);
        }
        if (i2 == 2) {
            return new e0(bVar, 0);
        }
        if (i2 != 3) {
            return i2 != 4 ? bVar.j() : new d0(bVar);
        }
        return bVar;
    }

    public final j unsubscribeOn(s sVar) {
        io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
        return new x(this, sVar);
    }

    public final j delaySubscription(long j2, TimeUnit timeUnit, s sVar) {
        return delaySubscription(timer(j2, timeUnit, sVar));
    }

    public final j observeOn(s sVar) {
        return observeOn(sVar, false, bufferSize());
    }

    public static j timer(long j2, TimeUnit timeUnit) {
        return timer(j2, timeUnit, io.reactivex.schedulers.f.b);
    }

    public static j interval(long j2, long j3, TimeUnit timeUnit) {
        return interval(j2, j3, timeUnit, io.reactivex.schedulers.f.b);
    }

    public final io.reactivex.disposables.b subscribe(io.reactivex.functions.b bVar) {
        return subscribe(bVar, io.reactivex.internal.functions.c.f86443e, io.reactivex.internal.functions.c.f86441c, io.reactivex.internal.functions.c.f86442d);
    }

    public final io.reactivex.disposables.b subscribe(io.reactivex.functions.b bVar, io.reactivex.functions.b bVar2) {
        return subscribe(bVar, bVar2, io.reactivex.internal.functions.c.f86441c, io.reactivex.internal.functions.c.f86442d);
    }

    public final io.reactivex.disposables.b subscribe() {
        com.moengage.core.internal.repository.e eVar = io.reactivex.internal.functions.c.f86443e;
        io.reactivex.internal.functions.a aVar = io.reactivex.internal.functions.c.f86441c;
        in.swiggy.android.analytics.gtm.b bVar = io.reactivex.internal.functions.c.f86442d;
        return subscribe(bVar, eVar, aVar, bVar);
    }

    @Override // io.reactivex.m
    public final void subscribe(n nVar) {
        io.reactivex.internal.functions.d.b(nVar, "observer is null");
        try {
            subscribeActual(nVar);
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

    public final <R> j flatMap(io.reactivex.functions.c cVar, boolean z) {
        return flatMap(cVar, z, Integer.MAX_VALUE);
    }

    public final <R> j flatMap(io.reactivex.functions.c cVar, boolean z, int i2) {
        return flatMap(cVar, z, i2, bufferSize());
    }

    public final <R> j flatMap(io.reactivex.functions.c cVar) {
        return flatMap(cVar, false);
    }
}
