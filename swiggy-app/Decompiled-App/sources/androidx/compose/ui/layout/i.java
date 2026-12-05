package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements g, b1, w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.node.z f7646a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7647c;

    public i(androidx.compose.ui.node.z zVar, f fVar) {
        this.f7646a = zVar;
        this.b = fVar;
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.f7646a.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.f7646a.B0(j2);
    }

    @Override // androidx.compose.ui.layout.b1
    public final a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2) {
        if ((i2 & (-16777216)) != 0 || ((-16777216) & i3) != 0) {
            androidx.compose.ui.internal.a.c("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new h(i2, i3, map, function1, function2, this);
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.f7646a.H0(j2);
    }

    @Override // androidx.compose.ui.layout.w
    public final boolean M() {
        return false;
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.f7646a.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.f7646a.U(j2);
    }

    @Override // androidx.compose.ui.layout.w0
    public final c0 b(c0 c0Var) {
        v0 v0Var;
        if (c0Var instanceof v0) {
            return c0Var;
        }
        if (c0Var instanceof androidx.compose.ui.node.g1) {
            androidx.compose.ui.node.o0 o0VarF1 = ((androidx.compose.ui.node.g1) c0Var).f1();
            return (o0VarF1 == null || (v0Var = o0VarF1.s) == null) ? c0Var : v0Var;
        }
        androidx.compose.ui.internal.a.b("Unsupported LayoutCoordinates");
        androidx.work.impl.model.p.e();
        return null;
    }

    public final boolean c() {
        return this.f7647c;
    }

    @Override // androidx.compose.ui.layout.b1
    public final a1 c0(int i2, int i3, Map map, Function1 function1) {
        return this.f7646a.C0(i2, i3, map, null, function1);
    }

    public final f d() {
        return this.b;
    }

    public final long e() {
        androidx.compose.ui.node.x xVar = this.f7646a.Z;
        xVar.getClass();
        a1 a1VarP0 = xVar.P0();
        return (((long) a1VarP0.getWidth()) << 32) | (((long) a1VarP0.getHeight()) & 4294967295L);
    }

    public final void f(boolean z) {
        this.f7647c = z;
    }

    public final void g(f fVar) {
        this.b = fVar;
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.f7646a.p.A;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7646a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.f7646a.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return f2 / this.f7646a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.f7646a.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.f7646a.q(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7646a.s0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.f7646a.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.f7646a.l0() * f2;
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.f7646a.z(i2);
    }
}
