package io.reactivex.processors;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.f;
import com.facebook.appevents.j;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
final class PublishProcessor$PublishSubscription<T> extends AtomicLong implements org.reactivestreams.c {
    private static final long serialVersionUID = 3562861878281475070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.reactivestreams.b f86888a;
    public final c b;

    public PublishProcessor$PublishSubscription(org.reactivestreams.b bVar, c cVar) {
        this.f86888a = bVar;
        this.b = cVar;
    }

    public final void a(Object obj) {
        long j2;
        long j3;
        long j4 = get();
        if (j4 == Long.MIN_VALUE) {
            return;
        }
        org.reactivestreams.b bVar = this.f86888a;
        if (j4 == 0) {
            cancel();
            bVar.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
            return;
        }
        bVar.onNext(obj);
        do {
            j2 = get();
            if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
                return;
            }
            j3 = j2 - 1;
            if (j3 < 0) {
                j.G(new IllegalStateException(l.k(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!compareAndSet(j2, j3));
    }

    @Override // org.reactivestreams.c
    public final void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.b.u(this);
        }
    }

    @Override // org.reactivestreams.c
    public final void request(long j2) {
        long j3;
        if (SubscriptionHelper.validate(j2)) {
            do {
                j3 = get();
                if (j3 == Long.MIN_VALUE || j3 == Long.MAX_VALUE) {
                    return;
                }
            } while (!compareAndSet(j3, f.e(j3, j2)));
        }
    }
}
