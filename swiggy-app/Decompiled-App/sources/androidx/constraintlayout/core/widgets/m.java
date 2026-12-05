package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends n {
    @Override // androidx.constraintlayout.core.widgets.n
    public final void Y(int i2, int i3, int i4, int i5) {
        int iS = this.A0 + this.B0;
        int iM = this.w0 + this.x0;
        if (this.v0 > 0) {
            iS += this.u0[0].s();
            iM += this.u0[0].m();
        }
        int iMax = Math.max(this.d0, iS);
        int iMax2 = Math.max(this.e0, iM);
        if (i2 != 1073741824) {
            if (i2 == Integer.MIN_VALUE) {
                i3 = Math.min(iMax, i3);
            } else {
                i3 = i2 == 0 ? iMax : 0;
            }
        }
        if (i4 != 1073741824) {
            if (i4 == Integer.MIN_VALUE) {
                i5 = Math.min(iMax2, i5);
            } else {
                i5 = i4 == 0 ? iMax2 : 0;
            }
        }
        this.D0 = i3;
        this.E0 = i5;
        S(i3);
        N(i5);
        this.C0 = this.v0 > 0;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public final void c(androidx.constraintlayout.core.c cVar, boolean z) {
        super.c(cVar, z);
        if (this.v0 > 0) {
            e eVar = this.u0[0];
            eVar.F();
            eVar.g0 = 0.5f;
            eVar.f0 = 0.5f;
            ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.LEFT;
            eVar.f(constraintAnchor$Type, this, constraintAnchor$Type, 0);
            ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.RIGHT;
            eVar.f(constraintAnchor$Type2, this, constraintAnchor$Type2, 0);
            ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.TOP;
            eVar.f(constraintAnchor$Type3, this, constraintAnchor$Type3, 0);
            ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.BOTTOM;
            eVar.f(constraintAnchor$Type4, this, constraintAnchor$Type4, 0);
        }
    }
}
