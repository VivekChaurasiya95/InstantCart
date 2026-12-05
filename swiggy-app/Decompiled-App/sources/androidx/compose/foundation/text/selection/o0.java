package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.m2;
import androidx.compose.foundation.text.q1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements q1 {
    public androidx.compose.ui.text.a1 b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f5185d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5183a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public defpackage.e f5184c = v.f5222a;

    public o0(p0 p0Var) {
        this.f5185d = p0Var;
    }

    public final void a() {
        p0 p0Var = this.f5185d;
        ((w2) p0Var.q).setValue(null);
        ((w2) p0Var.r).setValue(null);
        this.f5184c = v.f5222a;
        p0Var.u(true);
        androidx.compose.ui.text.a1 a1Var = this.b;
        boolean zC = androidx.compose.ui.text.a1.c(a1Var != null ? a1Var.f8309a : p0Var.o().b);
        p0Var.r(zC ? HandleState.Cursor : HandleState.Selection);
        i1 i1Var = p0Var.f5195d;
        if (i1Var != null) {
            ((w2) i1Var.f4767m).setValue(Boolean.valueOf(!zC && in.swiggy.android.feature.logout.a.L(p0Var, true)));
        }
        i1 i1Var2 = p0Var.f5195d;
        if (i1Var2 != null) {
            ((w2) i1Var2.n).setValue(Boolean.valueOf(!zC && in.swiggy.android.feature.logout.a.L(p0Var, false)));
        }
        i1 i1Var3 = p0Var.f5195d;
        if (i1Var3 != null) {
            ((w2) i1Var3.o).setValue(Boolean.valueOf(zC && in.swiggy.android.feature.logout.a.L(p0Var, true)));
        }
        if (this.f5183a) {
            p0.b(p0Var, p0Var.o);
        }
        p0Var.o = null;
    }

    @Override // androidx.compose.foundation.text.q1
    public final void b() {
        a();
    }

    @Override // androidx.compose.foundation.text.q1
    public final void d(long j2, defpackage.e eVar) {
        long j3;
        m2 m2VarD;
        m2 m2VarD2;
        p0 p0Var = this.f5185d;
        h1 h1Var = p0Var.q;
        if (p0Var.l() && ((Handle) ((w2) h1Var).getValue()) == null) {
            ((w2) h1Var).setValue(Handle.SelectionEnd);
            p0Var.s = -1;
            this.f5183a = true;
            this.f5184c = eVar;
            p0Var.p();
            i1 i1Var = p0Var.f5195d;
            if (i1Var == null || (m2VarD2 = i1Var.d()) == null || !m2VarD2.c(j2)) {
                j3 = j2;
                i1 i1Var2 = p0Var.f5195d;
                if (i1Var2 != null && (m2VarD = i1Var2.d()) != null) {
                    int iA = p0Var.b.a(m2VarD.b(j3, true));
                    androidx.compose.ui.text.input.y yVarE = p0.e(p0Var.o().f8540a, com.facebook.appevents.j.e(iA, iA));
                    p0Var.h(false);
                    androidx.compose.ui.hapticfeedback.a aVar = p0Var.f5201j;
                    if (aVar != null) {
                        ((androidx.compose.ui.hapticfeedback.c) aVar).a(0);
                    }
                    p0Var.f5194c.invoke(yVarE);
                    p0Var.v = new androidx.compose.ui.text.a1(yVarE.b);
                }
                this.f5183a = false;
            } else {
                if (p0Var.o().f8540a.b.length() == 0) {
                    return;
                }
                p0Var.h(false);
                long jC = p0.c(p0Var, androidx.compose.ui.text.input.y.a(p0Var.o(), null, androidx.compose.ui.text.a1.b, 5), j2, true, false, this.f5184c, true, androidx.compose.ui.hapticfeedback.b.a(0));
                j3 = j2;
                p0Var.o = new androidx.compose.ui.text.a1(jC);
                this.b = new androidx.compose.ui.text.a1(jC);
            }
            p0Var.r(HandleState.None);
            p0Var.n = j3;
            ((w2) p0Var.r).setValue(new androidx.compose.ui.geometry.b(j3));
            p0Var.p = 0L;
        }
    }

    @Override // androidx.compose.foundation.text.q1
    public final void e() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    @Override // androidx.compose.foundation.text.q1
    public final void f(long j2) {
        m2 m2VarD;
        androidx.compose.ui.text.a1 a1Var;
        int iB;
        long jC;
        p0 p0Var = this.f5185d;
        if (!p0Var.l() || p0Var.o().f8540a.b.length() == 0) {
            return;
        }
        p0Var.p = androidx.compose.ui.geometry.b.g(p0Var.p, j2);
        i1 i1Var = p0Var.f5195d;
        if (i1Var != null && (m2VarD = i1Var.d()) != null) {
            ((w2) p0Var.r).setValue(new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.g(p0Var.n, p0Var.p)));
            if (p0Var.o == null) {
                androidx.compose.ui.geometry.b bVarJ = p0Var.j();
                bVarJ.getClass();
                if (m2VarD.c(bVarJ.f6991a)) {
                    a1Var = p0Var.o;
                    if (a1Var != null) {
                        iB = (int) (a1Var.f8309a >> 32);
                    } else {
                        iB = m2VarD.b(p0Var.n, false);
                    }
                    androidx.compose.ui.geometry.b bVarJ2 = p0Var.j();
                    bVarJ2.getClass();
                    int iB2 = m2VarD.b(bVarJ2.f6991a, false);
                    if (p0Var.o != null && iB == iB2) {
                        return;
                    }
                    androidx.compose.ui.text.input.y yVarO = p0Var.o();
                    androidx.compose.ui.geometry.b bVarJ3 = p0Var.j();
                    bVarJ3.getClass();
                    jC = p0.c(p0Var, yVarO, bVarJ3.f6991a, false, false, this.f5184c, true, androidx.compose.ui.hapticfeedback.b.a(9));
                } else {
                    int iA = p0Var.b.a(m2VarD.b(p0Var.n, true));
                    androidx.compose.ui.text.input.r rVar = p0Var.b;
                    androidx.compose.ui.geometry.b bVarJ4 = p0Var.j();
                    bVarJ4.getClass();
                    defpackage.e eVar = iA == rVar.a(m2VarD.b(bVarJ4.f6991a, true)) ? v.f5222a : v.b;
                    androidx.compose.ui.text.input.y yVarO2 = p0Var.o();
                    androidx.compose.ui.geometry.b bVarJ5 = p0Var.j();
                    bVarJ5.getClass();
                    jC = p0.c(p0Var, yVarO2, bVarJ5.f6991a, false, false, eVar, true, androidx.compose.ui.hapticfeedback.b.a(9));
                }
            } else {
                a1Var = p0Var.o;
                if (a1Var != null) {
                    iB = (int) (a1Var.f8309a >> 32);
                } else {
                    iB = m2VarD.b(p0Var.n, false);
                }
                androidx.compose.ui.geometry.b bVarJ6 = p0Var.j();
                bVarJ6.getClass();
                int iB3 = m2VarD.b(bVarJ6.f6991a, false);
                if (p0Var.o != null) {
                }
                androidx.compose.ui.text.input.y yVarO3 = p0Var.o();
                androidx.compose.ui.geometry.b bVarJ7 = p0Var.j();
                bVarJ7.getClass();
                jC = p0.c(p0Var, yVarO3, bVarJ7.f6991a, false, false, this.f5184c, true, androidx.compose.ui.hapticfeedback.b.a(9));
            }
            this.b = new androidx.compose.ui.text.a1(jC);
            if (!androidx.compose.ui.text.a1.a(jC, p0Var.o)) {
                this.f5183a = false;
            }
        }
        p0Var.u(false);
    }

    @Override // androidx.compose.foundation.text.q1
    public final void onCancel() {
        a();
    }

    @Override // androidx.compose.foundation.text.q1
    public final void c() {
    }
}
