package androidx.compose.ui.node;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.compose.ui.p implements w, o, x1, t1, androidx.compose.ui.modifier.d, r1, v, p, androidx.compose.ui.focus.f, androidx.compose.ui.focus.q, androidx.compose.ui.focus.u, p1, androidx.compose.ui.draw.b {
    public androidx.compose.ui.o o;
    public HashSet p;

    @Override // androidx.compose.ui.node.t1
    public final boolean D() {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.input.pointer.u) oVar).getPointerInputFilter().getInterceptOutOfBoundsChildEvents();
    }

    @Override // androidx.compose.ui.node.t1
    public final boolean G0() {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.input.pointer.u) oVar).getPointerInputFilter().getShareWithSiblings();
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        androidx.compose.ui.semantics.n nVarP = ((androidx.compose.ui.semantics.q) oVar).p();
        b0Var.getClass();
        androidx.compose.ui.semantics.n nVar = (androidx.compose.ui.semantics.n) b0Var;
        androidx.collection.p0 p0Var = nVar.f8241a;
        if (nVarP.f8242c) {
            nVar.f8242c = true;
        }
        if (nVarP.f8243d) {
            nVar.f8243d = true;
        }
        androidx.collection.p0 p0Var2 = nVarP.f8241a;
        Object[] objArr = p0Var2.b;
        Object[] objArr2 = p0Var2.f2183c;
        long[] jArr = p0Var2.f2182a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj = objArr[i5];
                        Object obj2 = objArr2[i5];
                        androidx.compose.ui.semantics.a0 a0Var = (androidx.compose.ui.semantics.a0) obj;
                        if (!p0Var.b(a0Var)) {
                            p0Var.m(a0Var, obj2);
                        } else if (obj2 instanceof androidx.compose.ui.semantics.a) {
                            Object objG = p0Var.g(a0Var);
                            objG.getClass();
                            androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) objG;
                            String str = aVar.f8214a;
                            if (str == null) {
                                str = ((androidx.compose.ui.semantics.a) obj2).f8214a;
                            }
                            kotlin.f fVar = aVar.b;
                            if (fVar == null) {
                                fVar = ((androidx.compose.ui.semantics.a) obj2).b;
                            }
                            p0Var.m(a0Var, new androidx.compose.ui.semantics.a(str, fVar));
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // androidx.compose.ui.modifier.d
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.o J() {
        return androidx.compose.ui.modifier.a.f7737c;
    }

    @Override // androidx.compose.ui.node.p
    public final void M0(g1 g1Var) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        androidx.activity.a.z(oVar);
        throw null;
    }

    @Override // androidx.compose.ui.focus.f
    public final void O(FocusStateImpl focusStateImpl) {
        androidx.compose.ui.o oVar = this.o;
        androidx.compose.ui.internal.a.c("onFocusEvent called on wrong node");
        androidx.activity.a.z(oVar);
        throw null;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        a1(true);
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        if (!this.n) {
            androidx.compose.ui.internal.a.c("unInitializeModifier called on unattached node");
        }
        if ((this.f7912c & 8) != 0) {
            ((androidx.compose.ui.platform.u) k.k(this)).B();
        }
    }

    @Override // androidx.compose.ui.node.v, androidx.compose.ui.node.x0
    public final void a(long j2) {
    }

    public final void a1(boolean z) {
        if (!this.n) {
            androidx.compose.ui.internal.a.c("initializeModifier called on unattached node");
        }
        androidx.compose.ui.o oVar = this.o;
        if ((this.f7912c & 4) != 0 && !z) {
            k.g(this, 2).o1();
        }
        if ((this.f7912c & 2) != 0) {
            Function1 function1 = d.f7788a;
            y1 y1Var = (y1) k.j(this).G.f7782f;
            y1Var.getClass();
            if (y1Var.o) {
                g1 g1Var = this.f7917h;
                g1Var.getClass();
                ((z) g1Var).K1(this);
                n1 n1Var = g1Var.O;
                if (n1Var != null) {
                    ((androidx.compose.ui.platform.o1) n1Var).c();
                }
            }
            if (!z) {
                k.g(this, 2).o1();
                k.j(this).E();
            }
        }
        if (oVar instanceof androidx.compose.ui.layout.v1) {
            ((androidx.compose.ui.layout.v1) oVar).g(k.j(this));
        }
        if ((this.f7912c & 16) != 0 && (oVar instanceof androidx.compose.ui.input.pointer.u)) {
            ((androidx.compose.ui.input.pointer.u) oVar).getPointerInputFilter().setLayoutCoordinates$ui(this.f7917h);
        }
        if ((this.f7912c & 8) != 0) {
            ((androidx.compose.ui.platform.u) k.k(this)).B();
        }
    }

    @Override // androidx.compose.ui.node.w
    public final int b(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.layout.j0) oVar).b(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.node.p1
    public final boolean b0() {
        return this.n;
    }

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        ((androidx.compose.ui.draw.g) oVar).c(h0Var);
    }

    @Override // androidx.compose.ui.node.w
    public final int d(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.layout.j0) oVar).d(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.node.w
    public final int e(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.layout.j0) oVar).e(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.focus.q
    public final void e0(androidx.compose.ui.focus.o oVar) {
        androidx.compose.ui.o oVar2 = this.o;
        androidx.compose.ui.internal.a.c("applyFocusProperties called on wrong node");
        androidx.activity.a.z(oVar2);
        throw null;
    }

    @Override // androidx.compose.ui.node.w
    public final int f(n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.layout.j0) oVar).f(n0Var, y0Var, i2);
    }

    @Override // androidx.compose.ui.node.i, androidx.compose.ui.node.t1
    public final void g() {
        if (this.o instanceof androidx.compose.ui.input.pointer.u) {
            k0();
        }
    }

    @Override // androidx.compose.ui.draw.b
    public final androidx.compose.ui.unit.d getDensity() {
        return k.j(this).z;
    }

    @Override // androidx.compose.ui.draw.b
    public final LayoutDirection getLayoutDirection() {
        return k.j(this).A;
    }

    @Override // androidx.compose.ui.draw.b
    public final long h() {
        return com.facebook.appevents.cloudbridge.c.g0(k.g(this, 128).f7712c);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.layout.j0) oVar).i(b1Var, y0Var, j2);
    }

    @Override // androidx.compose.ui.node.t1
    public final void k0() {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        ((androidx.compose.ui.input.pointer.u) oVar).getPointerInputFilter().onCancel();
    }

    @Override // androidx.compose.ui.node.o
    public final void m0() {
        k.f(this);
    }

    @Override // androidx.compose.ui.node.r1
    public final Object r0(androidx.compose.ui.unit.d dVar, Object obj) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        return ((androidx.compose.ui.layout.p1) oVar).h(dVar);
    }

    @Override // androidx.compose.ui.node.v
    public final void t(androidx.compose.ui.layout.c0 c0Var) {
    }

    public final String toString() {
        return this.o.toString();
    }

    @Override // androidx.compose.ui.node.t1
    public final void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        androidx.compose.ui.o oVar = this.o;
        oVar.getClass();
        ((androidx.compose.ui.input.pointer.u) oVar).getPointerInputFilter().mo7onPointerEventH0pRuoY(jVar, pointerEventPass, j2);
    }
}
