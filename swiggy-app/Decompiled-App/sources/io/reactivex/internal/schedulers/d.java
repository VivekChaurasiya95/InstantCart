package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends io.reactivex.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f86803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final RxThreadFactory f86804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f86805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f86806f;
    public final AtomicReference b;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f86805e = iAvailableProcessors;
        c cVar = new c(new RxThreadFactory("RxComputationShutdown"));
        f86806f = cVar;
        cVar.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f86804d = rxThreadFactory;
        b bVar = new b(0, rxThreadFactory);
        f86803c = bVar;
        for (c cVar2 : bVar.b) {
            cVar2.dispose();
        }
    }

    public d() {
        b bVar = f86803c;
        AtomicReference atomicReference = new AtomicReference(bVar);
        this.b = atomicReference;
        b bVar2 = new b(f86805e, f86804d);
        while (!atomicReference.compareAndSet(bVar, bVar2)) {
            if (atomicReference.get() != bVar) {
                for (c cVar : bVar2.b) {
                    cVar.dispose();
                }
                return;
            }
        }
    }

    @Override // io.reactivex.s
    public final io.reactivex.r a() {
        return new a(((b) this.b.get()).a());
    }

    @Override // io.reactivex.s
    public final io.reactivex.disposables.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        c cVarA = ((b) this.b.get()).a();
        cVarA.getClass();
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnable);
        ScheduledExecutorService scheduledExecutorService = cVarA.f86834a;
        try {
            scheduledDirectTask.a(j2 <= 0 ? scheduledExecutorService.submit(scheduledDirectTask) : scheduledExecutorService.schedule(scheduledDirectTask, j2, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e2) {
            com.facebook.appevents.j.G(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.s
    public final io.reactivex.disposables.b d(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        c cVarA = ((b) this.b.get()).a();
        ScheduledExecutorService scheduledExecutorService = cVarA.f86834a;
        if (j3 <= 0) {
            i iVar = new i(runnable, scheduledExecutorService);
            try {
                iVar.a(j2 <= 0 ? scheduledExecutorService.submit(iVar) : scheduledExecutorService.schedule(iVar, j2, timeUnit));
                return iVar;
            } catch (RejectedExecutionException e2) {
                com.facebook.appevents.j.G(e2);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnable);
        try {
            scheduledDirectPeriodicTask.a(cVarA.f86834a.scheduleAtFixedRate(scheduledDirectPeriodicTask, j2, j3, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e3) {
            com.facebook.appevents.j.G(e3);
            return EmptyDisposable.INSTANCE;
        }
    }
}
