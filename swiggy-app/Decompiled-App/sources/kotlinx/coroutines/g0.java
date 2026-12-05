package kotlinx.coroutines;

import com.newrelic.agent.android.util.Constants;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends y0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g0 f88088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f88089i;

    static {
        Long l2;
        g0 g0Var = new g0();
        f88088h = g0Var;
        g0Var.W(false);
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f88089i = TimeUnit.MILLISECONDS.toNanos(l2.longValue());
    }

    @Override // kotlinx.coroutines.k0
    public final q0 G(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : Constants.Network.MAX_PAYLOAD_SIZE * j2;
        }
        if (j3 >= 4611686018427387903L) {
            return r1.f88184a;
        }
        long jNanoTime = System.nanoTime();
        v0 v0Var = new v0(j3 + jNanoTime, runnable);
        p0(jNanoTime, v0Var);
        return v0Var;
    }

    @Override // kotlinx.coroutines.y0
    public final void f0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.f0(runnable);
    }

    @Override // kotlinx.coroutines.y0
    public final Thread k0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f88088h.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // kotlinx.coroutines.y0
    public final void o0(long j2, w0 w0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void r0() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            y0.f88290e.set(this, null);
            y0.f88291f.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        y1.f88293a.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 == 2 || i2 == 3) {
                    _thread = null;
                    r0();
                    if (l0()) {
                        return;
                    }
                    k0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jX = X();
                    if (jX == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j2 == Long.MAX_VALUE) {
                            j2 = f88089i + jNanoTime;
                        }
                        long j3 = j2 - jNanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            r0();
                            if (l0()) {
                                return;
                            }
                            k0();
                            return;
                        }
                        if (jX > j3) {
                            jX = j3;
                        }
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (jX > 0) {
                        int i3 = debugStatus;
                        if (i3 == 2 || i3 == 3) {
                            _thread = null;
                            r0();
                            if (l0()) {
                                return;
                            }
                            k0();
                            return;
                        }
                        LockSupport.parkNanos(this, jX);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            r0();
            if (!l0()) {
                k0();
            }
            throw th;
        }
    }

    @Override // kotlinx.coroutines.y0, kotlinx.coroutines.t0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return "DefaultExecutor";
    }
}
