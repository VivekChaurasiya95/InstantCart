package io.reactivex.subjects;

import com.facebook.appevents.j;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.n;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f86937g = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a[] f86938h = new a[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a[] f86939i = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f86940a;
    public final AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f86941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lock f86942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f86943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f86944f;

    public b() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f86941c = reentrantReadWriteLock.readLock();
        this.f86942d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(f86938h);
        this.f86940a = new AtomicReference();
        this.f86943e = new AtomicReference();
    }

    public final Object a() {
        Object obj = this.f86940a.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return NotificationLite.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(a aVar) {
        a[] aVarArr;
        while (true) {
            AtomicReference atomicReference = this.b;
            a[] aVarArr2 = (a[]) atomicReference.get();
            int length = aVarArr2.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (aVarArr2[i2] == aVar) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr = f86938h;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr2, 0, aVarArr3, 0, i2);
                System.arraycopy(aVarArr2, i2 + 1, aVarArr3, i2, (length - i2) - 1);
                aVarArr = aVarArr3;
            }
            while (!atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                if (atomicReference.get() != aVarArr2) {
                }
            }
            return;
        }
    }

    @Override // io.reactivex.n
    public final void onComplete() {
        AtomicReference atomicReference;
        Throwable th = io.reactivex.internal.util.b.f86876a;
        do {
            atomicReference = this.f86943e;
            if (atomicReference.compareAndSet(null, th)) {
                Object objComplete = NotificationLite.complete();
                AtomicReference atomicReference2 = this.b;
                a[] aVarArr = f86939i;
                a[] aVarArr2 = (a[]) atomicReference2.getAndSet(aVarArr);
                if (aVarArr2 != aVarArr) {
                    Lock lock = this.f86942d;
                    lock.lock();
                    this.f86944f++;
                    this.f86940a.lazySet(objComplete);
                    lock.unlock();
                }
                for (a aVar : aVarArr2) {
                    aVar.a(this.f86944f, objComplete);
                }
                return;
            }
        } while (atomicReference.get() == null);
    }

    @Override // io.reactivex.n
    public final void onError(Throwable th) {
        AtomicReference atomicReference;
        io.reactivex.internal.functions.d.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        do {
            atomicReference = this.f86943e;
            if (atomicReference.compareAndSet(null, th)) {
                Object objError = NotificationLite.error(th);
                AtomicReference atomicReference2 = this.b;
                a[] aVarArr = f86939i;
                a[] aVarArr2 = (a[]) atomicReference2.getAndSet(aVarArr);
                if (aVarArr2 != aVarArr) {
                    Lock lock = this.f86942d;
                    lock.lock();
                    this.f86944f++;
                    this.f86940a.lazySet(objError);
                    lock.unlock();
                }
                for (a aVar : aVarArr2) {
                    aVar.a(this.f86944f, objError);
                }
                return;
            }
        } while (atomicReference.get() == null);
        j.G(th);
    }

    @Override // io.reactivex.n
    public final void onNext(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f86943e.get() != null) {
            return;
        }
        Object next = NotificationLite.next(obj);
        Lock lock = this.f86942d;
        lock.lock();
        this.f86944f++;
        this.f86940a.lazySet(next);
        lock.unlock();
        for (a aVar : (a[]) this.b.get()) {
            aVar.a(this.f86944f, next);
        }
    }

    @Override // io.reactivex.n
    public final void onSubscribe(io.reactivex.disposables.b bVar) {
        if (this.f86943e.get() != null) {
            bVar.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.j
    public final void subscribeActual(n nVar) {
        androidx.compose.foundation.lazy.staggeredgrid.j jVar;
        a aVar = new a(nVar, this);
        nVar.onSubscribe(aVar);
        AtomicReference atomicReference = this.b;
        while (true) {
            a[] aVarArr = (a[]) atomicReference.get();
            if (aVarArr == f86939i) {
                Throwable th = (Throwable) this.f86943e.get();
                if (th == io.reactivex.internal.util.b.f86876a) {
                    nVar.onComplete();
                    return;
                } else {
                    nVar.onError(th);
                    return;
                }
            }
            int length = aVarArr.length;
            a[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            do {
                if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                    if (aVar.f86935g) {
                        b(aVar);
                        return;
                    }
                    if (aVar.f86935g) {
                        return;
                    }
                    synchronized (aVar) {
                        try {
                            if (aVar.f86935g) {
                                return;
                            }
                            if (aVar.f86931c) {
                                return;
                            }
                            b bVar = aVar.b;
                            Lock lock = bVar.f86941c;
                            lock.lock();
                            aVar.f86936h = bVar.f86944f;
                            Object obj = bVar.f86940a.get();
                            lock.unlock();
                            aVar.f86932d = obj != null;
                            aVar.f86931c = true;
                            if (obj == null || aVar.test(obj)) {
                                return;
                            }
                            while (!aVar.f86935g) {
                                synchronized (aVar) {
                                    try {
                                        jVar = aVar.f86933e;
                                        if (jVar == null) {
                                            aVar.f86932d = false;
                                            return;
                                        }
                                        aVar.f86933e = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                jVar.p(aVar);
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } while (atomicReference.get() == aVarArr);
        }
    }
}
