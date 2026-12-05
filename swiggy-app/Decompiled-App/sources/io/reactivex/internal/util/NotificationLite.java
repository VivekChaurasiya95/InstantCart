package io.reactivex.internal.util;

import io.reactivex.internal.functions.d;
import io.reactivex.n;
import java.io.Serializable;
import org.reactivestreams.c;

/* JADX INFO: loaded from: classes3.dex */
public enum NotificationLite {
    COMPLETE;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class DisposableNotification implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.reactivex.disposables.b f86873a;

        public DisposableNotification(io.reactivex.disposables.b bVar) {
            this.f86873a = bVar;
        }

        public final String toString() {
            return "NotificationLite.Disposable[" + this.f86873a + "]";
        }
    }

    public static final class ErrorNotification implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f86874a;

        public ErrorNotification(Throwable th) {
            this.f86874a = th;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return d.a(this.f86874a, ((ErrorNotification) obj).f86874a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f86874a.hashCode();
        }

        public final String toString() {
            return "NotificationLite.Error[" + this.f86874a + "]";
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class SubscriptionNotification implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f86875a;

        public SubscriptionNotification(c cVar) {
            this.f86875a = cVar;
        }

        public final String toString() {
            return "NotificationLite.Subscription[" + this.f86875a + "]";
        }
    }

    public static <T> boolean accept(Object obj, org.reactivestreams.b bVar) {
        if (obj == COMPLETE) {
            bVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            bVar.onError(((ErrorNotification) obj).f86874a);
            return true;
        }
        bVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, org.reactivestreams.b bVar) {
        if (obj == COMPLETE) {
            bVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            bVar.onError(((ErrorNotification) obj).f86874a);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            bVar.onSubscribe(((SubscriptionNotification) obj).f86875a);
            return false;
        }
        bVar.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(io.reactivex.disposables.b bVar) {
        return new DisposableNotification(bVar);
    }

    public static Object error(Throwable th) {
        return new ErrorNotification(th);
    }

    public static io.reactivex.disposables.b getDisposable(Object obj) {
        return ((DisposableNotification) obj).f86873a;
    }

    public static Throwable getError(Object obj) {
        return ((ErrorNotification) obj).f86874a;
    }

    public static c getSubscription(Object obj) {
        return ((SubscriptionNotification) obj).f86875a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof DisposableNotification;
    }

    public static boolean isError(Object obj) {
        return obj instanceof ErrorNotification;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof SubscriptionNotification;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(c cVar) {
        return new SubscriptionNotification(cVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, n nVar) {
        if (obj == COMPLETE) {
            nVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            nVar.onError(((ErrorNotification) obj).f86874a);
            return true;
        }
        nVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, n nVar) {
        if (obj == COMPLETE) {
            nVar.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            nVar.onError(((ErrorNotification) obj).f86874a);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            nVar.onSubscribe(((DisposableNotification) obj).f86873a);
            return false;
        }
        nVar.onNext(obj);
        return false;
    }
}
