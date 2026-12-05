package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 {
    public static final String a(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final m b(kotlin.coroutines.d dVar) {
        m mVar;
        m mVar2;
        if (!(dVar instanceof kotlinx.coroutines.internal.e)) {
            return new m(1, dVar);
        }
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) dVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.f88104h;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(eVar);
            mVar = null;
            com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.internal.f.b;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(eVar, lVar);
                mVar2 = null;
                break;
            }
            if (obj instanceof m) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(eVar, obj, lVar)) {
                        mVar2 = (m) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(eVar) == obj);
            } else if (obj != lVar && !(obj instanceof Throwable)) {
                com.google.gson.internal.c.j(obj, "Inconsistent state ");
                return null;
            }
        }
        if (mVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = m.f88157g;
            Object obj2 = atomicReferenceFieldUpdater2.get(mVar2);
            if (!(obj2 instanceof u) || ((u) obj2).f88282d == null) {
                m.f88156f.set(mVar2, 536870911);
                atomicReferenceFieldUpdater2.set(mVar2, b.f87716a);
                mVar = mVar2;
            } else {
                mVar2.p();
            }
            if (mVar != null) {
                return mVar;
            }
        }
        return new m(2, dVar);
    }

    public static final void c(Throwable th, CoroutineContext coroutineContext) {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).f87695a;
        }
        try {
            b0 b0Var = (b0) coroutineContext.get(a0.f87708a);
            if (b0Var != null) {
                b0Var.I(th, coroutineContext);
            } else {
                coil3.network.g.D(th, coroutineContext);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                kotlin.e.a(runtimeException, th);
                th = runtimeException;
            }
            coil3.network.g.D(th, coroutineContext);
        }
    }

    public static final void d(m mVar, kotlin.coroutines.d dVar, boolean z) {
        Object objH;
        Object obj = m.f88157g.get(mVar);
        Throwable thG = mVar.g(obj);
        if (thG != null) {
            kotlin.k kVar = Result.b;
            objH = new Result.Failure(thG);
        } else {
            kotlin.k kVar2 = Result.b;
            objH = mVar.h(obj);
        }
        if (!z) {
            dVar.resumeWith(objH);
            return;
        }
        dVar.getClass();
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) dVar;
        kotlin.coroutines.d dVar2 = eVar.f88106e;
        Object obj2 = eVar.f88108g;
        CoroutineContext context = dVar2.getContext();
        Object objC = kotlinx.coroutines.internal.u.c(context, obj2);
        c2 c2VarC = objC != kotlinx.coroutines.internal.u.f88136a ? x.c(dVar2, context, objC) : null;
        try {
            dVar2.resumeWith(objH);
        } finally {
            if (c2VarC == null || c2VarC.l0()) {
                kotlinx.coroutines.internal.u.a(context, objC);
            }
        }
    }

    public static final Object e(a2 a2Var, Function2 function2) {
        n.s(a2Var, new r0(n.q(a2Var.f88131d.getContext()).G(a2Var.f87710e, a2Var, a2Var.f87707c), 0));
        return in.swiggy.android.feature.logout.a.k0(a2Var, false, a2Var, function2);
    }

    public static final String f(kotlin.coroutines.d dVar) {
        Object failure;
        if (dVar instanceof kotlinx.coroutines.internal.e) {
            return ((kotlinx.coroutines.internal.e) dVar).toString();
        }
        try {
            kotlin.k kVar = Result.b;
            failure = dVar + '@' + a(dVar);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = dVar.getClass().getName() + '@' + a(dVar);
        }
        return (String) failure;
    }

    public static final Object g(long j2, Function2 function2, ContinuationImpl continuationImpl) {
        if (j2 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately", null);
        }
        Object objE = e(new a2(j2, continuationImpl), function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(long j2, Function2 function2, kotlin.coroutines.d dVar) {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        if (dVar instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) dVar;
            int i2 = timeoutKt$withTimeoutOrNull$1.f87706c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.f87706c = i2 - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(dVar);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(dVar);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = timeoutKt$withTimeoutOrNull$1.f87706c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (j2 > 0) {
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                try {
                    timeoutKt$withTimeoutOrNull$1.f87705a = ref$ObjectRef2;
                    timeoutKt$withTimeoutOrNull$1.f87706c = 1;
                    a2 a2Var = new a2(j2, timeoutKt$withTimeoutOrNull$1);
                    ref$ObjectRef2.f87429a = a2Var;
                    Object objE = e(a2Var, function2);
                    return objE == coroutineSingletons ? coroutineSingletons : objE;
                } catch (TimeoutCancellationException e2) {
                    e = e2;
                    ref$ObjectRef = ref$ObjectRef2;
                }
            }
            return null;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ref$ObjectRef = timeoutKt$withTimeoutOrNull$1.f87705a;
        try {
            kotlin.l.b(obj);
            return obj;
        } catch (TimeoutCancellationException e3) {
            e = e3;
        }
        if (e.f87704a != ref$ObjectRef.f87429a) {
            throw e;
        }
        return null;
    }
}
