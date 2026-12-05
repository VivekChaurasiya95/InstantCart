package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes3.dex */
public final class ScheduledRunnable extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, io.reactivex.disposables.b {
    public static final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f86793c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f86794d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f86795e = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86796a;

    public ScheduledRunnable(Runnable runnable, io.reactivex.internal.disposables.a aVar) {
        super(3);
        this.f86796a = runnable;
        lazySet(0, aVar);
    }

    public final void a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f86795e) {
                return;
            }
            if (obj == f86793c) {
                future.cancel(false);
                return;
            } else if (obj == f86794d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f86795e;
            if (obj6 == obj || obj6 == (obj4 = f86793c) || obj6 == (obj5 = f86794d)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 == null) {
                    break;
                }
                ((Future) obj6).cancel(z);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((io.reactivex.internal.disposables.a) obj2).c(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        Object obj = get(0);
        return obj == b || obj == f86795e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2 = f86794d;
        Object obj3 = f86793c;
        Object obj4 = b;
        Object obj5 = f86795e;
        lazySet(2, Thread.currentThread());
        try {
            this.f86796a.run();
        } catch (Throwable th) {
            try {
                com.facebook.appevents.j.G(th);
            } finally {
                lazySet(2, null);
                Object obj6 = get(0);
                if (obj6 != obj4 && compareAndSet(0, obj6, obj5) && obj6 != null) {
                    ((io.reactivex.internal.disposables.a) obj6).c(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj3 || obj == obj2) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj5));
            }
        }
        lazySet(2, null);
        Object obj7 = get(0);
        if (obj7 != obj4 && compareAndSet(0, obj7, obj5) && obj7 != null) {
            ((io.reactivex.internal.disposables.a) obj7).c(this);
        }
        while (r2 != obj3 && r2 != obj2 && !compareAndSet(1, get(1), obj5)) {
        }
    }
}
