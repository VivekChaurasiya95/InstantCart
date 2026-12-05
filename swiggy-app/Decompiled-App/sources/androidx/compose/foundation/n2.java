package androidx.compose.foundation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n2 extends androidx.compose.ui.node.j implements androidx.compose.ui.node.h, androidx.compose.ui.node.j1 {
    public f A;
    public e B;
    public boolean C;
    public androidx.compose.foundation.gestures.f1 q;
    public Orientation r;
    public boolean s;
    public androidx.compose.foundation.gestures.c0 t;
    public androidx.compose.foundation.interaction.l u;
    public androidx.compose.foundation.gestures.c v;
    public boolean w;
    public e x;
    public androidx.compose.foundation.gestures.e1 y;
    public androidx.compose.ui.node.i z;

    @Override // androidx.compose.ui.node.i
    public final void H() {
        boolean zE1 = e1();
        if (this.C != zE1) {
            this.C = zE1;
            androidx.compose.foundation.gestures.f1 f1Var = this.q;
            Orientation orientation = this.r;
            boolean z = this.w;
            e eVar = z ? this.B : this.x;
            f1(eVar, this.v, this.t, orientation, f1Var, this.u, z, this.s);
        }
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        f fVar = (f) androidx.compose.ui.node.c0.a(this, w1.f5319a);
        if (Intrinsics.e(fVar, this.A)) {
            return;
        }
        this.A = fVar;
        this.B = null;
        androidx.compose.ui.node.i iVar = this.z;
        if (iVar != null) {
            b1(iVar);
        }
        this.z = null;
        d1();
        androidx.compose.foundation.gestures.e1 e1Var = this.y;
        if (e1Var != null) {
            androidx.compose.foundation.gestures.f1 f1Var = this.q;
            Orientation orientation = this.r;
            e eVar = this.w ? this.B : this.x;
            e1Var.v1(eVar, this.v, this.t, orientation, f1Var, this.u, this.s, this.C);
        }
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        this.C = e1();
        d1();
        if (this.y == null) {
            androidx.compose.foundation.gestures.f1 f1Var = this.q;
            e eVar = this.w ? this.B : this.x;
            androidx.compose.foundation.gestures.e1 e1Var = new androidx.compose.foundation.gestures.e1(eVar, this.v, this.t, this.r, f1Var, this.u, this.s, this.C);
            a1(e1Var);
            this.y = e1Var;
        }
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        androidx.compose.ui.node.i iVar = this.z;
        if (iVar != null) {
            b1(iVar);
        }
    }

    public final void d1() {
        androidx.compose.ui.node.i iVar = this.z;
        if (iVar != null) {
            if (((androidx.compose.ui.p) iVar).f7911a.n) {
                return;
            }
            a1(iVar);
            return;
        }
        if (this.w) {
            androidx.compose.ui.node.c0.g(this, new androidx.activity.e(this, 5));
        }
        e eVar = this.w ? this.B : this.x;
        if (eVar != null) {
            androidx.compose.ui.node.j jVar = eVar.f3029i;
            if (jVar.f7911a.n) {
                return;
            }
            a1(jVar);
            this.z = jVar;
        }
    }

    public final boolean e1() {
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        if (this.n) {
            layoutDirection = androidx.compose.ui.node.k.j(this).A;
        }
        return layoutDirection != LayoutDirection.Rtl || this.r == Orientation.Vertical;
    }

    public final void f1(e eVar, androidx.compose.foundation.gestures.c cVar, androidx.compose.foundation.gestures.c0 c0Var, Orientation orientation, androidx.compose.foundation.gestures.f1 f1Var, androidx.compose.foundation.interaction.l lVar, boolean z, boolean z2) {
        boolean z3;
        this.q = f1Var;
        this.r = orientation;
        boolean z4 = true;
        if (this.w != z) {
            this.w = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (Intrinsics.e(this.x, eVar)) {
            z4 = false;
        } else {
            this.x = eVar;
        }
        if (z3 || (z4 && !z)) {
            androidx.compose.ui.node.i iVar = this.z;
            if (iVar != null) {
                b1(iVar);
            }
            this.z = null;
            d1();
        }
        this.s = z2;
        this.t = c0Var;
        this.u = lVar;
        this.v = cVar;
        boolean zE1 = e1();
        this.C = zE1;
        androidx.compose.foundation.gestures.e1 e1Var = this.y;
        if (e1Var != null) {
            e1Var.v1(this.w ? this.B : this.x, cVar, c0Var, orientation, f1Var, lVar, z2, zE1);
        }
    }
}
