package rx.internal.schedulers;

import androidx.emoji2.text.m;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.util.RxThreadFactory;

/* JADX INFO: loaded from: classes8.dex */
public class j extends rx.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f91039d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile Object f91043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f91044i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f91045a;
    public final rx.plugins.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f91046c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ConcurrentHashMap f91041f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReference f91042g = new AtomicReference();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f91040e = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", 1000).intValue();

    static {
        boolean z = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int i2 = rx.internal.util.b.f91060a;
        f91039d = !z && (i2 == 0 || i2 >= 21);
        f91044i = new Object();
    }

    public j(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (!h(scheduledExecutorServiceNewScheduledThreadPool) && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            f((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.b = rx.plugins.c.f91072d.d();
        this.f91045a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    public static Method e(ScheduledExecutorService scheduledExecutorService) {
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    public static void f(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        loop0: while (true) {
            AtomicReference atomicReference = f91042g;
            if (((ScheduledExecutorService) atomicReference.get()) != null) {
                break;
            }
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge-"));
            do {
                if (atomicReference.compareAndSet(null, scheduledExecutorServiceNewScheduledThreadPool)) {
                    m mVar = new m(6);
                    long j2 = f91040e;
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(mVar, j2, j2, TimeUnit.MILLISECONDS);
                    break loop0;
                }
            } while (atomicReference.get() == null);
            scheduledExecutorServiceNewScheduledThreadPool.shutdownNow();
        }
        f91041f.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static boolean h(ScheduledExecutorService scheduledExecutorService) {
        Method methodE;
        if (f91039d) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = f91043h;
                Object obj2 = f91044i;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodE = e(scheduledExecutorService);
                    if (methodE != null) {
                        obj2 = methodE;
                    }
                    f91043h = obj2;
                } else {
                    methodE = (Method) obj;
                }
            } else {
                methodE = e(scheduledExecutorService);
            }
            if (methodE != null) {
                try {
                    methodE.invoke(scheduledExecutorService, Boolean.TRUE);
                    return true;
                } catch (Exception unused) {
                    rx.plugins.c.f91072d.a().getClass();
                }
            }
        }
        return false;
    }

    @Override // rx.k
    public final boolean a() {
        return this.f91046c;
    }

    @Override // rx.k
    public final void b() {
        this.f91046c = true;
        this.f91045a.shutdownNow();
        f91041f.remove(this.f91045a);
    }

    @Override // rx.h
    public final rx.k c(rx.functions.a aVar) {
        return d(aVar, 0L, null);
    }

    @Override // rx.h
    public final rx.k d(rx.functions.a aVar, long j2, TimeUnit timeUnit) {
        return this.f91046c ? rx.subscriptions.e.f91083a : g(aVar, j2, timeUnit);
    }

    public final ScheduledAction g(rx.functions.a aVar, long j2, TimeUnit timeUnit) {
        this.b.getClass();
        ScheduledAction scheduledAction = new ScheduledAction(aVar);
        ScheduledExecutorService scheduledExecutorService = this.f91045a;
        scheduledAction.f91012a.c(new k(scheduledAction, j2 <= 0 ? scheduledExecutorService.submit(scheduledAction) : scheduledExecutorService.schedule(scheduledAction, j2, timeUnit)));
        return scheduledAction;
    }
}
