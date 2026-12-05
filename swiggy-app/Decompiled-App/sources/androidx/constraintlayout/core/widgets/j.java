package androidx.constraintlayout.core.widgets;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j extends e {
    public float u0 = -1.0f;
    public int v0 = -1;
    public int w0 = -1;
    public c x0 = this.K;
    public int y0 = 0;
    public boolean z0;

    public j() {
        this.S.clear();
        this.S.add(this.x0);
        int length = this.R.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.R[i2] = this.x0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final boolean C() {
        return this.z0;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final boolean D() {
        return this.z0;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void U(androidx.constraintlayout.core.c cVar, boolean z) {
        if (this.V == null) {
            return;
        }
        c cVar2 = this.x0;
        cVar.getClass();
        int iN = androidx.constraintlayout.core.c.n(cVar2);
        if (this.y0 == 1) {
            this.a0 = iN;
            this.b0 = 0;
            N(this.V.m());
            S(0);
            return;
        }
        this.a0 = 0;
        this.b0 = iN;
        S(this.V.s());
        N(0);
    }

    public final void V(int i2) {
        this.x0.l(i2);
        this.z0 = true;
    }

    public final void W(int i2) {
        if (this.y0 == i2) {
            return;
        }
        this.y0 = i2;
        ArrayList arrayList = this.S;
        arrayList.clear();
        if (this.y0 == 1) {
            this.x0 = this.J;
        } else {
            this.x0 = this.K;
        }
        arrayList.add(this.x0);
        c[] cVarArr = this.R;
        int length = cVarArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            cVarArr[i3] = this.x0;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void c(androidx.constraintlayout.core.c cVar, boolean z) {
        f fVar = (f) this.V;
        if (fVar == null) {
            return;
        }
        Object objK = fVar.k(ConstraintAnchor$Type.LEFT);
        Object objK2 = fVar.k(ConstraintAnchor$Type.RIGHT);
        e eVar = this.V;
        boolean z2 = eVar != null && eVar.U[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (this.y0 == 0) {
            objK = fVar.k(ConstraintAnchor$Type.TOP);
            objK2 = fVar.k(ConstraintAnchor$Type.BOTTOM);
            e eVar2 = this.V;
            z2 = eVar2 != null && eVar2.U[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.z0) {
            c cVar2 = this.x0;
            if (cVar2.f9165c) {
                androidx.constraintlayout.core.g gVarK = cVar.k(cVar2);
                cVar.d(gVarK, this.x0.d());
                if (this.v0 != -1) {
                    if (z2) {
                        cVar.f(cVar.k(objK2), gVarK, 0, 5);
                    }
                } else if (this.w0 != -1 && z2) {
                    androidx.constraintlayout.core.g gVarK2 = cVar.k(objK2);
                    cVar.f(gVarK, cVar.k(objK), 0, 5);
                    cVar.f(gVarK2, gVarK, 0, 5);
                }
                this.z0 = false;
                return;
            }
        }
        if (this.v0 != -1) {
            androidx.constraintlayout.core.g gVarK3 = cVar.k(this.x0);
            cVar.e(gVarK3, cVar.k(objK), this.v0, 8);
            if (z2) {
                cVar.f(cVar.k(objK2), gVarK3, 0, 5);
                return;
            }
            return;
        }
        if (this.w0 != -1) {
            androidx.constraintlayout.core.g gVarK4 = cVar.k(this.x0);
            androidx.constraintlayout.core.g gVarK5 = cVar.k(objK2);
            cVar.e(gVarK4, gVarK5, -this.w0, 8);
            if (z2) {
                cVar.f(gVarK4, cVar.k(objK), 0, 5);
                cVar.f(gVarK5, gVarK4, 0, 5);
                return;
            }
            return;
        }
        if (this.u0 != -1.0f) {
            androidx.constraintlayout.core.g gVarK6 = cVar.k(this.x0);
            androidx.constraintlayout.core.g gVarK7 = cVar.k(objK2);
            float f2 = this.u0;
            androidx.constraintlayout.core.b bVarL = cVar.l();
            bVarL.f8974d.g(gVarK6, -1.0f);
            bVarL.f8974d.g(gVarK7, f2);
            cVar.c(bVarL);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final boolean d() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void h(e eVar, HashMap map) {
        super.h(eVar, map);
        j jVar = (j) eVar;
        this.u0 = jVar.u0;
        this.v0 = jVar.v0;
        this.w0 = jVar.w0;
        W(jVar.y0);
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final c k(ConstraintAnchor$Type constraintAnchor$Type) {
        int i2 = i.f9197a[constraintAnchor$Type.ordinal()];
        if (i2 == 1 || i2 == 2) {
            if (this.y0 == 1) {
                return this.x0;
            }
            return null;
        }
        if ((i2 == 3 || i2 == 4) && this.y0 == 0) {
            return this.x0;
        }
        return null;
    }
}
