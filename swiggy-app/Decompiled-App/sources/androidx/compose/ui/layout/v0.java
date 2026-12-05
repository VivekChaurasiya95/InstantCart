package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.o0 f7729a;

    public v0(androidx.compose.ui.node.o0 o0Var) {
        this.f7729a = o0Var;
    }

    @Override // androidx.compose.ui.layout.c0
    public final long C(long j2) {
        return this.f7729a.Z0().C(androidx.compose.ui.geometry.b.g(j2, a()));
    }

    @Override // androidx.compose.ui.layout.c0
    public final void F(float[] fArr) {
        this.f7729a.Z0().F(fArr);
    }

    @Override // androidx.compose.ui.layout.c0
    public final androidx.compose.ui.geometry.c G(c0 c0Var, boolean z) {
        return this.f7729a.Z0().G(c0Var, z);
    }

    @Override // androidx.compose.ui.layout.c0
    public final long Q(long j2) {
        return this.f7729a.Z0().Q(androidx.compose.ui.geometry.b.g(0L, a()));
    }

    @Override // androidx.compose.ui.layout.c0
    public final c0 Y() {
        androidx.compose.ui.node.o0 o0VarF1;
        if (!f()) {
            androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        androidx.compose.ui.node.g1 g1Var = ((androidx.compose.ui.node.g1) this.f7729a.Z0().p.G.f7781e).t;
        if (g1Var == null || (o0VarF1 = g1Var.f1()) == null) {
            return null;
        }
        return o0VarF1.M0();
    }

    public final long a() {
        androidx.compose.ui.node.o0 o0Var = this.f7729a;
        androidx.compose.ui.node.o0 o0VarC = i0.c(o0Var);
        return androidx.compose.ui.geometry.b.f(c(o0VarC.M0(), 0L, true), o0Var.Z0().c(o0VarC.Z0(), 0L, true));
    }

    @Override // androidx.compose.ui.layout.c0
    public final long c(c0 c0Var, long j2, boolean z) {
        boolean z2 = c0Var instanceof v0;
        androidx.compose.ui.node.o0 o0Var = this.f7729a;
        if (!z2) {
            androidx.compose.ui.node.o0 o0VarC = i0.c(o0Var);
            long jC = c(o0VarC.a1(), j2, z);
            long jR0 = o0VarC.R0();
            long jF = androidx.compose.ui.geometry.b.f(jC, (((long) Float.floatToRawIntBits((int) (jR0 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jR0 >> 32)) << 32));
            androidx.compose.ui.node.g1 g1VarZ0 = o0VarC.Z0();
            if (!g1VarZ0.h1().n) {
                androidx.compose.ui.internal.a.c("LayoutCoordinate operations are only valid when isAttached is true");
            }
            g1VarZ0.q1();
            androidx.compose.ui.node.g1 g1VarZ1 = g1VarZ0.t;
            if (g1VarZ1 == null) {
                g1VarZ1 = o0VarC.Z0();
                g1VarZ1.getClass();
            }
            return androidx.compose.ui.geometry.b.g(jF, g1VarZ1.c(c0Var, 0L, z));
        }
        androidx.compose.ui.node.o0 o0Var2 = ((v0) c0Var).f7729a;
        o0Var2.Z0().q1();
        androidx.compose.ui.node.o0 o0VarF1 = o0Var.Z0().d1(o0Var2.Z0()).f1();
        if (o0VarF1 != null) {
            boolean z3 = !z;
            long jC2 = androidx.compose.ui.unit.k.c(androidx.compose.ui.unit.k.d(o0Var2.e1(o0VarF1, z3), com.facebook.appevents.c.T(j2)), o0Var.e1(o0VarF1, z3));
            return (((long) Float.floatToRawIntBits((int) (jC2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jC2 & 4294967295L))) & 4294967295L);
        }
        androidx.compose.ui.node.o0 o0VarC2 = i0.c(o0Var2);
        boolean z4 = !z;
        long jD = androidx.compose.ui.unit.k.d(androidx.compose.ui.unit.k.d(o0Var2.e1(o0VarC2, z4), o0VarC2.R0()), com.facebook.appevents.c.T(j2));
        androidx.compose.ui.node.o0 o0VarC3 = i0.c(o0Var);
        long jC3 = androidx.compose.ui.unit.k.c(jD, androidx.compose.ui.unit.k.d(o0Var.e1(o0VarC3, z4), o0VarC3.R0()));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jC3 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jC3 & 4294967295L))) & 4294967295L;
        androidx.compose.ui.node.g1 g1Var = o0VarC3.Z0().t;
        g1Var.getClass();
        androidx.compose.ui.node.g1 g1Var2 = o0VarC2.Z0().t;
        g1Var2.getClass();
        return g1Var.c(g1Var2, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), z);
    }

    @Override // androidx.compose.ui.layout.c0
    public final long d(c0 c0Var, long j2) {
        return c(c0Var, j2, true);
    }

    @Override // androidx.compose.ui.layout.c0
    public final long e0(long j2) {
        return this.f7729a.Z0().e0(androidx.compose.ui.geometry.b.g(j2, a()));
    }

    @Override // androidx.compose.ui.layout.c0
    public final boolean f() {
        return this.f7729a.Z0().h1().n;
    }

    @Override // androidx.compose.ui.layout.c0
    public final long g() {
        androidx.compose.ui.node.o0 o0Var = this.f7729a;
        return (((long) o0Var.f7711a) << 32) | (((long) o0Var.b) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.c0
    public final long i(long j2) {
        return androidx.compose.ui.geometry.b.g(this.f7729a.Z0().i(j2), a());
    }

    @Override // androidx.compose.ui.layout.c0
    public final void k(c0 c0Var, float[] fArr) {
        this.f7729a.Z0().k(c0Var, fArr);
    }

    @Override // androidx.compose.ui.layout.c0
    public final long x(long j2) {
        return androidx.compose.ui.geometry.b.g(this.f7729a.Z0().x(j2), a());
    }
}
