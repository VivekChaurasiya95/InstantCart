package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements in.swiggy.android.widget.compose.kit.e0 {
    public static final w b = new w(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f35816c = new w(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f35817d = new w(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35818a;

    public /* synthetic */ w(int i2) {
        this.f35818a = i2;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(in.swiggy.android.widget.compose.kit.c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        switch (this.f35818a) {
            case 0:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                i0Var.l0(99843558);
                int i3 = (i2 & 6) == 0 ? i2 | (i0Var.g(c2Var) ? 4 : 2) : i2;
                if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
                    s0.a((y) c2Var, null, i0Var, i3 & 14);
                } else {
                    i0Var.c0();
                }
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 7, this, c2Var, k0Var, yVar);
                }
                break;
            case 1:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                i0Var2.l0(-659715209);
                int i4 = i2 & 1;
                if (i0Var2.Z(i4, i4 != 0)) {
                    androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), 1600.0f);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, wVar.Q1(), androidx.compose.ui.graphics.i0.b), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                androidx.compose.runtime.y1 y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new androidx.compose.runtime.internal.d(i2, 8, this, c2Var, k0Var, yVar);
                }
                break;
            default:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                i0Var3.l0(-1738829399);
                int i5 = (i2 & 6) == 0 ? i2 | (i0Var3.g(c2Var) ? 4 : 2) : i2;
                if (i0Var3.Z(i5 & 1, (i5 & 3) != 2)) {
                    e0 e0Var = (e0) c2Var;
                    s0.b(e0Var.f34834c, e0Var.f34835d, e0Var.f34836e, null, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                androidx.compose.runtime.y1 y1VarW3 = i0Var3.w();
                if (y1VarW3 != null) {
                    y1VarW3.f6839d = new androidx.compose.runtime.internal.d(i2, 9, this, c2Var, k0Var, yVar);
                }
                break;
        }
    }
}
