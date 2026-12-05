package io.reactivex.internal.subscriptions;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.f;
import com.facebook.appevents.j;
import in.swiggy.android.widget.deal.and.offer.compose.kit.b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.d;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.c;

/* JADX INFO: loaded from: classes3.dex */
public enum SubscriptionHelper implements c {
    CANCELLED;

    public static boolean cancel(AtomicReference<c> atomicReference) {
        c andSet;
        c cVar = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (cVar == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<c> atomicReference, AtomicLong atomicLong, long j2) {
        c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.request(j2);
            return;
        }
        if (validate(j2)) {
            f.d(atomicLong, j2);
            c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<c> atomicReference, AtomicLong atomicLong, c cVar) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        cVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<c> atomicReference, c cVar) {
        c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == CANCELLED) {
                if (cVar == null) {
                    return false;
                }
                cVar.cancel();
                return false;
            }
        } while (!b.i(atomicReference, cVar2, cVar));
        return true;
    }

    public static void reportMoreProduced(long j2) {
        j.G(new ProtocolViolationException(l.k(j2, "More produced than requested: ")));
    }

    public static void reportSubscriptionSet() {
        j.G(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<c> atomicReference, c cVar) {
        c cVar2;
        do {
            cVar2 = atomicReference.get();
            if (cVar2 == CANCELLED) {
                if (cVar == null) {
                    return false;
                }
                cVar.cancel();
                return false;
            }
        } while (!b.i(atomicReference, cVar2, cVar));
        if (cVar2 == null) {
            return true;
        }
        cVar2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<c> atomicReference, c cVar) {
        d.b(cVar, "s is null");
        while (!atomicReference.compareAndSet(null, cVar)) {
            if (atomicReference.get() != null) {
                cVar.cancel();
                if (atomicReference.get() == CANCELLED) {
                    return false;
                }
                reportSubscriptionSet();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(c cVar, c cVar2) {
        if (cVar2 == null) {
            j.G(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // org.reactivestreams.c
    public void request(long j2) {
    }

    public static boolean validate(long j2) {
        if (j2 > 0) {
            return true;
        }
        j.G(new IllegalArgumentException(l.k(j2, "n > 0 required but it was ")));
        return false;
    }

    @Override // org.reactivestreams.c
    public void cancel() {
    }

    public static boolean setOnce(AtomicReference<c> atomicReference, c cVar, long j2) {
        if (!setOnce(atomicReference, cVar)) {
            return false;
        }
        cVar.request(j2);
        return true;
    }
}
