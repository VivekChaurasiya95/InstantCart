package io.reactivex.processors;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import in.swiggy.android.dagger.j4;
import io.reactivex.f;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object[] f86890h = new Object[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BehaviorProcessor$BehaviorSubscription[] f86891i = new BehaviorProcessor$BehaviorSubscription[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BehaviorProcessor$BehaviorSubscription[] f86892j = new BehaviorProcessor$BehaviorSubscription[0];
    public final AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lock f86893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lock f86894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f86895e = new AtomicReference();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f86896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f86897g;

    public a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f86893c = reentrantReadWriteLock.readLock();
        this.f86894d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference(f86891i);
        this.f86896f = new AtomicReference();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.d
    public final void o(f fVar) {
        j jVar;
        BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription = new BehaviorProcessor$BehaviorSubscription(fVar, this);
        fVar.onSubscribe(behaviorProcessor$BehaviorSubscription);
        AtomicReference atomicReference = this.b;
        while (true) {
            BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr = (BehaviorProcessor$BehaviorSubscription[]) atomicReference.get();
            if (behaviorProcessor$BehaviorSubscriptionArr == f86892j) {
                Throwable th = (Throwable) this.f86896f.get();
                if (th == io.reactivex.internal.util.b.f86876a) {
                    fVar.onComplete();
                    return;
                } else {
                    fVar.onError(th);
                    return;
                }
            }
            int length = behaviorProcessor$BehaviorSubscriptionArr.length;
            BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr2 = new BehaviorProcessor$BehaviorSubscription[length + 1];
            System.arraycopy(behaviorProcessor$BehaviorSubscriptionArr, 0, behaviorProcessor$BehaviorSubscriptionArr2, 0, length);
            behaviorProcessor$BehaviorSubscriptionArr2[length] = behaviorProcessor$BehaviorSubscription;
            do {
                if (atomicReference.compareAndSet(behaviorProcessor$BehaviorSubscriptionArr, behaviorProcessor$BehaviorSubscriptionArr2)) {
                    if (behaviorProcessor$BehaviorSubscription.f86886g) {
                        u(behaviorProcessor$BehaviorSubscription);
                        return;
                    }
                    if (behaviorProcessor$BehaviorSubscription.f86886g) {
                        return;
                    }
                    synchronized (behaviorProcessor$BehaviorSubscription) {
                        try {
                            if (behaviorProcessor$BehaviorSubscription.f86886g) {
                                return;
                            }
                            if (behaviorProcessor$BehaviorSubscription.f86882c) {
                                return;
                            }
                            a aVar = behaviorProcessor$BehaviorSubscription.b;
                            Lock lock = aVar.f86893c;
                            lock.lock();
                            behaviorProcessor$BehaviorSubscription.f86887h = aVar.f86897g;
                            Object obj = aVar.f86895e.get();
                            lock.unlock();
                            behaviorProcessor$BehaviorSubscription.f86883d = obj != null;
                            behaviorProcessor$BehaviorSubscription.f86882c = true;
                            if (obj == null || behaviorProcessor$BehaviorSubscription.test(obj)) {
                                return;
                            }
                            while (!behaviorProcessor$BehaviorSubscription.f86886g) {
                                synchronized (behaviorProcessor$BehaviorSubscription) {
                                    try {
                                        jVar = behaviorProcessor$BehaviorSubscription.f86884e;
                                        if (jVar == null) {
                                            behaviorProcessor$BehaviorSubscription.f86883d = false;
                                            return;
                                        }
                                        behaviorProcessor$BehaviorSubscription.f86884e = null;
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                jVar.p(behaviorProcessor$BehaviorSubscription);
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } while (atomicReference.get() == behaviorProcessor$BehaviorSubscriptionArr);
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        if (j4.z(this.f86896f, io.reactivex.internal.util.b.f86876a)) {
            Object objComplete = NotificationLite.complete();
            AtomicReference atomicReference = this.b;
            BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr = (BehaviorProcessor$BehaviorSubscription[]) atomicReference.get();
            BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr2 = f86892j;
            if (behaviorProcessor$BehaviorSubscriptionArr != behaviorProcessor$BehaviorSubscriptionArr2 && (behaviorProcessor$BehaviorSubscriptionArr = (BehaviorProcessor$BehaviorSubscription[]) atomicReference.getAndSet(behaviorProcessor$BehaviorSubscriptionArr2)) != behaviorProcessor$BehaviorSubscriptionArr2) {
                v(objComplete);
            }
            for (BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription : behaviorProcessor$BehaviorSubscriptionArr) {
                behaviorProcessor$BehaviorSubscription.a(this.f86897g, objComplete);
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        io.reactivex.internal.functions.d.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!in.swiggy.android.widget.deal.and.offer.compose.kit.b.h(this.f86896f, th)) {
            com.facebook.appevents.j.G(th);
            return;
        }
        Object objError = NotificationLite.error(th);
        AtomicReference atomicReference = this.b;
        BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr = (BehaviorProcessor$BehaviorSubscription[]) atomicReference.get();
        BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr2 = f86892j;
        if (behaviorProcessor$BehaviorSubscriptionArr != behaviorProcessor$BehaviorSubscriptionArr2 && (behaviorProcessor$BehaviorSubscriptionArr = (BehaviorProcessor$BehaviorSubscription[]) atomicReference.getAndSet(behaviorProcessor$BehaviorSubscriptionArr2)) != behaviorProcessor$BehaviorSubscriptionArr2) {
            v(objError);
        }
        for (BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription : behaviorProcessor$BehaviorSubscriptionArr) {
            behaviorProcessor$BehaviorSubscription.a(this.f86897g, objError);
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f86896f.get() != null) {
            return;
        }
        Object next = NotificationLite.next(obj);
        v(next);
        for (BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription : (BehaviorProcessor$BehaviorSubscription[]) this.b.get()) {
            behaviorProcessor$BehaviorSubscription.a(this.f86897g, next);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (this.f86896f.get() != null) {
            cVar.cancel();
        } else {
            cVar.request(Long.MAX_VALUE);
        }
    }

    public final Object s() {
        Object obj = this.f86895e.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return NotificationLite.getValue(obj);
    }

    public final boolean t(Object obj) {
        if (obj == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr = (BehaviorProcessor$BehaviorSubscription[]) this.b.get();
        for (BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription : behaviorProcessor$BehaviorSubscriptionArr) {
            if (behaviorProcessor$BehaviorSubscription.get() == 0) {
                return false;
            }
        }
        Object next = NotificationLite.next(obj);
        v(next);
        for (BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription2 : behaviorProcessor$BehaviorSubscriptionArr) {
            behaviorProcessor$BehaviorSubscription2.a(this.f86897g, next);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(BehaviorProcessor$BehaviorSubscription behaviorProcessor$BehaviorSubscription) {
        BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr;
        while (true) {
            AtomicReference atomicReference = this.b;
            BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr2 = (BehaviorProcessor$BehaviorSubscription[]) atomicReference.get();
            int length = behaviorProcessor$BehaviorSubscriptionArr2.length;
            if (length == 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (behaviorProcessor$BehaviorSubscriptionArr2[i2] == behaviorProcessor$BehaviorSubscription) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length == 1) {
                behaviorProcessor$BehaviorSubscriptionArr = f86891i;
            } else {
                BehaviorProcessor$BehaviorSubscription[] behaviorProcessor$BehaviorSubscriptionArr3 = new BehaviorProcessor$BehaviorSubscription[length - 1];
                System.arraycopy(behaviorProcessor$BehaviorSubscriptionArr2, 0, behaviorProcessor$BehaviorSubscriptionArr3, 0, i2);
                System.arraycopy(behaviorProcessor$BehaviorSubscriptionArr2, i2 + 1, behaviorProcessor$BehaviorSubscriptionArr3, i2, (length - i2) - 1);
                behaviorProcessor$BehaviorSubscriptionArr = behaviorProcessor$BehaviorSubscriptionArr3;
            }
            while (!atomicReference.compareAndSet(behaviorProcessor$BehaviorSubscriptionArr2, behaviorProcessor$BehaviorSubscriptionArr)) {
                if (atomicReference.get() != behaviorProcessor$BehaviorSubscriptionArr2) {
                }
            }
            return;
        }
    }

    public final void v(Object obj) {
        Lock lock = this.f86894d;
        lock.lock();
        this.f86897g++;
        this.f86895e.lazySet(obj);
        lock.unlock();
    }
}
