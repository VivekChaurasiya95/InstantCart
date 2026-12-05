package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Thread f88086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f88087e;

    public g(CoroutineContext coroutineContext, Thread thread, t0 t0Var) {
        super(coroutineContext, true, true);
        this.f88086d = thread;
        this.f88087e = t0Var;
    }

    @Override // kotlinx.coroutines.m1
    public final void p(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f88086d;
        if (Intrinsics.e(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
