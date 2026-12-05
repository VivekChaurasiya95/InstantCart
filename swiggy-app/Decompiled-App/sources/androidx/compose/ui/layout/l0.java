package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 implements b2, b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f7660a;
    public final /* synthetic */ t0 b;

    public l0(t0 t0Var) {
        this.b = t0Var;
        this.f7660a = t0Var.f7705h;
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.f7660a.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.f7660a.B0(j2);
    }

    @Override // androidx.compose.ui.layout.b1
    public final a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2) {
        return this.f7660a.C0(i2, i3, map, function1, function2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.f7660a.H0(j2);
    }

    @Override // androidx.compose.ui.layout.w
    public final boolean M() {
        return this.f7660a.M();
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.f7660a.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.f7660a.U(j2);
    }

    @Override // androidx.compose.ui.layout.b1
    public final a1 c0(int i2, int i3, Map map, Function1 function1) {
        return this.f7660a.C0(i2, i3, map, null, function1);
    }

    @Override // androidx.compose.ui.layout.w
    public final LayoutDirection getLayoutDirection() {
        return this.f7660a.f7685a;
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7660a.b;
    }

    @Override // androidx.compose.ui.layout.b2
    public final List n(Object obj, Function2 function2) {
        t0 t0Var = this.b;
        androidx.compose.ui.node.f0 f0Var = t0Var.f7699a;
        androidx.collection.p0 p0Var = t0Var.f7704g;
        androidx.compose.ui.node.f0 f0Var2 = (androidx.compose.ui.node.f0) p0Var.g(obj);
        if (f0Var2 != null && ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.i(f0Var2) < t0Var.f7701d) {
            return f0Var2.m();
        }
        androidx.collection.p0 p0Var2 = t0Var.f7709l;
        androidx.collection.p0 p0Var3 = t0Var.f7707j;
        androidx.compose.runtime.collection.c cVar = t0Var.f7710m;
        if (cVar.f6311c < t0Var.f7702e) {
            androidx.compose.ui.internal.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        androidx.compose.ui.node.f0 f0Var3 = (androidx.compose.ui.node.f0) p0Var.g(obj);
        int i2 = cVar.f6311c;
        int i3 = t0Var.f7702e;
        if (i2 == i3) {
            cVar.b(obj);
        } else {
            Object[] objArr = cVar.f6310a;
            Object obj2 = objArr[i3];
            objArr[i3] = obj;
        }
        t0Var.f7702e++;
        boolean zB = p0Var3.b(obj);
        if (zB || f0Var3 != null) {
            if (!zB && f0Var3 != null) {
                t0Var.j(((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.i(f0Var3), ((androidx.compose.runtime.collection.b) f0Var.o()).f6309a.f6311c);
                t0Var.o++;
                p0Var.k(obj);
                p0Var3.m(obj, f0Var3);
                p0Var2.m(obj, t0Var.f(obj));
                if (f0Var.H()) {
                    t0Var.h();
                }
            }
            androidx.compose.ui.node.f0 f0Var4 = (androidx.compose.ui.node.f0) p0Var3.g(obj);
            m0 m0Var = f0Var4 != null ? (m0) t0Var.f7703f.g(f0Var4) : null;
            if (m0Var != null && m0Var.f7664d) {
                t0Var.m(f0Var4, obj, false, function2);
            }
            if ((m0Var != null ? m0Var.f7666f : null) != null) {
                t0Var.d(m0Var, true);
            }
        } else {
            t0Var.k(obj, function2, false);
            p0Var2.m(obj, t0Var.f(obj));
        }
        androidx.compose.ui.node.f0 f0Var5 = (androidx.compose.ui.node.f0) p0Var3.g(obj);
        if (f0Var5 == null) {
            return EmptyList.f87280a;
        }
        List listG0 = f0Var5.H.p.G0();
        int size = listG0.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((androidx.compose.ui.node.v0) ((androidx.compose.runtime.collection.b) listG0).get(i4)).f7894f.b = true;
        }
        return listG0;
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.f7660a.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return f2 / this.f7660a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.f7660a.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.f7660a.q(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7660a.f7686c;
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.f7660a.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.f7660a.l0() * f2;
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.f7660a.z(i2);
    }
}
