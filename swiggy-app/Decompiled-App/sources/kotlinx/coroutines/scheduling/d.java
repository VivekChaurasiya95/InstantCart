package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends z0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f88225a = new d();
    public static final z b;

    static {
        k kVar = k.f88235a;
        int i2 = t.f88135a;
        if (64 >= i2) {
            i2 = 64;
        }
        b = z.limitedParallelism$default(kVar, kotlinx.coroutines.internal.b.d(i2, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // kotlinx.coroutines.z0
    public final Executor U() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        b.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        b.dispatchYield(coroutineContext, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        dispatch(EmptyCoroutineContext.f87364a, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        return k.f88235a.limitedParallelism(i2, str);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return "Dispatchers.IO";
    }
}
