package coil3.compose.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13498c = AtomicIntegerFieldUpdater.newUpdater(e.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f13499a;
    public volatile /* synthetic */ int b = 1;

    public e(z zVar) {
        this.f13499a = zVar;
    }

    public final z U() {
        return f13498c.get(this) == 1 ? o0.b : this.f13499a;
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        U().dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        U().dispatchYield(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return U().isDispatchNeeded(coroutineContext);
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        return U().limitedParallelism(i2, str);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.f13499a + ")";
    }
}
