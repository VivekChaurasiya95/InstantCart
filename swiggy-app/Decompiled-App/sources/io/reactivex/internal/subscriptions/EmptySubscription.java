package io.reactivex.internal.subscriptions;

import io.reactivex.internal.fuseable.d;
import org.reactivestreams.b;

/* JADX INFO: loaded from: classes8.dex */
public enum EmptySubscription implements d {
    INSTANCE;

    public static void complete(b bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, b bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onError(th);
    }

    @Override // org.reactivestreams.c
    public void cancel() {
    }

    @Override // io.reactivex.internal.fuseable.g
    public void clear() {
    }

    @Override // io.reactivex.internal.fuseable.g
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.g
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.g
    public Object poll() {
        return null;
    }

    @Override // org.reactivestreams.c
    public void request(long j2) {
        SubscriptionHelper.validate(j2);
    }

    @Override // io.reactivex.internal.fuseable.c
    public int requestFusion(int i2) {
        return i2 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
