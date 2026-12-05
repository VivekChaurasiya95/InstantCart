package io.reactivex.internal.schedulers;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends io.reactivex.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final RxThreadFactory f86828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RxThreadFactory f86829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f86830e = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f86831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f86832g;
    public final AtomicReference b;

    static {
        l lVar = new l(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        f86831f = lVar;
        lVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax, false);
        f86828c = rxThreadFactory;
        f86829d = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax, false);
        j jVar = new j(0L, null, rxThreadFactory);
        f86832g = jVar;
        jVar.f86820c.dispose();
        ScheduledFuture scheduledFuture = jVar.f86822e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = jVar.f86821d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public m() {
        j jVar = f86832g;
        AtomicReference atomicReference = new AtomicReference(jVar);
        this.b = atomicReference;
        j jVar2 = new j(f86830e, TimeUnit.SECONDS, f86828c);
        while (!atomicReference.compareAndSet(jVar, jVar2)) {
            if (atomicReference.get() != jVar) {
                jVar2.f86820c.dispose();
                ScheduledFuture scheduledFuture = jVar2.f86822e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = jVar2.f86821d;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    return;
                }
                return;
            }
        }
    }

    @Override // io.reactivex.s
    public final io.reactivex.r a() {
        return new k((j) this.b.get());
    }
}
