package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 extends kotlinx.coroutines.internal.q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal f87725e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public c2(kotlin.coroutines.d dVar, CoroutineContext coroutineContext) {
        d2 d2Var = d2.f87770a;
        super(dVar, coroutineContext.get(d2Var) == null ? coroutineContext.plus(d2Var) : coroutineContext);
        this.f87725e = new ThreadLocal();
        if (dVar.getContext().get(kotlin.coroutines.f.i1) instanceof z) {
            return;
        }
        Object objC = kotlinx.coroutines.internal.u.c(coroutineContext, null);
        kotlinx.coroutines.internal.u.a(coroutineContext, objC);
        n0(coroutineContext, objC);
    }

    @Override // kotlinx.coroutines.internal.q
    public final void k0() {
        m0();
    }

    public final boolean l0() {
        boolean z = this.threadLocalIsSet && this.f87725e.get() == null;
        this.f87725e.remove();
        return !z;
    }

    public final void m0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f87725e.get();
            if (pair != null) {
                kotlinx.coroutines.internal.u.a((CoroutineContext) pair.f87263a, pair.b);
            }
            this.f87725e.remove();
        }
    }

    public final void n0(CoroutineContext coroutineContext, Object obj) {
        this.threadLocalIsSet = true;
        this.f87725e.set(new Pair(coroutineContext, obj));
    }

    @Override // kotlinx.coroutines.internal.q, kotlinx.coroutines.m1
    public final void t(Object obj) {
        m0();
        Object objX = n.x(obj);
        kotlin.coroutines.d dVar = this.f88131d;
        CoroutineContext context = dVar.getContext();
        Object objC = kotlinx.coroutines.internal.u.c(context, null);
        c2 c2VarC = objC != kotlinx.coroutines.internal.u.f88136a ? x.c(dVar, context, objC) : null;
        try {
            dVar.resumeWith(objX);
        } finally {
            if (c2VarC == null || c2VarC.l0()) {
                kotlinx.coroutines.internal.u.a(context, objC);
            }
        }
    }
}
