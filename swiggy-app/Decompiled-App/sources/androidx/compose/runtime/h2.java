package androidx.compose.runtime;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class h2 implements kotlinx.coroutines.d0, f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f6534e = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f6535a;
    public final CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h2 f6536c = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile CoroutineContext f6537d;

    public h2(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        this.f6535a = coroutineContext;
        this.b = coroutineContext2;
    }

    public final void a() {
        synchronized (this.f6536c) {
            try {
                CoroutineContext coroutineContext = this.f6537d;
                if (coroutineContext == null) {
                    this.f6537d = f6534e;
                } else {
                    kotlinx.coroutines.n.g(coroutineContext, new ForgottenCoroutineScopeException());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
        a();
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        a();
    }

    @Override // kotlinx.coroutines.d0
    public final CoroutineContext getCoroutineContext() {
        CoroutineContext coroutineContextPlus;
        CoroutineContext coroutineContext = this.f6537d;
        if (coroutineContext == null || coroutineContext == f6534e) {
            androidx.compose.runtime.tooling.e eVar = (androidx.compose.runtime.tooling.e) this.f6535a.get(androidx.compose.runtime.tooling.e.b);
            CoroutineContext g2Var = eVar != null ? new g2(eVar, this) : EmptyCoroutineContext.f87364a;
            synchronized (this.f6536c) {
                try {
                    CoroutineContext coroutineContext2 = this.f6537d;
                    if (coroutineContext2 == null) {
                        CoroutineContext coroutineContext3 = this.f6535a;
                        coroutineContextPlus = coroutineContext3.plus(new kotlinx.coroutines.h1((kotlinx.coroutines.g1) coroutineContext3.get(kotlinx.coroutines.a0.b))).plus(this.b).plus(g2Var);
                    } else if (coroutineContext2 == f6534e) {
                        CoroutineContext coroutineContext4 = this.f6535a;
                        kotlinx.coroutines.h1 h1Var = new kotlinx.coroutines.h1((kotlinx.coroutines.g1) coroutineContext4.get(kotlinx.coroutines.a0.b));
                        h1Var.y(new ForgottenCoroutineScopeException());
                        coroutineContextPlus = coroutineContext4.plus(h1Var).plus(this.b).plus(g2Var);
                    } else {
                        coroutineContextPlus = coroutineContext2;
                    }
                    this.f6537d = coroutineContextPlus;
                } catch (Throwable th) {
                    throw th;
                }
            }
            coroutineContext = coroutineContextPlus;
        }
        coroutineContext.getClass();
        return coroutineContext;
    }
}
