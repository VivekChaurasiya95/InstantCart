package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.y1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.play.core.appupdate.internal.l f88109a = new com.google.android.play.core.appupdate.internal.l("UNDEFINED", 2);
    public static final com.google.android.play.core.appupdate.internal.l b = new com.google.android.play.core.appupdate.internal.l("REUSABLE_CLAIMED", 2);

    public static final void a(int i2) {
        if (i2 >= 1) {
            return;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "Expected positive parallelism level, but got "));
    }

    public static final r b(Object obj) {
        if (obj != b.f88101a) {
            return (r) obj;
        }
        defpackage.e.f("Does not contain segment");
        return null;
    }

    public static final boolean c(Object obj) {
        return obj == b.f88101a;
    }

    public static final void d(Object obj, kotlin.coroutines.d dVar) {
        if (!(dVar instanceof e)) {
            dVar.resumeWith(obj);
            return;
        }
        e eVar = (e) dVar;
        z zVar = eVar.f88105d;
        kotlin.coroutines.d dVar2 = eVar.f88106e;
        Throwable thA = Result.a(obj);
        Object vVar = thA == null ? obj : new kotlinx.coroutines.v(thA, false);
        if (f(zVar, dVar2.getContext())) {
            eVar.f88107f = vVar;
            eVar.f88161c = 1;
            e(zVar, dVar2.getContext(), eVar);
            return;
        }
        t0 t0VarA = y1.a();
        if (t0VarA.f88277a >= 4294967296L) {
            eVar.f88107f = vVar;
            eVar.f88161c = 1;
            t0VarA.V(eVar);
            return;
        }
        t0VarA.W(true);
        try {
            g1 g1Var = (g1) dVar2.getContext().get(a0.b);
            if (g1Var == null || g1Var.a()) {
                Object obj2 = eVar.f88108g;
                CoroutineContext context = dVar2.getContext();
                Object objC = u.c(context, obj2);
                c2 c2VarC = objC != u.f88136a ? kotlinx.coroutines.x.c(dVar2, context, objC) : null;
                try {
                    dVar2.resumeWith(obj);
                    if (c2VarC == null || c2VarC.l0()) {
                        u.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (c2VarC == null || c2VarC.l0()) {
                        u.a(context, objC);
                    }
                    throw th;
                }
            } else {
                eVar.resumeWith(kotlin.l.a(g1Var.q()));
            }
            while (t0VarA.b0()) {
            }
        } catch (Throwable th2) {
            try {
                eVar.i(th2);
            } finally {
                t0VarA.U(true);
            }
        }
    }

    public static final void e(z zVar, CoroutineContext coroutineContext, Runnable runnable) {
        try {
            zVar.dispatch(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, zVar, coroutineContext);
        }
    }

    public static final boolean f(z zVar, CoroutineContext coroutineContext) throws DispatchException {
        try {
            return zVar.isDispatchNeeded(coroutineContext);
        } catch (Throwable th) {
            throw new DispatchException(th, zVar, coroutineContext);
        }
    }
}
