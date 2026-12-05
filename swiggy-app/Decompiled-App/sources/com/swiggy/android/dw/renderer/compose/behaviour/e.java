package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.appcompat.widget.a1;
import androidx.compose.material.w3;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import defpackage.w;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements j0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f25484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25485e;

    public e(float f2, float f3, float f4, float f5) {
        this.b = f2;
        this.f25483c = f3;
        this.f25484d = f4;
        this.f25485e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.b, eVar.b) == 0 && Float.compare(this.f25483c, eVar.f25483c) == 0 && Float.compare(this.f25484d, eVar.f25484d) == 0 && Float.compare(this.f25485e, eVar.f25485e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25485e) + a1.c(this.f25484d, a1.c(this.f25483c, Float.hashCode(this.b) * 31, 31), 31);
    }

    @Override // androidx.compose.ui.layout.j0
    public final androidx.compose.ui.layout.a1 i(b1 b1Var, y0 y0Var, long j2) {
        int i2;
        y0Var.getClass();
        int iL0 = (int) (b1Var.l0() * this.b);
        int iL1 = (int) (b1Var.l0() * this.f25483c);
        int iL2 = (int) (b1Var.l0() * this.f25484d);
        int i3 = iL0 + iL2;
        int iL3 = ((int) (b1Var.l0() * this.f25485e)) + iL1;
        int iK = androidx.compose.ui.unit.b.k(j2) - i3;
        if (iK < 0) {
            iK = 0;
        }
        int i4 = Integer.MAX_VALUE;
        if (androidx.compose.ui.unit.b.i(j2) == Integer.MAX_VALUE) {
            i2 = Integer.MAX_VALUE;
        } else {
            i2 = androidx.compose.ui.unit.b.i(j2) - i3;
            if (i2 < 0) {
                i2 = 0;
            }
        }
        int iJ = androidx.compose.ui.unit.b.j(j2) - iL3;
        if (iJ < 0) {
            iJ = 0;
        }
        if (androidx.compose.ui.unit.b.h(j2) != Integer.MAX_VALUE) {
            int iH = androidx.compose.ui.unit.b.h(j2) - iL3;
            i4 = iH >= 0 ? iH : 0;
        }
        t1 t1VarR = y0Var.R(androidx.compose.ui.unit.c.a(iK, i2, iJ, i4));
        return b1Var.c0(androidx.compose.ui.unit.c.g(t1VarR.f7711a + i3, j2), androidx.compose.ui.unit.c.f(t1VarR.b + iL3, j2), p0.c(), new w3(b1Var, t1VarR, iL0, iL1, iL2));
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("ViewAlignedPaddingModifier(startDp=", this.b, ", topDp=", this.f25483c, ", endDp="), this.f25484d, ", bottomDp=", this.f25485e, ")");
    }
}
