package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends z implements k0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88110g = AtomicIntegerFieldUpdater.newUpdater(g.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f88111a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f88113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f88114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f88115f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public g(z zVar, int i2, String str) {
        k0 k0Var = zVar instanceof k0 ? (k0) zVar : null;
        this.f88111a = k0Var == null ? h0.f88095a : k0Var;
        this.b = zVar;
        this.f88112c = i2;
        this.f88113d = str;
        this.f88114e = new j();
        this.f88115f = new Object();
    }

    @Override // kotlinx.coroutines.k0
    public final q0 G(long j2, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f88111a.G(j2, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.k0
    public final void P(long j2, kotlinx.coroutines.m mVar) {
        this.f88111a.P(j2, mVar);
    }

    public final Runnable U() {
        while (true) {
            Runnable runnable = (Runnable) this.f88114e.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f88115f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f88110g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f88114e.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean V() {
        synchronized (this.f88115f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f88110g;
            if (atomicIntegerFieldUpdater.get(this) >= this.f88112c) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableU;
        this.f88114e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f88110g;
        if (atomicIntegerFieldUpdater.get(this) >= this.f88112c || !V() || (runnableU = U()) == null) {
            return;
        }
        try {
            f.e(this.b, this, new androidx.emoji.text.h(15, this, runnableU));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.z
    public final void dispatchYield(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableU;
        this.f88114e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f88110g;
        if (atomicIntegerFieldUpdater.get(this) >= this.f88112c || !V() || (runnableU = U()) == null) {
            return;
        }
        try {
            this.b.dispatchYield(this, new androidx.emoji.text.h(15, this, runnableU));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        f.a(i2);
        if (i2 >= this.f88112c) {
            return str != null ? new n(this, str) : this;
        }
        return super.limitedParallelism(i2, str);
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        String str = this.f88113d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(".limitedParallelism(");
        return defpackage.w.o(sb, this.f88112c, ')');
    }
}
