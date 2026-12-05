package androidx.work;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends kotlinx.coroutines.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f12386a = new f();
    public static final kotlinx.coroutines.scheduling.e b = o0.f88175a;

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        coroutineContext.getClass();
        runnable.getClass();
        b.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        b.getClass();
        return !false;
    }
}
