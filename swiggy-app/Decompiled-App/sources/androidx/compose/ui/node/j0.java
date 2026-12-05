package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f7819a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7820c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f7827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f7828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7830m;
    public boolean n;
    public int o;
    public q0 q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LayoutNode$LayoutState f7821d = LayoutNode$LayoutState.Idle;
    public final v0 p = new v0(this);

    public j0(f0 f0Var) {
        this.f7819a = f0Var;
    }

    public final g1 a() {
        return (g1) this.f7819a.G.f7781e;
    }

    public final void b() {
        LayoutNode$LayoutState layoutNode$LayoutState = this.f7819a.H.f7821d;
        if (layoutNode$LayoutState == LayoutNode$LayoutState.LayingOut || layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut) {
            if (this.p.B) {
                f(true);
            } else {
                e(true);
            }
        }
        if (layoutNode$LayoutState == LayoutNode$LayoutState.LookaheadLayingOut) {
            q0 q0Var = this.q;
            if (q0Var == null || !q0Var.J0()) {
                g(true);
            } else {
                h(true);
            }
        }
    }

    public final void c(int i2) {
        int i3 = this.f7829l;
        this.f7829l = i2;
        if ((i3 == 0) != (i2 == 0)) {
            f0 f0VarV = this.f7819a.v();
            j0 j0Var = f0VarV != null ? f0VarV.H : null;
            if (j0Var != null) {
                int i4 = j0Var.f7829l;
                if (i2 == 0) {
                    j0Var.c(i4 - 1);
                } else {
                    j0Var.c(i4 + 1);
                }
            }
        }
    }

    public final void d(int i2) {
        int i3 = this.o;
        this.o = i2;
        if ((i3 == 0) != (i2 == 0)) {
            f0 f0VarV = this.f7819a.v();
            j0 j0Var = f0VarV != null ? f0VarV.H : null;
            if (j0Var != null) {
                int i4 = j0Var.o;
                if (i2 == 0) {
                    j0Var.d(i4 - 1);
                } else {
                    j0Var.d(i4 + 1);
                }
            }
        }
    }

    public final void e(boolean z) {
        if (this.f7828k != z) {
            this.f7828k = z;
            if (z && !this.f7827j) {
                c(this.f7829l + 1);
            } else {
                if (z || this.f7827j) {
                    return;
                }
                c(this.f7829l - 1);
            }
        }
    }

    public final void f(boolean z) {
        if (this.f7827j != z) {
            this.f7827j = z;
            if (z && !this.f7828k) {
                c(this.f7829l + 1);
            } else {
                if (z || this.f7828k) {
                    return;
                }
                c(this.f7829l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.n != z) {
            this.n = z;
            if (z && !this.f7830m) {
                d(this.o + 1);
            } else {
                if (z || this.f7830m) {
                    return;
                }
                d(this.o - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.f7830m != z) {
            this.f7830m = z;
            if (z && !this.n) {
                d(this.o + 1);
            } else {
                if (z || this.n) {
                    return;
                }
                d(this.o - 1);
            }
        }
    }

    public final void i() {
        v0 v0Var = this.p;
        j0 j0Var = v0Var.f7894f;
        Object obj = v0Var.s;
        f0 f0Var = this.f7819a;
        if ((obj != null || j0Var.a().m() != null) && v0Var.r) {
            v0Var.r = false;
            v0Var.s = j0Var.a().m();
            f0 f0VarV = f0Var.v();
            if (f0VarV != null) {
                f0.W(f0VarV, false, 7);
            }
        }
        q0 q0Var = this.q;
        if (q0Var == null || !q0Var.f1()) {
            return;
        }
        if (c0.f(f0Var)) {
            f0 f0VarV2 = f0Var.v();
            if (f0VarV2 != null) {
                f0.W(f0VarV2, false, 7);
                return;
            }
            return;
        }
        f0 f0VarV3 = f0Var.v();
        if (f0VarV3 != null) {
            f0.U(f0VarV3, false, 7);
        }
    }
}
