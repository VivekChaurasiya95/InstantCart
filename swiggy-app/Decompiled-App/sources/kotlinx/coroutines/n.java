package kotlinx.coroutines;

import androidx.compose.foundation.text.h2;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88163a = new com.google.android.play.core.appupdate.internal.l("RESUME_TOKEN", 2);
    public static final com.google.android.play.core.appupdate.internal.l b = new com.google.android.play.core.appupdate.internal.l("REMOVED_TASK", 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88164c = new com.google.android.play.core.appupdate.internal.l("CLOSED_EMPTY", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88165d = new com.google.android.play.core.appupdate.internal.l("COMPLETING_ALREADY", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88166e = new com.google.android.play.core.appupdate.internal.l("COMPLETING_WAITING_CHILDREN", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88167f = new com.google.android.play.core.appupdate.internal.l("COMPLETING_RETRY", 2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88168g = new com.google.android.play.core.appupdate.internal.l("TOO_LATE_TO_CANCEL", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88169h = new com.google.android.play.core.appupdate.internal.l("SEALED", 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s0 f88170i = new s0(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final s0 f88171j = new s0(true);

    public static final Object A(Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        v1 v1Var = new v1(continuationImpl.getContext(), continuationImpl);
        Object objK0 = in.swiggy.android.feature.logout.a.k0(v1Var, true, v1Var, function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objK0;
    }

    public static final long B(long j2) {
        kotlin.time.e eVar = kotlin.time.f.b;
        boolean z = j2 > 0;
        if (z) {
            return kotlin.time.f.e(kotlin.time.f.j(j2, com.google.android.play.core.appupdate.b.K0(999999L, DurationUnit.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        androidx.work.impl.model.p.j();
        return 0L;
    }

    public static final Object C(Object obj) {
        d1 d1Var;
        e1 e1Var = obj instanceof e1 ? (e1) obj : null;
        return (e1Var == null || (d1Var = e1Var.f87773a) == null) ? obj : d1Var;
    }

    public static final Object D(CoroutineContext coroutineContext, Function2 function2, kotlin.coroutines.d dVar) throws Throwable {
        Object objC;
        CoroutineContext context = dVar.getContext();
        CoroutineContext coroutineContextPlus = !((Boolean) coroutineContext.fold(Boolean.FALSE, new h2(7))).booleanValue() ? context.plus(coroutineContext) : x.a(context, coroutineContext, false);
        n(coroutineContextPlus);
        if (coroutineContextPlus == context) {
            kotlinx.coroutines.internal.q qVar = new kotlinx.coroutines.internal.q(dVar, coroutineContextPlus);
            objC = in.swiggy.android.feature.logout.a.k0(qVar, true, qVar, function2);
        } else {
            kotlin.coroutines.e eVar = kotlin.coroutines.f.i1;
            if (Intrinsics.e(coroutineContextPlus.get(eVar), context.get(eVar))) {
                c2 c2Var = new c2(dVar, coroutineContextPlus);
                CoroutineContext coroutineContext2 = c2Var.f87707c;
                Object objC2 = kotlinx.coroutines.internal.u.c(coroutineContext2, null);
                try {
                    Object objK0 = in.swiggy.android.feature.logout.a.k0(c2Var, true, c2Var, function2);
                    kotlinx.coroutines.internal.u.a(coroutineContext2, objC2);
                    objC = objK0;
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.u.a(coroutineContext2, objC2);
                    throw th;
                }
            } else {
                l0 l0Var = new l0(dVar, coroutineContextPlus);
                com.bumptech.glide.e.U(function2, l0Var, l0Var);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = l0.f88152e;
                do {
                    int i2 = atomicIntegerFieldUpdater.get(l0Var);
                    if (i2 != 0) {
                        if (i2 != 2) {
                            defpackage.e.f("Already suspended");
                            return null;
                        }
                        objC = C(m1.f88162a.get(l0Var));
                        if (objC instanceof v) {
                            throw ((v) objC).f88286a;
                        }
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(l0Var, 0, 1));
                objC = CoroutineSingletons.COROUTINE_SUSPENDED;
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objC;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object E(ContinuationImpl continuationImpl) {
        Object obj;
        CoroutineContext context = continuationImpl.getContext();
        n(context);
        kotlin.coroutines.d dVarC = kotlin.coroutines.intrinsics.a.c(continuationImpl);
        kotlinx.coroutines.internal.e eVar = dVarC instanceof kotlinx.coroutines.internal.e ? (kotlinx.coroutines.internal.e) dVarC : null;
        if (eVar == null) {
            obj = Unit.f87273a;
        } else {
            z zVar = eVar.f88105d;
            if (kotlinx.coroutines.internal.f.f(zVar, context)) {
                eVar.f88107f = Unit.f87273a;
                eVar.f88161c = 1;
                zVar.dispatchYield(context, eVar);
            } else {
                f2 f2Var = new f2(f2.b);
                CoroutineContext coroutineContextPlus = context.plus(f2Var);
                Unit unit = Unit.f87273a;
                eVar.f88107f = unit;
                eVar.f88161c = 1;
                zVar.dispatchYield(coroutineContextPlus, eVar);
                if (f2Var.f87776a) {
                    t0 t0VarA = y1.a();
                    kotlin.collections.r rVar = t0VarA.f88278c;
                    if (rVar != null ? rVar.isEmpty() : true) {
                        obj = Unit.f87273a;
                    } else {
                        if (t0VarA.f88277a >= 4294967296L) {
                            eVar.f88107f = unit;
                            eVar.f88161c = 1;
                            t0VarA.V(eVar);
                            obj = CoroutineSingletons.COROUTINE_SUSPENDED;
                        } else {
                            t0VarA.W(true);
                            try {
                                eVar.run();
                                do {
                                } while (t0VarA.b0());
                            } catch (Throwable th) {
                                try {
                                    eVar.i(th);
                                } catch (Throwable th2) {
                                    t0VarA.U(true);
                                    throw th2;
                                }
                            }
                            t0VarA.U(true);
                            obj = Unit.f87273a;
                        }
                    }
                }
            }
            obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        return obj == CoroutineSingletons.COROUTINE_SUSPENDED ? obj : Unit.f87273a;
    }

    public static final androidx.concurrent.futures.q a(CoroutineContext coroutineContext) {
        if (coroutineContext.get(a0.b) == null) {
            coroutineContext = coroutineContext.plus(b());
        }
        return new androidx.concurrent.futures.q(coroutineContext);
    }

    public static h1 b() {
        return new h1(null);
    }

    public static final androidx.concurrent.futures.q c() {
        w1 w1VarD = d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return new androidx.concurrent.futures.q(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a));
    }

    public static w1 d() {
        return new w1(null);
    }

    public static j0 e(d0 d0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        if ((i2 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineContext coroutineContextB = x.b(d0Var, coroutineContext);
        j0 n1Var = coroutineStart.isLazy() ? new n1(coroutineContextB, function2) : new j0(coroutineContextB, true, true);
        coroutineStart.invoke(function2, n1Var, n1Var);
        return n1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons f(ContinuationImpl continuationImpl) {
        DelayKt$awaitCancellation$1 delayKt$awaitCancellation$1;
        if (continuationImpl instanceof DelayKt$awaitCancellation$1) {
            delayKt$awaitCancellation$1 = (DelayKt$awaitCancellation$1) continuationImpl;
            int i2 = delayKt$awaitCancellation$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                delayKt$awaitCancellation$1.b = i2 - Integer.MIN_VALUE;
            } else {
                delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
            }
        } else {
            delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(continuationImpl);
        }
        Object obj = delayKt$awaitCancellation$1.f87694a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = delayKt$awaitCancellation$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj);
            delayKt$awaitCancellation$1.b = 1;
            m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(delayKt$awaitCancellation$1));
            mVar.t();
            if (mVar.s() == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }

    public static final void g(CoroutineContext coroutineContext, CancellationException cancellationException) {
        g1 g1Var = (g1) coroutineContext.get(a0.b);
        if (g1Var != null) {
            g1Var.e(cancellationException);
        }
    }

    public static final void h(d0 d0Var, CancellationException cancellationException) {
        g1 g1Var = (g1) d0Var.getCoroutineContext().get(a0.b);
        if (g1Var != null) {
            g1Var.e(cancellationException);
        } else {
            com.google.gson.internal.c.j(d0Var, "Scope cannot be cancelled because it does not have a job: ");
        }
    }

    public static final Object i(g1 g1Var, kotlin.coroutines.d dVar) {
        g1Var.e(null);
        Object objM = g1Var.M(dVar);
        return objM == CoroutineSingletons.COROUTINE_SUSPENDED ? objM : Unit.f87273a;
    }

    public static void j(CoroutineContext coroutineContext) {
        Sequence sequenceD;
        g1 g1Var = (g1) coroutineContext.get(a0.b);
        if (g1Var == null || (sequenceD = g1Var.d()) == null) {
            return;
        }
        Iterator it = sequenceD.iterator();
        while (it.hasNext()) {
            ((g1) it.next()).e(null);
        }
    }

    public static final Object k(Function2 function2, kotlin.coroutines.d dVar) throws Throwable {
        kotlinx.coroutines.internal.q qVar = new kotlinx.coroutines.internal.q(dVar, dVar.getContext());
        Object objK0 = in.swiggy.android.feature.logout.a.k0(qVar, true, qVar, function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objK0;
    }

    public static final Object l(long j2, kotlin.coroutines.d dVar) {
        if (j2 <= 0) {
            return Unit.f87273a;
        }
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        if (j2 < Long.MAX_VALUE) {
            q(mVar.f88160e).P(j2, mVar);
        }
        Object objS = mVar.s();
        return objS == CoroutineSingletons.COROUTINE_SUSPENDED ? objS : Unit.f87273a;
    }

    public static final Object m(long j2, ContinuationImpl continuationImpl) {
        Object objL = l(B(j2), continuationImpl);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
    }

    public static final void n(CoroutineContext coroutineContext) {
        g1 g1Var = (g1) coroutineContext.get(a0.b);
        if (g1Var != null && !g1Var.a()) {
            throw g1Var.q();
        }
    }

    public static final void o(d0 d0Var) {
        n(d0Var.getCoroutineContext());
    }

    public static final z p(Executor executor) {
        z zVar;
        n0 n0Var = executor instanceof n0 ? (n0) executor : null;
        return (n0Var == null || (zVar = n0Var.f88172a) == null) ? new a1(executor) : zVar;
    }

    public static final k0 q(CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(kotlin.coroutines.f.i1);
        k0 k0Var = element instanceof k0 ? (k0) element : null;
        return k0Var == null ? h0.f88095a : k0Var;
    }

    public static final g1 r(CoroutineContext coroutineContext) {
        g1 g1Var = (g1) coroutineContext.get(a0.b);
        if (g1Var != null) {
            return g1Var;
        }
        com.google.gson.internal.c.j(coroutineContext, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static q0 s(g1 g1Var, i1 i1Var) {
        if (g1Var instanceof m1) {
            return ((m1) g1Var).T(true, i1Var);
        }
        return g1Var.Q(new JobKt__JobKt$invokeOnCompletion$1(i1Var), i1Var.j(), true);
    }

    public static final boolean t(CoroutineContext coroutineContext) {
        g1 g1Var = (g1) coroutineContext.get(a0.b);
        if (g1Var != null) {
            return g1Var.a();
        }
        return true;
    }

    public static final boolean u(d0 d0Var) {
        g1 g1Var = (g1) d0Var.getCoroutineContext().get(a0.b);
        if (g1Var != null) {
            return g1Var.a();
        }
        return true;
    }

    public static final u1 v(d0 d0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        CoroutineContext coroutineContextB = x.b(d0Var, coroutineContext);
        u1 o1Var = coroutineStart.isLazy() ? new o1(coroutineContextB, function2) : new u1(coroutineContextB, true, true);
        coroutineStart.invoke(function2, o1Var, o1Var);
        return o1Var;
    }

    public static /* synthetic */ u1 w(d0 d0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        if ((i2 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return v(d0Var, coroutineContext, coroutineStart, function2);
    }

    public static final Object x(Object obj) {
        if (obj instanceof v) {
            kotlin.k kVar = Result.b;
            return kotlin.l.a(((v) obj).f88286a);
        }
        kotlin.k kVar2 = Result.b;
        return obj;
    }

    public static Object y(Function2 function2) {
        return z(EmptyCoroutineContext.f87364a, function2);
    }

    public static final Object z(CoroutineContext coroutineContext, Function2 function2) throws Throwable {
        t0 t0VarA;
        CoroutineContext coroutineContextA;
        long jX;
        kotlin.coroutines.h hVar = kotlin.coroutines.f.i1;
        if (((kotlin.coroutines.f) coroutineContext.get(hVar)) == null) {
            t0VarA = y1.a();
            coroutineContextA = x.a(EmptyCoroutineContext.f87364a, coroutineContext.plus(t0VarA), true);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            if (coroutineContextA != eVar && coroutineContextA.get(hVar) == null) {
                coroutineContextA = coroutineContextA.plus(eVar);
            }
        } else {
            t0VarA = (t0) y1.f88293a.get();
            coroutineContextA = x.a(EmptyCoroutineContext.f87364a, coroutineContext, true);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            if (coroutineContextA != eVar2 && coroutineContextA.get(hVar) == null) {
                coroutineContextA = coroutineContextA.plus(eVar2);
            }
        }
        g gVar = new g(coroutineContextA, Thread.currentThread(), t0VarA);
        CoroutineStart.DEFAULT.invoke(function2, gVar, gVar);
        t0 t0Var = gVar.f88087e;
        if (t0Var != null) {
            int i2 = t0.f88276d;
            t0Var.W(false);
        }
        while (true) {
            if (t0Var != null) {
                try {
                    jX = t0Var.X();
                } catch (Throwable th) {
                    if (t0Var != null) {
                        int i3 = t0.f88276d;
                        t0Var.U(false);
                    }
                    throw th;
                }
            } else {
                jX = Long.MAX_VALUE;
            }
            if (gVar.U()) {
                break;
            }
            LockSupport.parkNanos(gVar, jX);
            if (Thread.interrupted()) {
                gVar.x(new InterruptedException());
            }
        }
        if (t0Var != null) {
            int i4 = t0.f88276d;
            t0Var.U(false);
        }
        Object objC = C(m1.f88162a.get(gVar));
        v vVar = objC instanceof v ? (v) objC : null;
        if (vVar == null) {
            return objC;
        }
        throw vVar.f88286a;
    }
}
