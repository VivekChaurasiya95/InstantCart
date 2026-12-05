package io.reactivex.internal.schedulers;

import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f86835a;
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference f86836c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f86837d = new ConcurrentHashMap();

    static {
        int i2;
        Properties properties = System.getProperties();
        boolean z = properties.containsKey("rx2.purge-enabled") ? Boolean.parseBoolean(properties.getProperty("rx2.purge-enabled")) : true;
        if (z && properties.containsKey("rx2.purge-period-seconds")) {
            try {
                i2 = Integer.parseInt(properties.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException unused) {
                i2 = 1;
            }
        } else {
            i2 = 1;
        }
        f86835a = z;
        b = i2;
        if (!z) {
            return;
        }
        while (true) {
            AtomicReference atomicReference = f86836c;
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) atomicReference.get();
            if (scheduledExecutorService != null) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
            do {
                if (atomicReference.compareAndSet(scheduledExecutorService, scheduledExecutorServiceNewScheduledThreadPool)) {
                    io.reactivex.internal.functions.b bVar = new io.reactivex.internal.functions.b(1);
                    long j2 = b;
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(bVar, j2, j2, TimeUnit.SECONDS);
                    return;
                }
            } while (atomicReference.get() == scheduledExecutorService);
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
    }
}
