package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends io.reactivex.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PriorityBlockingQueue f86845a = new PriorityBlockingQueue();
    public final AtomicInteger b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f86846c = new AtomicInteger();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f86847d;

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b a(Runnable runnable) {
        return d(System.currentTimeMillis(), runnable);
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j2) + System.currentTimeMillis();
        return d(millis, new com.android.volley.f(runnable, this, millis));
    }

    public final io.reactivex.disposables.b d(long j2, Runnable runnable) {
        if (this.f86847d) {
            return EmptyDisposable.INSTANCE;
        }
        s sVar = new s(runnable, Long.valueOf(j2), this.f86846c.incrementAndGet());
        this.f86845a.add(sVar);
        if (this.b.getAndIncrement() != 0) {
            return io.reactivex.disposables.c.c(new in.swiggy.android.imshoppinglist.shoppingListV2.popup.f(this, sVar, false, 5));
        }
        int iAddAndGet = 1;
        while (true) {
            boolean z = this.f86847d;
            PriorityBlockingQueue priorityBlockingQueue = this.f86845a;
            if (z) {
                priorityBlockingQueue.clear();
                return EmptyDisposable.INSTANCE;
            }
            s sVar2 = (s) priorityBlockingQueue.poll();
            if (sVar2 == null) {
                iAddAndGet = this.b.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return EmptyDisposable.INSTANCE;
                }
            } else if (!sVar2.f86844d) {
                sVar2.f86842a.run();
            }
        }
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.f86847d = true;
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.f86847d;
    }
}
