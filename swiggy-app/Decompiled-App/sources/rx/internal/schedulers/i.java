package rx.internal.schedulers;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements l {
    public static final RxThreadFactory b = new RxThreadFactory("RxScheduledExecutorPool-");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService[] f91034c = new ScheduledExecutorService[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f91035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f91036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f91037f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f91038a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f91035d = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f91036e = new i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i() {
        ScheduledExecutorService[] scheduledExecutorServiceArr = f91034c;
        this.f91038a = new AtomicReference(scheduledExecutorServiceArr);
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        iAvailableProcessors = iAvailableProcessors > 4 ? iAvailableProcessors / 2 : iAvailableProcessors;
        iAvailableProcessors = iAvailableProcessors > 8 ? 8 : iAvailableProcessors;
        ScheduledExecutorService[] scheduledExecutorServiceArr2 = new ScheduledExecutorService[iAvailableProcessors];
        int i2 = 0;
        for (int i3 = 0; i3 < iAvailableProcessors; i3++) {
            scheduledExecutorServiceArr2[i3] = Executors.newScheduledThreadPool(1, b);
        }
        AtomicReference atomicReference = this.f91038a;
        while (!atomicReference.compareAndSet(scheduledExecutorServiceArr, scheduledExecutorServiceArr2)) {
            if (atomicReference.get() != scheduledExecutorServiceArr) {
                while (i2 < iAvailableProcessors) {
                    scheduledExecutorServiceArr2[i2].shutdownNow();
                    i2++;
                }
                return;
            }
        }
        while (i2 < iAvailableProcessors) {
            ScheduledExecutorService scheduledExecutorService = scheduledExecutorServiceArr2[i2];
            if (!j.h(scheduledExecutorService) && (scheduledExecutorService instanceof ScheduledThreadPoolExecutor)) {
                j.f((ScheduledThreadPoolExecutor) scheduledExecutorService);
            }
            i2++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rx.internal.schedulers.l
    public final void shutdown() {
        while (true) {
            AtomicReference atomicReference = this.f91038a;
            ScheduledExecutorService[] scheduledExecutorServiceArr = (ScheduledExecutorService[]) atomicReference.get();
            ScheduledExecutorService[] scheduledExecutorServiceArr2 = f91034c;
            if (scheduledExecutorServiceArr == scheduledExecutorServiceArr2) {
                return;
            }
            do {
                if (atomicReference.compareAndSet(scheduledExecutorServiceArr, scheduledExecutorServiceArr2)) {
                    for (ScheduledExecutorService scheduledExecutorService : scheduledExecutorServiceArr) {
                        j.f91041f.remove(scheduledExecutorService);
                        scheduledExecutorService.shutdownNow();
                    }
                    return;
                }
            } while (atomicReference.get() == scheduledExecutorServiceArr);
        }
    }
}
