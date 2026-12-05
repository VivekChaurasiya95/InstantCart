package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.s2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 extends androidx.compose.ui.p implements androidx.compose.ui.node.w, androidx.compose.ui.node.x1 {
    public l2 o;
    public boolean p;

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.semantics.y.q(b0Var);
        final int i2 = 0;
        final int i3 = 1;
        androidx.compose.ui.semantics.l lVar = new androidx.compose.ui.semantics.l(new Function0(this) { // from class: androidx.compose.foundation.h2
            public final /* synthetic */ i2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iG;
                int i4 = i2;
                i2 i2Var = this.b;
                switch (i4) {
                    case 0:
                        iG = i2Var.o.g();
                        break;
                    default:
                        iG = i2Var.o.f();
                        break;
                }
                return Float.valueOf(iG);
            }
        }, new Function0(this) { // from class: androidx.compose.foundation.h2
            public final /* synthetic */ i2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iG;
                int i4 = i3;
                i2 i2Var = this.b;
                switch (i4) {
                    case 0:
                        iG = i2Var.o.g();
                        break;
                    default:
                        iG = i2Var.o.f();
                        break;
                }
                return Float.valueOf(iG);
            }
        });
        if (this.p) {
            androidx.compose.ui.semantics.a0 a0Var = androidx.compose.ui.semantics.w.w;
            kotlin.reflect.k kVar = androidx.compose.ui.semantics.y.f8268a[13];
            b0Var.a(a0Var, lVar);
        } else {
            androidx.compose.ui.semantics.a0 a0Var2 = androidx.compose.ui.semantics.w.v;
            kotlin.reflect.k kVar2 = androidx.compose.ui.semantics.y.f8268a[12];
            b0Var.a(a0Var2, lVar);
        }
    }

    @Override // androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        if (this.p) {
            i2 = Integer.MAX_VALUE;
        }
        return y0Var.H(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        if (!this.p) {
            i2 = Integer.MAX_VALUE;
        }
        return y0Var.y(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        if (!this.p) {
            i2 = Integer.MAX_VALUE;
        }
        return y0Var.b(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        if (this.p) {
            i2 = Integer.MAX_VALUE;
        }
        return y0Var.O(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        t.c(j2, this.p ? Orientation.Vertical : Orientation.Horizontal);
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, this.p ? androidx.compose.ui.unit.b.i(j2) : Integer.MAX_VALUE, 0, this.p ? Integer.MAX_VALUE : androidx.compose.ui.unit.b.h(j2), 5));
        int i2 = t1VarR.f7711a;
        int i3 = androidx.compose.ui.unit.b.i(j2);
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = t1VarR.b;
        int iH = androidx.compose.ui.unit.b.h(j2);
        if (i4 > iH) {
            i4 = iH;
        }
        int i5 = t1VarR.b - i4;
        int i6 = t1VarR.f7711a - i2;
        if (!this.p) {
            i5 = i6;
        }
        l2 l2Var = this.o;
        ((s2) l2Var.f3532e).j(i5);
        androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
        Function1 function1E = fVarD != null ? fVarD.e() : null;
        androidx.compose.runtime.snapshots.f fVarG = androidx.compose.runtime.snapshots.q.g(fVarD);
        try {
            if (l2Var.g() > i5) {
                ((s2) l2Var.f3529a).j(i5);
            }
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            ((s2) this.o.b).j(this.p ? i4 : i2);
            ((s2) this.o.f3530c).j(this.p ? t1VarR.b : t1VarR.f7711a);
            return b1Var.c0(i2, i4, kotlin.collections.p0.c(), new g2(this, i5, t1VarR, 0));
        } catch (Throwable th) {
            androidx.compose.runtime.snapshots.q.j(fVarD, fVarG, function1E);
            throw th;
        }
    }
}
