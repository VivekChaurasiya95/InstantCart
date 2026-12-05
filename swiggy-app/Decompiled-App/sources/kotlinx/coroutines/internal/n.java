package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends z implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f88128a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f88129c;

    /* JADX WARN: Multi-variable type inference failed */
    public n(z zVar, String str) {
        k0 k0Var = zVar instanceof k0 ? (k0) zVar : null;
        this.f88128a = k0Var == null ? h0.f88095a : k0Var;
        this.b = zVar;
        this.f88129c = str;
    }

    @Override // kotlinx.coroutines.k0
    public final q0 G(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f88128a.G(j2, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.k0
    public final void P(long j2, kotlinx.coroutines.m mVar) {
        this.f88128a.P(j2, mVar);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        this.b.dispatch(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        this.b.dispatchYield(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.z
    public final boolean isDispatchNeeded(CoroutineContext coroutineContext) {
        return this.b.isDispatchNeeded(coroutineContext);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return this.f88129c;
    }
}
