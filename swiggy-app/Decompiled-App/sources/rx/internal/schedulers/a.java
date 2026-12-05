package rx.internal.schedulers;

import androidx.camera.core.n;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadFactory f91015a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentLinkedQueue f91016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rx.internal.util.f f91017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f91018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledFuture f91019f;

    public a(RxThreadFactory rxThreadFactory, long j2, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        this.f91015a = rxThreadFactory;
        long nanos = timeUnit != null ? timeUnit.toNanos(j2) : 0L;
        this.b = nanos;
        this.f91016c = new ConcurrentLinkedQueue();
        this.f91017d = new rx.internal.util.f(1);
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new n(rxThreadFactory));
            j.h(scheduledExecutorServiceNewScheduledThreadPool);
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new com.google.android.material.snackbar.g(this, 20), nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        this.f91018e = scheduledExecutorServiceNewScheduledThreadPool;
        this.f91019f = scheduledFutureScheduleWithFixedDelay;
    }

    public final void a() {
        rx.internal.util.f fVar = this.f91017d;
        try {
            ScheduledFuture scheduledFuture = this.f91019f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f91018e;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        } finally {
            fVar.b();
        }
    }
}
