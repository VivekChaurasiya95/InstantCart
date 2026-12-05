package androidx.constraintlayout.core.widgets;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends k {
    public int w0 = 0;
    public boolean x0 = true;
    public int y0 = 0;
    public boolean z0 = false;

    @Override // androidx.constraintlayout.core.widgets.e
    public final boolean C() {
        return this.z0;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final boolean D() {
        return this.z0;
    }

    public final boolean Y() {
        int i2;
        int i3;
        int i4;
        boolean z = true;
        int i5 = 0;
        while (true) {
            i2 = this.v0;
            if (i5 >= i2) {
                break;
            }
            e eVar = this.u0[i5];
            if ((this.x0 || eVar.d()) && ((((i3 = this.w0) == 0 || i3 == 1) && !eVar.C()) || (((i4 = this.w0) == 2 || i4 == 3) && !eVar.D()))) {
                z = false;
            }
            i5++;
        }
        if (!z || i2 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.v0; i6++) {
            e eVar2 = this.u0[i6];
            if (this.x0 || eVar2.d()) {
                if (!z2) {
                    int i7 = this.w0;
                    if (i7 == 0) {
                        iMax = eVar2.k(ConstraintAnchor$Type.LEFT).d();
                    } else if (i7 == 1) {
                        iMax = eVar2.k(ConstraintAnchor$Type.RIGHT).d();
                    } else if (i7 == 2) {
                        iMax = eVar2.k(ConstraintAnchor$Type.TOP).d();
                    } else if (i7 == 3) {
                        iMax = eVar2.k(ConstraintAnchor$Type.BOTTOM).d();
                    }
                    z2 = true;
                }
                int i8 = this.w0;
                if (i8 == 0) {
                    iMax = Math.min(iMax, eVar2.k(ConstraintAnchor$Type.LEFT).d());
                } else if (i8 == 1) {
                    iMax = Math.max(iMax, eVar2.k(ConstraintAnchor$Type.RIGHT).d());
                } else if (i8 == 2) {
                    iMax = Math.min(iMax, eVar2.k(ConstraintAnchor$Type.TOP).d());
                } else if (i8 == 3) {
                    iMax = Math.max(iMax, eVar2.k(ConstraintAnchor$Type.BOTTOM).d());
                }
            }
        }
        int i9 = iMax + this.y0;
        int i10 = this.w0;
        if (i10 == 0 || i10 == 1) {
            L(i9, i9);
        } else {
            M(i9, i9);
        }
        this.z0 = true;
        return true;
    }

    public final int Z() {
        int i2 = this.w0;
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        return (i2 == 2 || i2 == 3) ? 1 : -1;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void c(androidx.constraintlayout.core.c cVar, boolean z) {
        boolean z2;
        int i2;
        int i3;
        c[] cVarArr = this.R;
        c cVar2 = this.J;
        cVarArr[0] = cVar2;
        int i4 = 2;
        c cVar3 = this.K;
        cVarArr[2] = cVar3;
        c cVar4 = this.L;
        cVarArr[1] = cVar4;
        c cVar5 = this.M;
        cVarArr[3] = cVar5;
        for (c cVar6 : cVarArr) {
            cVar6.f9171i = cVar.k(cVar6);
        }
        int i5 = this.w0;
        if (i5 < 0 || i5 >= 4) {
            return;
        }
        c cVar7 = cVarArr[i5];
        if (!this.z0) {
            Y();
        }
        if (this.z0) {
            this.z0 = false;
            int i6 = this.w0;
            if (i6 == 0 || i6 == 1) {
                cVar.d(cVar2.f9171i, this.a0);
                cVar.d(cVar4.f9171i, this.a0);
                return;
            } else {
                if (i6 == 2 || i6 == 3) {
                    cVar.d(cVar3.f9171i, this.b0);
                    cVar.d(cVar5.f9171i, this.b0);
                    return;
                }
                return;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= this.v0) {
                z2 = false;
                break;
            }
            e eVar = this.u0[i7];
            if ((this.x0 || eVar.d()) && ((((i3 = this.w0) == 0 || i3 == 1) && eVar.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.J.f9168f != null && eVar.L.f9168f != null) || ((i3 == 2 || i3 == 3) && eVar.U[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && eVar.K.f9168f != null && eVar.M.f9168f != null))) {
                z2 = true;
                break;
            }
            i7++;
        }
        boolean z3 = cVar2.g() || cVar4.g();
        boolean z4 = cVar3.g() || cVar5.g();
        int i8 = !(!z2 && (((i2 = this.w0) == 0 && z3) || ((i2 == 2 && z4) || ((i2 == 1 && z3) || (i2 == 3 && z4))))) ? 4 : 5;
        int i9 = 0;
        while (i9 < this.v0) {
            e eVar2 = this.u0[i9];
            if (this.x0 || eVar2.d()) {
                androidx.constraintlayout.core.g gVarK = cVar.k(eVar2.R[this.w0]);
                c[] cVarArr2 = eVar2.R;
                int i10 = this.w0;
                c cVar8 = cVarArr2[i10];
                cVar8.f9171i = gVarK;
                c cVar9 = cVar8.f9168f;
                int i11 = (cVar9 == null || cVar9.f9166d != this) ? 0 : cVar8.f9169g;
                if (i10 == 0 || i10 == i4) {
                    androidx.constraintlayout.core.g gVar = cVar7.f9171i;
                    int i12 = this.y0 - i11;
                    androidx.constraintlayout.core.b bVarL = cVar.l();
                    androidx.constraintlayout.core.g gVarM = cVar.m();
                    gVarM.f8994d = 0;
                    bVarL.c(gVar, gVarK, gVarM, i12);
                    cVar.c(bVarL);
                } else {
                    androidx.constraintlayout.core.g gVar2 = cVar7.f9171i;
                    int i13 = this.y0 + i11;
                    androidx.constraintlayout.core.b bVarL2 = cVar.l();
                    androidx.constraintlayout.core.g gVarM2 = cVar.m();
                    gVarM2.f8994d = 0;
                    bVarL2.b(gVar2, gVarK, gVarM2, i13);
                    cVar.c(bVarL2);
                }
                cVar.e(cVar7.f9171i, gVarK, this.y0 + i11, i8);
            }
            i9++;
            i4 = 2;
        }
        int i14 = this.w0;
        if (i14 == 0) {
            cVar.e(cVar4.f9171i, cVar2.f9171i, 0, 8);
            cVar.e(cVar2.f9171i, this.V.L.f9171i, 0, 4);
            cVar.e(cVar2.f9171i, this.V.J.f9171i, 0, 0);
            return;
        }
        if (i14 == 1) {
            cVar.e(cVar2.f9171i, cVar4.f9171i, 0, 8);
            cVar.e(cVar2.f9171i, this.V.J.f9171i, 0, 4);
            cVar.e(cVar2.f9171i, this.V.L.f9171i, 0, 0);
        } else if (i14 == 2) {
            cVar.e(cVar5.f9171i, cVar3.f9171i, 0, 8);
            cVar.e(cVar3.f9171i, this.V.M.f9171i, 0, 4);
            cVar.e(cVar3.f9171i, this.V.K.f9171i, 0, 0);
        } else if (i14 == 3) {
            cVar.e(cVar3.f9171i, cVar5.f9171i, 0, 8);
            cVar.e(cVar3.f9171i, this.V.K.f9171i, 0, 4);
            cVar.e(cVar3.f9171i, this.V.M.f9171i, 0, 0);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final boolean d() {
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.k, androidx.constraintlayout.core.widgets.e
    public final void h(e eVar, HashMap map) {
        super.h(eVar, map);
        a aVar = (a) eVar;
        this.w0 = aVar.w0;
        this.x0 = aVar.x0;
        this.y0 = aVar.y0;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final String toString() {
        String strV = androidx.camera.camera2.internal.l.v(new StringBuilder("[Barrier] "), this.k0, " {");
        for (int i2 = 0; i2 < this.v0; i2++) {
            e eVar = this.u0[i2];
            if (i2 > 0) {
                strV = strV.concat(", ");
            }
            StringBuilder sbY = androidx.camera.camera2.internal.l.y(strV);
            sbY.append(eVar.k0);
            strV = sbY.toString();
        }
        return strV.concat("}");
    }
}
