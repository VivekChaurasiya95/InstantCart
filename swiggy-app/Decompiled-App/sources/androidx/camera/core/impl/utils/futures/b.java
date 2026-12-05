package androidx.camera.core.impl.utils.futures;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f1577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedBlockingQueue f1578d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CountDownLatch f1579e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.common.util.concurrent.j f1580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile com.google.common.util.concurrent.j f1581g;

    public b(a aVar, com.google.common.util.concurrent.j jVar) {
        this.f1577c = aVar;
        jVar.getClass();
        this.f1580f = jVar;
    }

    public static Object b(LinkedBlockingQueue linkedBlockingQueue) {
        Object objTake;
        boolean z = false;
        while (true) {
            try {
                objTake = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return objTake;
    }

    @Override // androidx.camera.core.impl.utils.futures.d, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2 = false;
        if (!this.f1582a.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.f1578d.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        com.google.common.util.concurrent.j jVar = this.f1580f;
        if (jVar != null) {
            jVar.cancel(z);
        }
        com.google.common.util.concurrent.j jVar2 = this.f1581g;
        if (jVar2 != null) {
            jVar2.cancel(z);
        }
        return true;
    }

    @Override // androidx.camera.core.impl.utils.futures.d, java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!this.f1582a.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j2 = timeUnit2.convert(j2, timeUnit);
                timeUnit = timeUnit2;
            }
            com.google.common.util.concurrent.j jVar = this.f1580f;
            if (jVar != null) {
                long jNanoTime = System.nanoTime();
                jVar.get(j2, timeUnit);
                j2 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.f1579e.await(j2, timeUnit)) {
                throw new TimeoutException();
            }
            j2 -= Math.max(0L, System.nanoTime() - jNanoTime2);
            com.google.common.util.concurrent.j jVar2 = this.f1581g;
            if (jVar2 != null) {
                jVar2.get(j2, timeUnit);
            }
        }
        return this.f1582a.get(j2, timeUnit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.camera.core.impl.utils.futures.b, androidx.camera.core.impl.utils.futures.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.camera.core.impl.utils.futures.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.camera.core.impl.utils.futures.d] */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.camera.core.impl.utils.futures.b] */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.camera.core.impl.utils.futures.d] */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.camera.core.impl.utils.futures.d] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r5;
        boolean z = false;
        try {
            try {
                com.google.common.util.concurrent.j jVarApply = this.f1577c.apply(k.b(this.f1580f));
                this.f1581g = jVarApply;
                if (this.f1582a.isCancelled()) {
                    jVarApply.cancel(((Boolean) b(this.f1578d)).booleanValue());
                    this.f1581g = null;
                } else {
                    jVarApply.addListener(new j(this, jVarApply, z, 1), in.swiggy.android.dodineoutwidgets.di.a.m());
                }
            } catch (Exception e2) {
                androidx.concurrent.futures.j jVar = this.b;
                r5 = this;
                if (jVar != null) {
                    jVar.d(e2);
                    r5 = this;
                }
            } catch (Error e3) {
                androidx.concurrent.futures.j jVar2 = this.b;
                r5 = this;
                if (jVar2 != null) {
                    jVar2.d(e3);
                    r5 = this;
                }
            } catch (UndeclaredThrowableException e4) {
                Throwable cause = e4.getCause();
                androidx.concurrent.futures.j jVar3 = this.b;
                r5 = this;
                if (jVar3 != null) {
                    jVar3.d(cause);
                    r5 = this;
                }
            } finally {
                this.f1577c = null;
                this.f1580f = null;
                this.f1579e.countDown();
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e5) {
            Throwable cause2 = e5.getCause();
            androidx.concurrent.futures.j jVar4 = this.b;
            if (jVar4 != null) {
                jVar4.d(cause2);
            }
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.d, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        if (!this.f1582a.isDone()) {
            com.google.common.util.concurrent.j jVar = this.f1580f;
            if (jVar != null) {
                jVar.get();
            }
            this.f1579e.await();
            com.google.common.util.concurrent.j jVar2 = this.f1581g;
            if (jVar2 != null) {
                jVar2.get();
            }
        }
        return this.f1582a.get();
    }
}
