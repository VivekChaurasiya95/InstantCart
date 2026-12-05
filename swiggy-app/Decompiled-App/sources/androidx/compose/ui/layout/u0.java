package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends s1 {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f7720c;

    public /* synthetic */ u0(Object obj, int i2) {
        this.b = i2;
        this.f7720c = obj;
    }

    @Override // androidx.compose.ui.layout.s1
    public float b(t tVar) {
        float fIntBitsToFloat;
        int iD;
        switch (this.b) {
            case 0:
                Function2 function2 = tVar.f7698a;
                if (function2 != null) {
                    return ((Number) function2.invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                androidx.compose.ui.node.n0 n0Var = (androidx.compose.ui.node.n0) this.f7720c;
                if (n0Var.f7850k) {
                    return Float.NaN;
                }
                androidx.compose.ui.node.n0 n0Var2 = n0Var;
                while (true) {
                    androidx.compose.ui.node.w1 w1Var = n0Var2.f7852m;
                    float f2 = (w1Var == null || (iD = kotlin.collections.x.D((t[]) w1Var.f7904c, tVar)) < 0) ? Float.NaN : ((float[]) w1Var.f7905d)[iD];
                    if (!Float.isNaN(f2)) {
                        n0Var2.G0(n0Var.O0(), tVar);
                        c0 c0VarM0 = n0Var2.M0();
                        c0 c0VarM1 = n0Var.M0();
                        switch (tVar.b) {
                            case 0:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (c0VarM1.d(c0VarM0, (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(((int) (c0VarM0.g() >> 32)) / 2.0f)) << 32)) & 4294967295L));
                                break;
                            default:
                                fIntBitsToFloat = Float.intBitsToFloat((int) (c0VarM1.d(c0VarM0, (((long) Float.floatToRawIntBits(f2)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(((int) (c0VarM0.g() & 4294967295L)) / 2.0f)))) >> 32));
                                break;
                        }
                        return fIntBitsToFloat;
                    }
                    androidx.compose.ui.node.n0 n0VarQ0 = n0Var2.Q0();
                    if (n0VarQ0 == null) {
                        n0Var2.G0(n0Var.O0(), tVar);
                        return Float.NaN;
                    }
                    n0Var2 = n0VarQ0;
                }
                break;
            default:
                return super.b(tVar);
        }
    }

    @Override // androidx.compose.ui.layout.s1
    public final c0 c() {
        int i2 = this.b;
        Object obj = this.f7720c;
        switch (i2) {
            case 0:
                androidx.compose.ui.node.n0 n0Var = (androidx.compose.ui.node.n0) obj;
                c0 c0VarM0 = n0Var.f7850k ? null : n0Var.M0();
                if (c0VarM0 == null) {
                    n0Var.O0().H.b();
                }
                return c0VarM0;
            default:
                return (androidx.compose.ui.node.g1) ((androidx.compose.ui.platform.u) obj).getRoot().G.f7781e;
        }
    }

    @Override // androidx.compose.ui.layout.s1
    public final LayoutDirection d() {
        int i2 = this.b;
        Object obj = this.f7720c;
        switch (i2) {
            case 0:
                return ((androidx.compose.ui.node.n0) obj).getLayoutDirection();
            default:
                return ((androidx.compose.ui.platform.u) obj).getLayoutDirection();
        }
    }

    @Override // androidx.compose.ui.layout.s1
    public final int e() {
        int i2 = this.b;
        Object obj = this.f7720c;
        switch (i2) {
            case 0:
                return ((androidx.compose.ui.node.n0) obj).m0();
            default:
                return ((androidx.compose.ui.platform.u) obj).getRoot().H.p.f7711a;
        }
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        int i2 = this.b;
        Object obj = this.f7720c;
        switch (i2) {
            case 0:
                return ((androidx.compose.ui.node.n0) obj).l0();
            default:
                return ((androidx.compose.ui.platform.u) obj).getDensity().l0();
        }
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        int i2 = this.b;
        Object obj = this.f7720c;
        switch (i2) {
            case 0:
                return ((androidx.compose.ui.node.n0) obj).s0();
            default:
                return ((androidx.compose.ui.platform.u) obj).getDensity().s0();
        }
    }
}
