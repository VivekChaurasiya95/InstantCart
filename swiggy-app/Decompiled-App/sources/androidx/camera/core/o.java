package androidx.camera.core;

import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class o implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f1729c = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1730a = new Object();
    public ThreadPoolExecutor b;

    public o() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f1729c);
        threadPoolExecutor.setRejectedExecutionHandler(new m());
        this.b = threadPoolExecutor;
    }

    public final void a(androidx.camera.camera2.internal.r rVar) {
        ThreadPoolExecutor threadPoolExecutor;
        rVar.getClass();
        synchronized (this.f1730a) {
            try {
                if (this.b.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f1729c);
                    threadPoolExecutor2.setRejectedExecutionHandler(new m());
                    this.b = threadPoolExecutor2;
                }
                threadPoolExecutor = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, new LinkedHashSet(rVar.f1187f).size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f1730a) {
            this.b.execute(runnable);
        }
    }
}
