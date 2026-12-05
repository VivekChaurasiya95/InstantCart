package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public abstract class m0 extends kotlinx.coroutines.scheduling.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f88161c;

    public m0(int i2) {
        super(0L, false);
        this.f88161c = i2;
    }

    public abstract kotlin.coroutines.d e();

    public Throwable g(Object obj) {
        v vVar = obj instanceof v ? (v) obj : null;
        if (vVar != null) {
            return vVar.f88286a;
        }
        return null;
    }

    public Object h(Object obj) {
        return obj;
    }

    public final void i(Throwable th) {
        f0.c(new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), e().getContext());
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            kotlin.coroutines.d dVarE = e();
            dVarE.getClass();
            kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) dVarE;
            kotlin.coroutines.d dVar = eVar.f88106e;
            Object obj = eVar.f88108g;
            CoroutineContext context = dVar.getContext();
            Object objC = kotlinx.coroutines.internal.u.c(context, obj);
            g1 g1Var = null;
            c2 c2VarC = objC != kotlinx.coroutines.internal.u.f88136a ? x.c(dVar, context, objC) : null;
            try {
                CoroutineContext context2 = dVar.getContext();
                Object objJ = j();
                Throwable thG = g(objJ);
                if (thG == null) {
                    int i2 = this.f88161c;
                    boolean z = true;
                    if (i2 != 1 && i2 != 2) {
                        z = false;
                    }
                    if (z) {
                        g1Var = (g1) context2.get(a0.b);
                    }
                }
                if (g1Var != null && !g1Var.a()) {
                    CancellationException cancellationExceptionQ = g1Var.q();
                    d(cancellationExceptionQ);
                    kotlin.k kVar = Result.b;
                    dVar.resumeWith(kotlin.l.a(cancellationExceptionQ));
                } else if (thG != null) {
                    kotlin.k kVar2 = Result.b;
                    dVar.resumeWith(new Result.Failure(thG));
                } else {
                    kotlin.k kVar3 = Result.b;
                    dVar.resumeWith(h(objJ));
                }
            } finally {
                if (c2VarC == null || c2VarC.l0()) {
                    kotlinx.coroutines.internal.u.a(context, objC);
                }
            }
        } catch (DispatchException e2) {
            f0.c(e2.f87695a, e().getContext());
        } catch (Throwable th) {
            i(th);
        }
    }

    public void d(CancellationException cancellationException) {
    }
}
