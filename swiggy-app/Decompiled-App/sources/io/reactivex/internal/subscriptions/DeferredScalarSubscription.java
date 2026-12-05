package io.reactivex.internal.subscriptions;

import org.reactivestreams.b;

/* JADX INFO: loaded from: classes3.dex */
public class DeferredScalarSubscription<T> extends BasicIntQueueSubscription<T> {
    private static final long serialVersionUID = -2151279923272604993L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f86864a;
    public Object b;

    public DeferredScalarSubscription(b bVar) {
        this.f86864a = bVar;
    }

    public final void a(Object obj) {
        int i2 = get();
        do {
            b bVar = this.f86864a;
            if (i2 == 8) {
                this.b = obj;
                lazySet(16);
                bVar.onNext(obj);
                if (get() != 4) {
                    bVar.onComplete();
                    return;
                }
                return;
            }
            if ((i2 & (-3)) != 0) {
                return;
            }
            if (i2 == 2) {
                lazySet(3);
                bVar.onNext(obj);
                if (get() != 4) {
                    bVar.onComplete();
                    return;
                }
                return;
            }
            this.b = obj;
            if (compareAndSet(0, 1)) {
                return;
            } else {
                i2 = get();
            }
        } while (i2 != 4);
        this.b = null;
    }

    public void cancel() {
        set(4);
        this.b = null;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(Object obj) {
        a(obj);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        Object obj;
        if (SubscriptionHelper.validate(j2)) {
            do {
                int i2 = get();
                if ((i2 & (-2)) != 0) {
                    return;
                }
                if (i2 == 1) {
                    if (!compareAndSet(1, 3) || (obj = this.b) == null) {
                        return;
                    }
                    this.b = null;
                    b bVar = this.f86864a;
                    bVar.onNext(obj);
                    if (get() != 4) {
                        bVar.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        lazySet(8);
        return 2;
    }
}
