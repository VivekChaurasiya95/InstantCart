package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends z0 {
    public static final e b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f88226a;

    static {
        int i2 = j.f88231c;
        int i3 = j.f88232d;
        long j2 = j.f88233e;
        String str = j.f88230a;
        e eVar = new e();
        eVar.f88226a = new c(j2, str, i2, i3);
        b = eVar;
    }

    @Override // kotlinx.coroutines.z0
    public final Executor U() {
        return this.f88226a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        c.e(this.f88226a, runnable, 6);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        c.e(this.f88226a, runnable, 2);
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        kotlinx.coroutines.internal.f.a(i2);
        if (i2 >= j.f88231c) {
            return str != null ? new n(this, str) : this;
        }
        return super.limitedParallelism(i2, str);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return "Dispatchers.Default";
    }
}
