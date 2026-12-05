package com.bumptech.glide.load.engine.executor;

import android.os.SystemClock;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g extends ThreadPoolExecutor implements AutoCloseable {
    public static int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f15230c = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.network.connectionclass.e f15231a;

    public g() {
        if (b == 0) {
            b = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i2 = b;
        if (i2 == 0) {
            b = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        int i3 = b;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        f fVar = new f();
        fVar.f15229a = 1;
        super(i2, i3, 0L, TimeUnit.MILLISECONDS, linkedBlockingQueue, fVar);
        com.facebook.network.connectionclass.e eVar = com.facebook.network.connectionclass.d.f16368a;
        eVar.getClass();
        this.f15231a = eVar;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        int i2;
        super.afterExecute(runnable, th);
        String name = Thread.currentThread().getName();
        name.getClass();
        int i3 = Integer.parseInt((String) StringsKt__StringsKt.split$default(name, new String[]{"swiggy-network-thread-"}, false, 0, 6, null).get(1));
        com.facebook.network.connectionclass.e eVar = this.f15231a;
        if (eVar.b.get() == 0 || (i2 = b) == 0 || i3 % i2 != 1 || eVar.b.decrementAndGet() != 0) {
            return;
        }
        eVar.f16371c.removeMessages(1);
        eVar.a();
        com.facebook.network.connectionclass.e.f16369e = -1L;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        String name = thread != null ? thread.getName() : null;
        if (name != null) {
            int i2 = Integer.parseInt((String) StringsKt__StringsKt.split$default(name, new String[]{"swiggy-network-thread-"}, false, 0, 6, null).get(1));
            int i3 = b;
            if (i3 == 0 || i2 % i3 != 1) {
                return;
            }
            com.facebook.network.connectionclass.e eVar = this.f15231a;
            if (eVar.b.getAndIncrement() == 0) {
                eVar.f16371c.sendEmptyMessage(1);
                eVar.f16372d = SystemClock.elapsedRealtime();
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }
}
