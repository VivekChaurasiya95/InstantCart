package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.q1;
import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f5182a;
    public final /* synthetic */ boolean b;

    public n0(p0 p0Var, boolean z) {
        this.f5182a = p0Var;
        this.b = z;
    }

    @Override // androidx.compose.foundation.text.q1
    public final void b() {
        p0 p0Var = this.f5182a;
        ((w2) p0Var.q).setValue(null);
        ((w2) p0Var.r).setValue(null);
        p0Var.u(true);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void c() {
        m2 m2VarD;
        boolean z = this.b;
        Handle handle = z ? Handle.SelectionStart : Handle.SelectionEnd;
        p0 p0Var = this.f5182a;
        ((w2) p0Var.q).setValue(handle);
        long jA = b0.a(p0Var.m(z));
        i1 i1Var = p0Var.f5195d;
        if (i1Var == null || (m2VarD = i1Var.d()) == null) {
            return;
        }
        long jE = m2VarD.e(jA);
        p0Var.n = jE;
        ((w2) p0Var.r).setValue(new androidx.compose.ui.geometry.b(jE));
        p0Var.p = 0L;
        p0Var.s = -1;
        i1 i1Var2 = p0Var.f5195d;
        if (i1Var2 != null) {
            ((w2) i1Var2.q).setValue(Boolean.TRUE);
        }
        p0Var.u(false);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void e() {
        p0 p0Var = this.f5182a;
        ((w2) p0Var.q).setValue(null);
        ((w2) p0Var.r).setValue(null);
        p0Var.u(true);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void f(long j2) {
        p0 p0Var = this.f5182a;
        long jG = androidx.compose.ui.geometry.b.g(p0Var.p, j2);
        p0Var.p = jG;
        ((w2) p0Var.r).setValue(new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.g(p0Var.n, jG)));
        androidx.compose.ui.text.input.y yVarO = p0Var.o();
        androidx.compose.ui.geometry.b bVarJ = p0Var.j();
        bVarJ.getClass();
        p0.c(p0Var, yVarO, bVarJ.f6991a, false, this.b, v.f5224d, true, new androidx.compose.ui.hapticfeedback.b(9));
        p0Var.u(false);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void onCancel() {
    }

    @Override // androidx.compose.foundation.text.q1
    public final void d(long j2, defpackage.e eVar) {
    }
}
