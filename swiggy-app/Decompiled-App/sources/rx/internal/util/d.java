package rx.internal.util;

import com.google.android.material.snackbar.g;
import java.util.AbstractQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.schedulers.i;
import rx.internal.schedulers.l;
import rx.internal.util.unsafe.MpmcArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractQueue f91061a;
    public final AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f91062c;

    public d(int i2) {
        ScheduledExecutorService scheduledExecutorService;
        this.f91062c = i2;
        AtomicReference atomicReference = new AtomicReference();
        this.b = atomicReference;
        if (UnsafeAccess.isUnsafeAvailable()) {
            this.f91061a = new MpmcArrayQueue(Math.max(0, 1024));
        } else {
            this.f91061a = new ConcurrentLinkedQueue();
        }
        while (atomicReference.get() == null) {
            ScheduledExecutorService[] scheduledExecutorServiceArr = (ScheduledExecutorService[]) i.f91036e.f91038a.get();
            if (scheduledExecutorServiceArr == i.f91034c) {
                scheduledExecutorService = i.f91035d;
            } else {
                int i3 = i.f91037f + 1;
                i3 = i3 >= scheduledExecutorServiceArr.length ? 0 : i3;
                i.f91037f = i3;
                scheduledExecutorService = scheduledExecutorServiceArr[i3];
            }
            try {
                ScheduledFuture<?> scheduledFutureScheduleAtFixedRate = scheduledExecutorService.scheduleAtFixedRate(new g(this, 21), 67L, 67L, TimeUnit.SECONDS);
                while (!atomicReference.compareAndSet(null, scheduledFutureScheduleAtFixedRate)) {
                    if (atomicReference.get() != null) {
                        scheduledFutureScheduleAtFixedRate.cancel(false);
                    }
                }
                return;
            } catch (RejectedExecutionException unused) {
                c.a();
                return;
            }
        }
    }

    @Override // rx.internal.schedulers.l
    public final void shutdown() {
        Future future = (Future) this.b.getAndSet(null);
        if (future != null) {
            future.cancel(false);
        }
    }
}
