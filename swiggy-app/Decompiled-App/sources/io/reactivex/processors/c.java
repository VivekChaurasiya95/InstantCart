package io.reactivex.processors;

import com.facebook.appevents.j;
import io.reactivex.f;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final PublishProcessor$PublishSubscription[] f86898d = new PublishProcessor$PublishSubscription[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final PublishProcessor$PublishSubscription[] f86899e = new PublishProcessor$PublishSubscription[0];
    public final AtomicReference b = new AtomicReference(f86899e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Throwable f86900c;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.d
    public final void o(f fVar) {
        PublishProcessor$PublishSubscription publishProcessor$PublishSubscription = new PublishProcessor$PublishSubscription(fVar, this);
        fVar.onSubscribe(publishProcessor$PublishSubscription);
        while (true) {
            AtomicReference atomicReference = this.b;
            PublishProcessor$PublishSubscription[] publishProcessor$PublishSubscriptionArr = (PublishProcessor$PublishSubscription[]) atomicReference.get();
            if (publishProcessor$PublishSubscriptionArr == f86898d) {
                Throwable th = this.f86900c;
                if (th != null) {
                    fVar.onError(th);
                    return;
                } else {
                    fVar.onComplete();
                    return;
                }
            }
            int length = publishProcessor$PublishSubscriptionArr.length;
            PublishProcessor$PublishSubscription[] publishProcessor$PublishSubscriptionArr2 = new PublishProcessor$PublishSubscription[length + 1];
            System.arraycopy(publishProcessor$PublishSubscriptionArr, 0, publishProcessor$PublishSubscriptionArr2, 0, length);
            publishProcessor$PublishSubscriptionArr2[length] = publishProcessor$PublishSubscription;
            do {
                if (atomicReference.compareAndSet(publishProcessor$PublishSubscriptionArr, publishProcessor$PublishSubscriptionArr2)) {
                    if (publishProcessor$PublishSubscription.get() == Long.MIN_VALUE) {
                        u(publishProcessor$PublishSubscription);
                        return;
                    }
                    return;
                }
            } while (atomicReference.get() == publishProcessor$PublishSubscriptionArr);
        }
    }

    @Override // org.reactivestreams.b
    public final void onComplete() {
        AtomicReference atomicReference = this.b;
        Object obj = atomicReference.get();
        Object obj2 = f86898d;
        if (obj == obj2) {
            return;
        }
        PublishProcessor$PublishSubscription[] publishProcessor$PublishSubscriptionArr = (PublishProcessor$PublishSubscription[]) atomicReference.getAndSet(obj2);
        for (PublishProcessor$PublishSubscription publishProcessor$PublishSubscription : publishProcessor$PublishSubscriptionArr) {
            if (publishProcessor$PublishSubscription.get() != Long.MIN_VALUE) {
                publishProcessor$PublishSubscription.f86888a.onComplete();
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        io.reactivex.internal.functions.d.b(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AtomicReference atomicReference = this.b;
        Object obj = atomicReference.get();
        Object obj2 = f86898d;
        if (obj == obj2) {
            j.G(th);
            return;
        }
        this.f86900c = th;
        for (PublishProcessor$PublishSubscription publishProcessor$PublishSubscription : (PublishProcessor$PublishSubscription[]) atomicReference.getAndSet(obj2)) {
            if (publishProcessor$PublishSubscription.get() != Long.MIN_VALUE) {
                publishProcessor$PublishSubscription.f86888a.onError(th);
            } else {
                j.G(th);
            }
        }
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        io.reactivex.internal.functions.d.b(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishProcessor$PublishSubscription publishProcessor$PublishSubscription : (PublishProcessor$PublishSubscription[]) this.b.get()) {
            publishProcessor$PublishSubscription.a(obj);
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (this.b.get() == f86898d) {
            cVar.cancel();
        } else {
            cVar.request(Long.MAX_VALUE);
        }
    }

    public final boolean s() {
        return ((PublishProcessor$PublishSubscription[]) this.b.get()).length != 0;
    }

    public final boolean t(Object obj) {
        if (obj == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        PublishProcessor$PublishSubscription[] publishProcessor$PublishSubscriptionArr = (PublishProcessor$PublishSubscription[]) this.b.get();
        for (PublishProcessor$PublishSubscription publishProcessor$PublishSubscription : publishProcessor$PublishSubscriptionArr) {
            if (publishProcessor$PublishSubscription.get() == 0) {
                return false;
            }
        }
        for (PublishProcessor$PublishSubscription publishProcessor$PublishSubscription2 : publishProcessor$PublishSubscriptionArr) {
            publishProcessor$PublishSubscription2.a(obj);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(PublishProcessor$PublishSubscription publishProcessor$PublishSubscription) {
        PublishProcessor$PublishSubscription[] publishProcessor$PublishSubscriptionArr;
        while (true) {
            AtomicReference atomicReference = this.b;
            PublishProcessor$PublishSubscription[] publishProcessor$PublishSubscriptionArr2 = (PublishProcessor$PublishSubscription[]) atomicReference.get();
            if (publishProcessor$PublishSubscriptionArr2 == f86898d || publishProcessor$PublishSubscriptionArr2 == (publishProcessor$PublishSubscriptionArr = f86899e)) {
                return;
            }
            int length = publishProcessor$PublishSubscriptionArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                } else if (publishProcessor$PublishSubscriptionArr2[i2] == publishProcessor$PublishSubscription) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (length != 1) {
                publishProcessor$PublishSubscriptionArr = new PublishProcessor$PublishSubscription[length - 1];
                System.arraycopy(publishProcessor$PublishSubscriptionArr2, 0, publishProcessor$PublishSubscriptionArr, 0, i2);
                System.arraycopy(publishProcessor$PublishSubscriptionArr2, i2 + 1, publishProcessor$PublishSubscriptionArr, i2, (length - i2) - 1);
            }
            while (!atomicReference.compareAndSet(publishProcessor$PublishSubscriptionArr2, publishProcessor$PublishSubscriptionArr)) {
                if (atomicReference.get() != publishProcessor$PublishSubscriptionArr2) {
                }
            }
            return;
        }
    }
}
