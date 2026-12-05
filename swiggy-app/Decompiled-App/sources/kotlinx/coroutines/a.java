package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends m1 implements kotlin.coroutines.d, d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CoroutineContext f87707c;

    public a(CoroutineContext coroutineContext, boolean z, boolean z2) {
        super(z2);
        if (z) {
            R((g1) coroutineContext.get(a0.b));
        }
        this.f87707c = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.m1
    public final String A() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlinx.coroutines.m1
    public final void P(CompletionHandlerException completionHandlerException) {
        f0.c(completionHandlerException, this.f87707c);
    }

    @Override // kotlinx.coroutines.m1
    public final void b0(Object obj) {
        if (!(obj instanceof v)) {
            j0(obj);
        } else {
            v vVar = (v) obj;
            i0(vVar.f88286a, v.b.get(vVar) == 1);
        }
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.f87707c;
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        return this.f87707c;
    }

    public void i0(Throwable th, boolean z) {
    }

    public void j0(Object obj) {
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        Throwable thA = Result.a(obj);
        if (thA != null) {
            obj = new v(thA, false);
        }
        Object objX = X(obj);
        if (objX == n.f88166e) {
            return;
        }
        t(objX);
    }
}
