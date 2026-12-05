package io.reactivex.internal.subscriptions;

import io.reactivex.internal.fuseable.d;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.b;

/* JADX INFO: loaded from: classes3.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements d {
    private static final long serialVersionUID = -3830916580126663321L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f86865a;
    public final b b;

    public ScalarSubscription(Object obj, b bVar) {
        this.b = bVar;
        this.f86865a = obj;
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        lazySet(2);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final void clear() {
        lazySet(1);
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean isEmpty() {
        return get() != 0;
    }

    @Override // io.reactivex.internal.fuseable.g
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.g
    public final Object poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.f86865a;
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        if (SubscriptionHelper.validate(j2) && compareAndSet(0, 1)) {
            Object obj = this.f86865a;
            b bVar = this.b;
            bVar.onNext(obj);
            if (get() != 2) {
                bVar.onComplete();
            }
        }
    }

    @Override // io.reactivex.internal.fuseable.c
    public final int requestFusion(int i2) {
        return 1;
    }
}
