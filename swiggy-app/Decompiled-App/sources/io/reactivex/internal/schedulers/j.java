package io.reactivex.internal.schedulers;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86819a;
    public final ConcurrentLinkedQueue b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.disposables.a f86820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f86821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledFuture f86822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ThreadFactory f86823f;

    public j(long j2, TimeUnit timeUnit, ThreadFactory threadFactory) {
        j jVar;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j2) : 0L;
        this.f86819a = nanos;
        this.b = new ConcurrentLinkedQueue();
        this.f86820c = new io.reactivex.disposables.a();
        this.f86823f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, m.f86829d);
            jVar = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(jVar, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            jVar = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        jVar.f86821d = scheduledExecutorServiceNewScheduledThreadPool;
        jVar.f86822e = scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<l> concurrentLinkedQueue = this.b;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (l lVar : concurrentLinkedQueue) {
            if (lVar.f86827c > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(lVar)) {
                this.f86820c.a(lVar);
            }
        }
    }
}
