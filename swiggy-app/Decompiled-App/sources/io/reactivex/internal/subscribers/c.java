package io.reactivex.internal.subscribers;

import com.facebook.appevents.j;
import io.reactivex.f;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends CountDownLatch implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f86862a;
    public Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.reactivestreams.c f86863c;

    @Override // org.reactivestreams.b
    public final void onComplete() {
        countDown();
    }

    @Override // org.reactivestreams.b
    public final void onError(Throwable th) {
        if (this.f86862a == null) {
            this.b = th;
        } else {
            j.G(th);
        }
        countDown();
    }

    @Override // org.reactivestreams.b
    public final void onNext(Object obj) {
        if (this.f86862a == null) {
            this.f86862a = obj;
            this.f86863c.cancel();
            countDown();
        }
    }

    @Override // org.reactivestreams.b
    public final void onSubscribe(org.reactivestreams.c cVar) {
        if (SubscriptionHelper.validate(this.f86863c, cVar)) {
            this.f86863c = cVar;
            cVar.request(Long.MAX_VALUE);
        }
    }
}
