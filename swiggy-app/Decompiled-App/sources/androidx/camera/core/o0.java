package androidx.camera.core;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 extends k0 {
    public final Executor t;
    public final Object u = new Object();
    public x0 v;
    public n0 w;

    public o0(Executor executor) {
        this.t = executor;
    }

    @Override // androidx.camera.core.k0
    public final x0 a(androidx.camera.core.impl.r0 r0Var) {
        return r0Var.a();
    }

    @Override // androidx.camera.core.k0
    public final void c() {
        synchronized (this.u) {
            try {
                x0 x0Var = this.v;
                if (x0Var != null) {
                    x0Var.close();
                    this.v = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.k0
    public final void f(x0 x0Var) {
        synchronized (this.u) {
            try {
                if (!this.s) {
                    x0Var.close();
                    return;
                }
                if (this.w != null) {
                    if (x0Var.T0().getTimestamp() <= this.w.b.T0().getTimestamp()) {
                        x0Var.close();
                    } else {
                        x0 x0Var2 = this.v;
                        if (x0Var2 != null) {
                            x0Var2.close();
                        }
                        this.v = x0Var;
                    }
                    return;
                }
                n0 n0Var = new n0(x0Var, this);
                this.w = n0Var;
                com.google.common.util.concurrent.j jVarB = b(n0Var);
                com.google.android.gms.auth.api.signin.internal.h hVar = new com.google.android.gms.auth.api.signin.internal.h(n0Var, 8);
                jVarB.addListener(new androidx.camera.core.impl.utils.futures.j(0, jVarB, hVar), in.swiggy.android.dodineoutwidgets.di.a.m());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
