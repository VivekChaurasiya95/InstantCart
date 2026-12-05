package kotlinx.coroutines;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 extends z0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f87709a;

    public a1(Executor executor) {
        Method method;
        this.f87709a = executor;
        Method method2 = kotlinx.coroutines.internal.a.f88100a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = kotlinx.coroutines.internal.a.f88100a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // kotlinx.coroutines.k0
    public final q0 G(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        Executor executor = this.f87709a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j2, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                n.g(coroutineContext, f.a("The task was rejected", e2));
            }
        }
        return scheduledFutureSchedule != null ? new p0(scheduledFutureSchedule) : g0.f88088h.G(j2, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.k0
    public final void P(long j2, m mVar) {
        Executor executor = this.f87709a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            in.swiggy.android.commonsui.utils.itemanimators.c cVar = new in.swiggy.android.commonsui.utils.itemanimators.c(this, mVar, false, 9);
            CoroutineContext coroutineContext = mVar.f88160e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(cVar, j2, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                n.g(coroutineContext, f.a("The task was rejected", e2));
            }
        }
        if (scheduledFutureSchedule != null) {
            mVar.w(new i(scheduledFutureSchedule));
        } else {
            g0.f88088h.P(j2, mVar);
        }
    }

    @Override // kotlinx.coroutines.z0
    public final Executor U() {
        return this.f87709a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f87709a;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            this.f87709a.execute(runnable);
        } catch (RejectedExecutionException e2) {
            n.g(coroutineContext, f.a("The task was rejected", e2));
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d.f88225a.dispatch(coroutineContext, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a1) && ((a1) obj).f87709a == this.f87709a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f87709a);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return this.f87709a.toString();
    }
}
