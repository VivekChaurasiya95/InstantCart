package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.y1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends m0 implements kotlin.coroutines.jvm.internal.b, kotlin.coroutines.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88104h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f88105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.d f88106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f88107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f88108g;

    public e(z zVar, kotlin.coroutines.d dVar) {
        super(-1);
        this.f88105d = zVar;
        this.f88106e = dVar;
        this.f88107f = f.f88109a;
        this.f88108g = u.b(dVar.getContext());
    }

    @Override // kotlinx.coroutines.m0
    public final kotlin.coroutines.d e() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.b
    public final kotlin.coroutines.jvm.internal.b getCallerFrame() {
        kotlin.coroutines.d dVar = this.f88106e;
        if (dVar instanceof kotlin.coroutines.jvm.internal.b) {
            return (kotlin.coroutines.jvm.internal.b) dVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.f88106e.getContext();
    }

    @Override // kotlinx.coroutines.m0
    public final Object j() {
        Object obj = this.f88107f;
        this.f88107f = f.f88109a;
        return obj;
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        Object vVar = thA == null ? obj : new kotlinx.coroutines.v(thA, false);
        kotlin.coroutines.d dVar = this.f88106e;
        CoroutineContext context = dVar.getContext();
        z zVar = this.f88105d;
        if (f.f(zVar, context)) {
            this.f88107f = vVar;
            this.f88161c = 0;
            f.e(zVar, dVar.getContext(), this);
            return;
        }
        t0 t0VarA = y1.a();
        if (t0VarA.f88277a >= 4294967296L) {
            this.f88107f = vVar;
            this.f88161c = 0;
            t0VarA.V(this);
            return;
        }
        t0VarA.W(true);
        try {
            CoroutineContext context2 = dVar.getContext();
            Object objC = u.c(context2, this.f88108g);
            try {
                dVar.resumeWith(obj);
                u.a(context2, objC);
                while (t0VarA.b0()) {
                }
            } catch (Throwable th) {
                u.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2);
            } finally {
                t0VarA.U(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f88105d + ", " + f0.f(this.f88106e) + ']';
    }
}
