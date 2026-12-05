package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
final class ObservableFlatMap$MergeObserver<T, U> extends AtomicInteger implements io.reactivex.disposables.b, io.reactivex.n {
    public static final ObservableFlatMap$InnerObserver[] q = new ObservableFlatMap$InnerObserver[0];
    public static final ObservableFlatMap$InnerObserver[] r = new ObservableFlatMap$InnerObserver[0];
    private static final long serialVersionUID = -2117620485640801370L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.reactivex.n f86672a;
    public final io.reactivex.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile io.reactivex.internal.fuseable.f f86676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f86677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicThrowable f86678h = new AtomicThrowable();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f86679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicReference f86680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.reactivex.disposables.b f86681k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f86682l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f86683m;
    public int n;
    public final ArrayDeque o;
    public int p;

    public ObservableFlatMap$MergeObserver(io.reactivex.n nVar, io.reactivex.functions.c cVar, boolean z, int i2, int i3) {
        this.f86672a = nVar;
        this.b = cVar;
        this.f86673c = z;
        this.f86674d = i2;
        this.f86675e = i3;
        if (i2 != Integer.MAX_VALUE) {
            this.o = new ArrayDeque(i2);
        }
        this.f86680j = new AtomicReference(q);
    }

    public final boolean a() {
        if (!this.f86679i) {
            Throwable th = this.f86678h.get();
            if (this.f86673c || th == null) {
                return false;
            }
            b();
            AtomicThrowable atomicThrowable = this.f86678h;
            atomicThrowable.getClass();
            Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
            if (thB != io.reactivex.internal.util.b.f86876a) {
                this.f86672a.onError(thB);
            }
        }
        return true;
    }

    public final boolean b() {
        ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr;
        this.f86681k.dispose();
        AtomicReference atomicReference = this.f86680j;
        ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr2 = (ObservableFlatMap$InnerObserver[]) atomicReference.get();
        ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr3 = r;
        if (observableFlatMap$InnerObserverArr2 == observableFlatMap$InnerObserverArr3 || (observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) atomicReference.getAndSet(observableFlatMap$InnerObserverArr3)) == observableFlatMap$InnerObserverArr3) {
            return false;
        }
        for (ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver : observableFlatMap$InnerObserverArr) {
            observableFlatMap$InnerObserver.getClass();
            DisposableHelper.dispose(observableFlatMap$InnerObserver);
        }
        return true;
    }

    public final void c() {
        if (getAndIncrement() == 0) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe A[PHI: r4
  0x00fe: PHI (r4v10 int) = (r4v8 int), (r4v11 int) binds: [B:71:0x00dd, B:83:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    public final void d() {
        int size;
        boolean z;
        io.reactivex.n nVar = this.f86672a;
        int iAddAndGet = 1;
        while (!a()) {
            io.reactivex.internal.fuseable.f fVar = this.f86676f;
            if (fVar != null) {
                while (!a()) {
                    Object objPoll = fVar.poll();
                    if (objPoll != null) {
                        nVar.onNext(objPoll);
                    }
                }
                return;
            }
            boolean z2 = this.f86677g;
            io.reactivex.internal.fuseable.f fVar2 = this.f86676f;
            ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) this.f86680j.get();
            int length = observableFlatMap$InnerObserverArr.length;
            int i2 = 0;
            if (this.f86674d != Integer.MAX_VALUE) {
                synchronized (this) {
                    size = this.o.size();
                }
            } else {
                size = 0;
            }
            if (z2 && ((fVar2 == null || fVar2.isEmpty()) && length == 0 && size == 0)) {
                AtomicThrowable atomicThrowable = this.f86678h;
                atomicThrowable.getClass();
                Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
                if (thB != io.reactivex.internal.util.b.f86876a) {
                    if (thB == null) {
                        nVar.onComplete();
                        return;
                    } else {
                        nVar.onError(thB);
                        return;
                    }
                }
                return;
            }
            if (length != 0) {
                long j2 = this.f86683m;
                int i3 = this.n;
                if (length <= i3 || observableFlatMap$InnerObserverArr[i3].f86668a != j2) {
                    if (length <= i3) {
                        i3 = 0;
                    }
                    for (int i4 = 0; i4 < length && observableFlatMap$InnerObserverArr[i3].f86668a != j2; i4++) {
                        i3++;
                        if (i3 == length) {
                            i3 = 0;
                        }
                    }
                    this.n = i3;
                    this.f86683m = observableFlatMap$InnerObserverArr[i3].f86668a;
                }
                int i5 = 0;
                for (int i6 = 0; i6 < length; i6++) {
                    if (a()) {
                        return;
                    }
                    ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver = observableFlatMap$InnerObserverArr[i3];
                    io.reactivex.internal.fuseable.g gVar = observableFlatMap$InnerObserver.f86670d;
                    if (gVar != null) {
                        do {
                            try {
                                Object objPoll2 = gVar.poll();
                                if (objPoll2 == null) {
                                    z = observableFlatMap$InnerObserver.f86669c;
                                    io.reactivex.internal.fuseable.g gVar2 = observableFlatMap$InnerObserver.f86670d;
                                    if (z && (gVar2 == null || gVar2.isEmpty())) {
                                        e(observableFlatMap$InnerObserver);
                                        if (a()) {
                                            return;
                                        } else {
                                            i5++;
                                        }
                                    }
                                    i3++;
                                    if (i3 == length) {
                                        i3 = 0;
                                    }
                                } else {
                                    nVar.onNext(objPoll2);
                                }
                            } catch (Throwable th) {
                                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                                DisposableHelper.dispose(observableFlatMap$InnerObserver);
                                AtomicThrowable atomicThrowable2 = this.f86678h;
                                atomicThrowable2.getClass();
                                io.reactivex.internal.util.b.a(atomicThrowable2, th);
                                if (a()) {
                                    return;
                                }
                                e(observableFlatMap$InnerObserver);
                                i5++;
                                i3++;
                                if (i3 == length) {
                                }
                            }
                        } while (!a());
                        return;
                    }
                    z = observableFlatMap$InnerObserver.f86669c;
                    io.reactivex.internal.fuseable.g gVar3 = observableFlatMap$InnerObserver.f86670d;
                    if (z) {
                        e(observableFlatMap$InnerObserver);
                        if (a()) {
                            return;
                        } else {
                            i5++;
                        }
                    }
                    i3++;
                    if (i3 == length) {
                        i3 = 0;
                    }
                }
                this.n = i3;
                this.f86683m = observableFlatMap$InnerObserverArr[i3].f86668a;
                i2 = i5;
            }
            if (i2 == 0) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else if (this.f86674d != Integer.MAX_VALUE) {
                while (true) {
                    int i7 = i2 - 1;
                    if (i2 != 0) {
                        synchronized (this) {
                            try {
                                io.reactivex.m mVar = (io.reactivex.m) this.o.poll();
                                if (mVar == null) {
                                    this.p--;
                                } else {
                                    f(mVar);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        i2 = i7;
                    }
                }
            } else {
                continue;
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        if (this.f86679i) {
            return;
        }
        this.f86679i = true;
        if (b()) {
            AtomicThrowable atomicThrowable = this.f86678h;
            atomicThrowable.getClass();
            Throwable thB = io.reactivex.internal.util.b.b(atomicThrowable);
            if (thB == null || thB == io.reactivex.internal.util.b.f86876a) {
                return;
            }
            com.facebook.appevents.j.G(thB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver) {
        ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr;
        while (true) {
            AtomicReference atomicReference = this.f86680j;
            ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr2 = (ObservableFlatMap$InnerObserver[]) atomicReference.get();
            int length = observableFlatMap$InnerObserverArr2.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (observableFlatMap$InnerObserverArr2[i2] == observableFlatMap$InnerObserver) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                observableFlatMap$InnerObserverArr = q;
            } else {
                ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr3 = new ObservableFlatMap$InnerObserver[length - 1];
                System.arraycopy(observableFlatMap$InnerObserverArr2, 0, observableFlatMap$InnerObserverArr3, 0, i2);
                System.arraycopy(observableFlatMap$InnerObserverArr2, i2 + 1, observableFlatMap$InnerObserverArr3, i2, (length - i2) - 1);
                observableFlatMap$InnerObserverArr = observableFlatMap$InnerObserverArr3;
            }
            while (!atomicReference.compareAndSet(observableFlatMap$InnerObserverArr2, observableFlatMap$InnerObserverArr)) {
                if (atomicReference.get() != observableFlatMap$InnerObserverArr2) {
                }
            }
            return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(io.reactivex.m mVar) {
        boolean z;
        do {
            z = false;
            if (mVar instanceof Callable) {
                try {
                    Object objCall = ((Callable) mVar).call();
                    if (objCall != null) {
                        if (get() == 0 && compareAndSet(0, 1)) {
                            this.f86672a.onNext(objCall);
                            if (decrementAndGet() != 0) {
                                d();
                            }
                        } else {
                            io.reactivex.internal.fuseable.f bVar = this.f86676f;
                            if (bVar == null) {
                                bVar = this.f86674d == Integer.MAX_VALUE ? new io.reactivex.internal.queue.b(this.f86675e) : new SpscArrayQueue(this.f86674d);
                                this.f86676f = bVar;
                            }
                            if (bVar.offer(objCall)) {
                                if (getAndIncrement() != 0) {
                                    return;
                                }
                                d();
                            } else {
                                onError(new IllegalStateException("Scalar queue full?!"));
                            }
                        }
                    }
                } catch (Throwable th) {
                    in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                    AtomicThrowable atomicThrowable = this.f86678h;
                    atomicThrowable.getClass();
                    io.reactivex.internal.util.b.a(atomicThrowable, th);
                    c();
                }
                if (this.f86674d == Integer.MAX_VALUE) {
                    return;
                }
                synchronized (this) {
                    try {
                        mVar = (io.reactivex.m) this.o.poll();
                        if (mVar == null) {
                            this.p--;
                            z = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } else {
                long j2 = this.f86682l;
                this.f86682l = 1 + j2;
                ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver = new ObservableFlatMap$InnerObserver(this, j2);
                AtomicReference atomicReference = this.f86680j;
                while (true) {
                    ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) atomicReference.get();
                    if (observableFlatMap$InnerObserverArr == r) {
                        DisposableHelper.dispose(observableFlatMap$InnerObserver);
                        return;
                    }
                    int length = observableFlatMap$InnerObserverArr.length;
                    ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr2 = new ObservableFlatMap$InnerObserver[length + 1];
                    System.arraycopy(observableFlatMap$InnerObserverArr, 0, observableFlatMap$InnerObserverArr2, 0, length);
                    observableFlatMap$InnerObserverArr2[length] = observableFlatMap$InnerObserver;
                    do {
                        if (atomicReference.compareAndSet(observableFlatMap$InnerObserverArr, observableFlatMap$InnerObserverArr2)) {
                            mVar.subscribe(observableFlatMap$InnerObserver);
                            return;
                        }
                    } while (atomicReference.get() == observableFlatMap$InnerObserverArr);
                }
            }
        } while (!z);
        c();
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86679i;
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        if (this.f86677g) {
            return;
        }
        this.f86677g = true;
        c();
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        if (this.f86677g) {
            com.facebook.appevents.j.G(th);
            return;
        }
        AtomicThrowable atomicThrowable = this.f86678h;
        atomicThrowable.getClass();
        if (!io.reactivex.internal.util.b.a(atomicThrowable, th)) {
            com.facebook.appevents.j.G(th);
        } else {
            this.f86677g = true;
            c();
        }
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        if (this.f86677g) {
            return;
        }
        try {
            Object objApply = this.b.apply(obj);
            io.reactivex.internal.functions.d.b(objApply, "The mapper returned a null ObservableSource");
            io.reactivex.m mVar = (io.reactivex.m) objApply;
            if (this.f86674d != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        int i2 = this.p;
                        if (i2 == this.f86674d) {
                            this.o.offer(mVar);
                            return;
                        }
                        this.p = i2 + 1;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            f(mVar);
        } catch (Throwable th2) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th2);
            this.f86681k.dispose();
            onError(th2);
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (DisposableHelper.validate(this.f86681k, bVar)) {
            this.f86681k = bVar;
            this.f86672a.onSubscribe(this);
        }
    }
}
