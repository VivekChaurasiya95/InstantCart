package androidx.compose.runtime;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements f2, kotlinx.coroutines.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f6812a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.concurrent.futures.q f6813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.u1 f6814d;

    public u0(CoroutineContext coroutineContext, Function2 function2) {
        this.f6812a = coroutineContext;
        this.b = function2;
        this.f6813c = kotlinx.coroutines.n.a(coroutineContext.plus(this));
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) throws Throwable {
        androidx.compose.runtime.tooling.e eVar = (androidx.compose.runtime.tooling.e) coroutineContext.get(androidx.compose.runtime.tooling.e.b);
        if (eVar != null) {
            in.swiggy.android.instamart_widgets.di.b.g0(th, new androidx.activity.compose.g(10, eVar, this));
        }
        kotlinx.coroutines.b0 b0Var = (kotlinx.coroutines.b0) this.f6812a.get(kotlinx.coroutines.a0.f87708a);
        if (b0Var == null) {
            throw th;
        }
        b0Var.I(th, coroutineContext);
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        kotlinx.coroutines.u1 u1Var = this.f6814d;
        if (u1Var != null) {
            u1Var.e(kotlinx.coroutines.f.a("Old job was still running!", null));
        }
        this.f6814d = kotlinx.coroutines.n.w(this.f6813c, null, null, this.b, 3);
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
        kotlinx.coroutines.u1 u1Var = this.f6814d;
        if (u1Var != null) {
            u1Var.y(new LeftCompositionCancellationException());
        }
        this.f6814d = null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        kotlinx.coroutines.u1 u1Var = this.f6814d;
        if (u1Var != null) {
            u1Var.y(new LeftCompositionCancellationException());
        }
        this.f6814d = null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.a(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final kotlin.coroutines.h getKey() {
        return kotlinx.coroutines.a0.f87708a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.b(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.g.c(this, coroutineContext);
    }
}
