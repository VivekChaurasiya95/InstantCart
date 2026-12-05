package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class m extends m0 implements l, kotlin.coroutines.jvm.internal.b, e2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f88156f = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88157g = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88158h = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.coroutines.d f88159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CoroutineContext f88160e;

    public m(int i2, kotlin.coroutines.d dVar) {
        super(i2);
        this.f88159d = dVar;
        this.f88160e = dVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f87716a;
    }

    public static void A(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object F(s1 s1Var, Object obj, int i2, kotlin.jvm.functions.c cVar) {
        if (obj instanceof v) {
            return obj;
        }
        if (i2 != 1 && i2 != 2) {
            return obj;
        }
        if (cVar != null || (s1Var instanceof k)) {
            return new u(obj, s1Var instanceof k ? (k) s1Var : null, cVar, (Throwable) null, 16);
        }
        return obj;
    }

    public String B() {
        return "CancellableContinuation";
    }

    public final void C() {
        kotlin.coroutines.d dVar = this.f88159d;
        Throwable th = null;
        kotlinx.coroutines.internal.e eVar = dVar instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) dVar : null;
        if (eVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f88104h;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(eVar);
                com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.internal.f.b;
                if (obj != lVar) {
                    if (!(obj instanceof Throwable)) {
                        com.google.gson.internal.c.j(obj, "Inconsistent state ");
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(eVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(eVar) != obj) {
                            com.google.gson.internal.c.t("Failed requirement.");
                            return;
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(eVar, lVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(eVar) == lVar);
            }
            if (th == null) {
                return;
            }
            p();
            b(th);
        }
    }

    public final void D(Object obj, int i2, kotlin.jvm.functions.c cVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88157g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof s1)) {
                if (obj2 instanceof o) {
                    o oVar = (o) obj2;
                    if (o.f88174c.compareAndSet(oVar, 0, 1)) {
                        if (cVar != null) {
                            l(cVar, oVar.f88286a, obj);
                            return;
                        }
                        return;
                    }
                }
                com.google.gson.internal.c.j(obj, "Already resumed, but proposed with update ");
                return;
            }
            Object objF = F((s1) obj2, obj, i2, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objF)) {
                    if (!z()) {
                        p();
                    }
                    q(i2);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void E(z zVar, Unit unit) {
        kotlin.coroutines.d dVar = this.f88159d;
        kotlinx.coroutines.internal.e eVar = dVar instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) dVar : null;
        D(unit, (eVar != null ? eVar.f88105d : null) == zVar ? 4 : this.f88161c, null);
    }

    public final com.google.android.play.core.appupdate.internal.l G(Object obj, kotlin.jvm.functions.c cVar) {
        com.google.android.play.core.appupdate.internal.l lVar = n.f88163a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88157g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof s1)) {
                return null;
            }
            Object objF = F((s1) obj2, obj, this.f88161c, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objF)) {
                    if (!z()) {
                        p();
                    }
                    return lVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // kotlinx.coroutines.e2
    public final void a(kotlinx.coroutines.internal.r rVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f88156f;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                defpackage.e.f("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        w(rVar);
    }

    @Override // kotlinx.coroutines.l
    public final boolean b(Throwable th) {
        Throwable cancellationException;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88157g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof s1)) {
                return false;
            }
            boolean z = (obj instanceof k) || (obj instanceof kotlinx.coroutines.internal.r);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            o oVar = new o(cancellationException, z);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                    s1 s1Var = (s1) obj;
                    if (s1Var instanceof k) {
                        k((k) obj, th);
                    } else if (s1Var instanceof kotlinx.coroutines.internal.r) {
                        n((kotlinx.coroutines.internal.r) obj, th);
                    }
                    if (!z()) {
                        p();
                    }
                    q(this.f88161c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // kotlinx.coroutines.l
    public final com.google.android.play.core.appupdate.internal.l c(Object obj, kotlin.jvm.functions.c cVar) {
        return G(obj, cVar);
    }

    @Override // kotlinx.coroutines.m0
    public final void d(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88157g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof s1) {
                defpackage.e.f("Not completed");
                return;
            }
            if (obj instanceof v) {
                return;
            }
            if (!(obj instanceof u)) {
                cancellationException2 = cancellationException;
                u uVar = new u(obj, (k) null, (kotlin.jvm.functions.c) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            u uVar2 = (u) obj;
            if (uVar2.f88283e != null) {
                defpackage.e.f("Must be called at most once");
                return;
            }
            u uVarA = u.a(uVar2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, uVarA)) {
                    k kVar = uVar2.b;
                    if (kVar != null) {
                        k(kVar, cancellationException);
                    }
                    kotlin.jvm.functions.c cVar = uVar2.f88281c;
                    if (cVar != null) {
                        l(cVar, cancellationException, uVar2.f88280a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // kotlinx.coroutines.m0
    public final kotlin.coroutines.d e() {
        return this.f88159d;
    }

    @Override // kotlinx.coroutines.l
    public final com.google.android.play.core.appupdate.internal.l f(Object obj) {
        return G(obj, null);
    }

    @Override // kotlinx.coroutines.m0
    public final Throwable g(Object obj) {
        Throwable thG = super.g(obj);
        if (thG != null) {
            return thG;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        kotlin.coroutines.d dVar = this.f88159d;
        if (dVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.f88160e;
    }

    @Override // kotlinx.coroutines.m0
    public final Object h(Object obj) {
        return obj instanceof u ? ((u) obj).f88280a : obj;
    }

    @Override // kotlinx.coroutines.m0
    public final Object j() {
        return f88157g.get(this);
    }

    public final void k(k kVar, Throwable th) {
        try {
            kVar.b(th);
        } catch (Throwable th2) {
            f0.c(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), this.f88160e);
        }
    }

    public final void l(kotlin.jvm.functions.c cVar, Throwable th, Object obj) {
        CoroutineContext coroutineContext = this.f88160e;
        try {
            cVar.invoke(th, obj, coroutineContext);
        } catch (Throwable th2) {
            f0.c(new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2), coroutineContext);
        }
    }

    @Override // kotlinx.coroutines.l
    public final void m(Object obj, kotlin.jvm.functions.c cVar) {
        D(obj, this.f88161c, cVar);
    }

    public final void n(kotlinx.coroutines.internal.r rVar, Throwable th) {
        CoroutineContext coroutineContext = this.f88160e;
        int i2 = f88156f.get(this) & 536870911;
        if (i2 == 536870911) {
            defpackage.e.f("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            rVar.h(i2, coroutineContext);
        } catch (Throwable th2) {
            f0.c(new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2), coroutineContext);
        }
    }

    @Override // kotlinx.coroutines.l
    public final void o(Object obj) {
        q(this.f88161c);
    }

    public final void p() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88158h;
        q0 q0Var = (q0) atomicReferenceFieldUpdater.get(this);
        if (q0Var == null) {
            return;
        }
        q0Var.dispose();
        atomicReferenceFieldUpdater.set(this, r1.f88184a);
    }

    public final void q(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f88156f;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    defpackage.e.f("Already resumed");
                    return;
                }
                boolean z = i2 == 4;
                kotlin.coroutines.d dVar = this.f88159d;
                if (!z && (dVar instanceof kotlinx.coroutines.internal.e)) {
                    boolean z2 = i2 == 1 || i2 == 2;
                    int i5 = this.f88161c;
                    if (z2 == (i5 == 1 || i5 == 2)) {
                        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) dVar;
                        z zVar = eVar.f88105d;
                        CoroutineContext context = eVar.f88106e.getContext();
                        if (kotlinx.coroutines.internal.f.f(zVar, context)) {
                            kotlinx.coroutines.internal.f.e(zVar, context, this);
                            return;
                        }
                        t0 t0VarA = y1.a();
                        if (t0VarA.f88277a >= 4294967296L) {
                            t0VarA.V(this);
                            return;
                        }
                        t0VarA.W(true);
                        try {
                            f0.d(this, dVar, true);
                            do {
                            } while (t0VarA.b0());
                        } catch (Throwable th) {
                            try {
                                i(th);
                            } finally {
                                t0VarA.U(true);
                            }
                        }
                        return;
                    }
                }
                f0.d(this, dVar, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public Throwable r(m1 m1Var) {
        return m1Var.q();
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            obj = new v(thA, false);
        }
        D(obj, this.f88161c, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        g1 g1Var;
        boolean z = z();
        do {
            atomicIntegerFieldUpdater = f88156f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    defpackage.e.f("Already suspended");
                    return null;
                }
                if (z) {
                    C();
                }
                Object obj = f88157g.get(this);
                if (obj instanceof v) {
                    throw ((v) obj).f88286a;
                }
                int i4 = this.f88161c;
                if ((i4 != 1 && i4 != 2) || (g1Var = (g1) this.f88160e.get(a0.b)) == null || g1Var.a()) {
                    return h(obj);
                }
                CancellationException cancellationExceptionQ = g1Var.q();
                d(cancellationExceptionQ);
                throw cancellationExceptionQ;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((q0) f88158h.get(this)) == null) {
            u();
        }
        if (z) {
            C();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public final void t() {
        q0 q0VarU = u();
        if (q0VarU != null && y()) {
            q0VarU.dispose();
            f88158h.set(this, r1.f88184a);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(B());
        sb.append('(');
        sb.append(f0.f(this.f88159d));
        sb.append("){");
        Object obj = f88157g.get(this);
        if (obj instanceof s1) {
            str = "Active";
        } else {
            str = obj instanceof o ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(f0.a(this));
        return sb.toString();
    }

    public final q0 u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g1 g1Var = (g1) this.f88160e.get(a0.b);
        if (g1Var == null) {
            return null;
        }
        q0 q0VarS = n.s(g1Var, new p(this, 0));
        do {
            atomicReferenceFieldUpdater = f88158h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, q0VarS)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return q0VarS;
    }

    public final void v(Function1 function1) {
        w(new j(function1, 0));
    }

    public final void w(s1 s1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88157g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, s1Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof k) || (obj instanceof kotlinx.coroutines.internal.r)) {
                A(s1Var, obj);
                throw null;
            }
            if (obj instanceof v) {
                v vVar = (v) obj;
                if (!v.b.compareAndSet(vVar, 0, 1)) {
                    A(s1Var, obj);
                    throw null;
                }
                if (obj instanceof o) {
                    Throwable th = vVar.f88286a;
                    if (s1Var instanceof k) {
                        k((k) s1Var, th);
                        return;
                    } else {
                        s1Var.getClass();
                        n((kotlinx.coroutines.internal.r) s1Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof u)) {
                if (s1Var instanceof kotlinx.coroutines.internal.r) {
                    return;
                }
                s1Var.getClass();
                u uVar = new u(obj, (k) s1Var, (kotlin.jvm.functions.c) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            u uVar2 = (u) obj;
            if (uVar2.b != null) {
                A(s1Var, obj);
                throw null;
            }
            if (s1Var instanceof kotlinx.coroutines.internal.r) {
                return;
            }
            s1Var.getClass();
            k kVar = (k) s1Var;
            Throwable th2 = uVar2.f88283e;
            if (th2 != null) {
                k(kVar, th2);
                return;
            }
            u uVarA = u.a(uVar2, kVar, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, uVarA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean x() {
        return f88157g.get(this) instanceof s1;
    }

    public final boolean y() {
        return !(f88157g.get(this) instanceof s1);
    }

    public final boolean z() {
        if (this.f88161c != 2) {
            return false;
        }
        kotlin.coroutines.d dVar = this.f88159d;
        dVar.getClass();
        return kotlinx.coroutines.internal.e.f88104h.get((kotlinx.coroutines.internal.e) dVar) != null;
    }
}
