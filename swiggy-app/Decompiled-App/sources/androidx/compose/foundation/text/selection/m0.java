package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.q1;
import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 implements q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f5181a;

    public m0(p0 p0Var) {
        this.f5181a = p0Var;
    }

    @Override // androidx.compose.foundation.text.q1
    public final void b() {
        p0 p0Var = this.f5181a;
        ((w2) p0Var.q).setValue(null);
        ((w2) p0Var.r).setValue(null);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void d(long j2, defpackage.e eVar) {
        m2 m2VarD;
        p0 p0Var = this.f5181a;
        long jA = b0.a(p0Var.m(true));
        i1 i1Var = p0Var.f5195d;
        if (i1Var == null || (m2VarD = i1Var.d()) == null) {
            return;
        }
        long jE = m2VarD.e(jA);
        p0Var.n = jE;
        ((w2) p0Var.r).setValue(new androidx.compose.ui.geometry.b(jE));
        p0Var.p = 0L;
        ((w2) p0Var.q).setValue(Handle.Cursor);
        p0Var.u(false);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void e() {
        p0 p0Var = this.f5181a;
        ((w2) p0Var.q).setValue(null);
        ((w2) p0Var.r).setValue(null);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void f(long j2) {
        m2 m2VarD;
        androidx.compose.ui.hapticfeedback.a aVar;
        p0 p0Var = this.f5181a;
        p0Var.p = androidx.compose.ui.geometry.b.g(p0Var.p, j2);
        i1 i1Var = p0Var.f5195d;
        if (i1Var == null || (m2VarD = i1Var.d()) == null) {
            return;
        }
        ((w2) p0Var.r).setValue(new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.g(p0Var.n, p0Var.p)));
        androidx.compose.ui.text.input.r rVar = p0Var.b;
        androidx.compose.ui.geometry.b bVarJ = p0Var.j();
        bVarJ.getClass();
        int iA = rVar.a(m2VarD.b(bVarJ.f6991a, true));
        long jE = com.facebook.appevents.j.e(iA, iA);
        if (androidx.compose.ui.text.a1.b(jE, p0Var.o().b)) {
            return;
        }
        i1 i1Var2 = p0Var.f5195d;
        if ((i1Var2 == null || ((Boolean) ((w2) i1Var2.q).getValue()).booleanValue()) && (aVar = p0Var.f5201j) != null) {
            ((androidx.compose.ui.hapticfeedback.c) aVar).a(9);
        }
        p0Var.f5194c.invoke(p0.e(p0Var.o().f8540a, jE));
        p0Var.v = new androidx.compose.ui.text.a1(jE);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void onCancel() {
    }

    @Override // androidx.compose.foundation.text.q1
    public final void c() {
    }
}
