package androidx.compose.animation;

import androidx.compose.runtime.w2;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f2375a;
    public final androidx.compose.runtime.h1 b;

    public b(u0 u0Var, androidx.compose.ui.geometry.c cVar) {
        this.f2375a = u0Var;
        this.b = androidx.compose.runtime.t.p(cVar);
    }

    @Override // androidx.compose.animation.l1
    public final l1 a(x0 x0Var, u0 u0Var, long j2, long j3, long j4) {
        Object obj;
        androidx.appcompat.view.f fVar = new androidx.appcompat.view.f(j2, androidx.compose.ui.geometry.b.f(j3, j4), j4);
        androidx.compose.ui.geometry.c cVarC = c();
        if (cVarC == null) {
            u0 u0Var2 = this.f2375a;
            if (u0Var2 == null) {
                List listB = x0Var.b();
                int size = listB.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = listB.get(i2);
                    if (x0Var.c().contains((y0) obj)) {
                        break;
                    }
                    i2++;
                }
                y0 y0Var = (y0) obj;
                u0Var2 = y0Var != null ? y0Var.f2883l : null;
            }
            cVarC = f.d(x0Var, u0Var2);
            if (cVarC == null) {
                cVarC = kotlin.jvm.internal.u.a(j3, j2);
            }
        }
        f.e(fVar, j2, j3, j4, true);
        return new a(fVar, u0Var, cVarC);
    }

    @Override // androidx.compose.animation.l1
    public final boolean b() {
        return true;
    }

    @Override // androidx.compose.animation.l1
    public final androidx.compose.ui.geometry.c c() {
        return (androidx.compose.ui.geometry.c) ((w2) this.b).getValue();
    }

    @Override // androidx.compose.animation.l1
    public final androidx.appcompat.view.f e() {
        return null;
    }

    @Override // androidx.compose.animation.l1
    public final androidx.compose.ui.geometry.c f(x0 x0Var) {
        Object obj;
        androidx.compose.ui.geometry.c cVarC = c();
        if (cVarC != null) {
            return cVarC;
        }
        if (c() == null) {
            u0 u0Var = this.f2375a;
            if (u0Var == null) {
                List listB = x0Var.b();
                int size = listB.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    }
                    obj = listB.get(i2);
                    if (x0Var.c().contains((y0) obj)) {
                        break;
                    }
                    i2++;
                }
                y0 y0Var = (y0) obj;
                u0Var = y0Var != null ? y0Var.f2883l : null;
            }
            androidx.compose.ui.geometry.c cVarD = f.d(x0Var, u0Var);
            if (cVarD != null) {
                ((w2) this.b).setValue(cVarD);
            }
        }
        return c();
    }

    @Override // androidx.compose.animation.l1
    public final l1 g(u0 u0Var) {
        if (this.f2375a == null) {
            this.f2375a = u0Var;
        }
        return this;
    }

    @Override // androidx.compose.animation.l1
    public final l1 h() {
        return n0.f2813a;
    }

    @Override // androidx.compose.animation.l1
    public final void i(androidx.compose.ui.geometry.c cVar) {
        ((w2) this.b).setValue(cVar);
    }
}
