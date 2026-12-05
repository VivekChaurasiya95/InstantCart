package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import androidx.concurrent.futures.m;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements RunnableScheduledFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f1556a = new AtomicReference(null);
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Callable f1557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f1558d;

    public c(Handler handler, long j2, Callable callable) {
        this.b = j2;
        this.f1557c = callable;
        this.f1558d = v.p(new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(2, this, handler, callable));
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f1558d.cancel(z);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f1558d.b.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f1558d.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f1558d.b.isDone();
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public final boolean isPeriodic() {
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.f1556a.getAndSet(null);
        if (jVar != null) {
            try {
                jVar.b(this.f1557c.call());
            } catch (Exception e2) {
                jVar.d(e2);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return this.f1558d.b.get(j2, timeUnit);
    }
}
