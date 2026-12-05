package kotlinx.coroutines.scheduling;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f88235a = new k();

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        e.b.f88226a.d(runnable, true, false);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        e.b.f88226a.d(runnable, true, true);
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        kotlinx.coroutines.internal.f.a(i2);
        if (i2 >= j.f88232d) {
            return str != null ? new n(this, str) : this;
        }
        return super.limitedParallelism(i2, str);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return "Dispatchers.IO";
    }
}
