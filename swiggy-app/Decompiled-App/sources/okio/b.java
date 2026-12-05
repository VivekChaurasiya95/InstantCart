package okio;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final void a(b bVar, c cVar) {
        bVar.getClass();
        if (c.idleSentinel == null) {
            c.idleSentinel = new c();
            com.bumptech.glide.load.engine.executor.a aVar = new com.bumptech.glide.load.engine.executor.a("Okio Watchdog");
            aVar.setDaemon(true);
            aVar.start();
        }
        c.setTimeoutAt$okio$default(cVar, 0L, 1, null);
        g0 g0Var = c.queue;
        g0Var.getClass();
        int i2 = g0Var.f88833a + 1;
        g0Var.f88833a = i2;
        c[] cVarArr = g0Var.b;
        if (i2 == cVarArr.length) {
            c[] cVarArr2 = new c[i2 * 2];
            kotlin.collections.u.i(cVarArr, 0, cVarArr2, 0, 14);
            g0Var.b = cVarArr2;
        }
        g0Var.a(cVar, i2);
        if (cVar.index == 1) {
            c.condition.signal();
        }
    }

    public static c b() throws InterruptedException {
        c cVar = c.queue.b[1];
        if (cVar == null) {
            long jNanoTime = System.nanoTime();
            c.condition.await(c.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
            if (c.queue.b[1] != null || System.nanoTime() - jNanoTime < c.IDLE_TIMEOUT_NANOS) {
                return null;
            }
            return c.idleSentinel;
        }
        long jRemainingNanos$okio = cVar.remainingNanos$okio(System.nanoTime());
        if (jRemainingNanos$okio > 0) {
            c.condition.await(jRemainingNanos$okio, TimeUnit.NANOSECONDS);
            return null;
        }
        c.queue.b(cVar);
        cVar.state = 2;
        return cVar;
    }
}
