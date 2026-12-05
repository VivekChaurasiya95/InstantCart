package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f88172a;

    public n0(z zVar) {
        this.f88172a = zVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
        z zVar = this.f88172a;
        if (kotlinx.coroutines.internal.f.f(zVar, emptyCoroutineContext)) {
            kotlinx.coroutines.internal.f.e(zVar, emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f88172a.toString();
    }
}
