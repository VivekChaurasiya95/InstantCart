package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.compose.foundation.p1;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.n0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements j0 {
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f25486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f25487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f25488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f25489f;

    public f(Float f2, Float f3, Float f4, Float f5, Float f6) {
        this.b = f2;
        this.f25486c = f3;
        this.f25487d = f4;
        this.f25488e = f5;
        this.f25489f = f6;
    }

    public final int a(n0 n0Var, int i2, int i3) {
        Float f2 = this.f25486c;
        if (f2 != null) {
            return (int) (n0Var.l0() * f2.floatValue());
        }
        Float f3 = this.f25489f;
        if (f3 != null && i3 != Integer.MAX_VALUE && i3 > 0) {
            return (int) (i3 / f3.floatValue());
        }
        Float f4 = this.f25488e;
        if (f4 == null) {
            return i2;
        }
        return Math.max(i2, (int) (n0Var.l0() * f4.floatValue()));
    }

    @Override // androidx.compose.ui.layout.j0
    public final int b(n0 n0Var, y0 y0Var, int i2) {
        y0Var.getClass();
        return q(n0Var, y0Var.H(i2), i2);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int d(n0 n0Var, y0 y0Var, int i2) {
        y0Var.getClass();
        return a(n0Var, y0Var.y(i2), i2);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int e(n0 n0Var, y0 y0Var, int i2) {
        y0Var.getClass();
        return a(n0Var, y0Var.b(i2), i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f25486c, fVar.f25486c) && Intrinsics.e(this.f25487d, fVar.f25487d) && Intrinsics.e(this.f25488e, fVar.f25488e) && Intrinsics.e(this.f25489f, fVar.f25489f);
    }

    @Override // androidx.compose.ui.layout.j0
    public final int f(n0 n0Var, y0 y0Var, int i2) {
        y0Var.getClass();
        return q(n0Var, y0Var.O(i2), i2);
    }

    public final int hashCode() {
        Float f2 = this.b;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.f25486c;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f25487d;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.f25488e;
        int iHashCode4 = (iHashCode3 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.f25489f;
        return iHashCode4 + (f6 != null ? f6.hashCode() : 0);
    }

    @Override // androidx.compose.ui.layout.j0
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        long jB;
        y0Var.getClass();
        Float f2 = this.b;
        if (f2 != null) {
            int iG = androidx.compose.ui.unit.c.g((int) (b1Var.l0() * f2.floatValue()), j2);
            jB = androidx.compose.ui.unit.b.b(j2, iG, iG, 0, 0, 12);
        } else {
            jB = j2;
        }
        Float f3 = this.f25486c;
        if (f3 != null) {
            int iF = androidx.compose.ui.unit.c.f((int) (b1Var.l0() * f3.floatValue()), j2);
            jB = androidx.compose.ui.unit.b.b(jB, 0, 0, iF, iF, 3);
        }
        long jB2 = jB;
        Float f4 = this.f25487d;
        if (f4 != null) {
            jB2 = androidx.compose.ui.unit.b.b(jB2, Math.max(androidx.compose.ui.unit.b.k(jB2), androidx.compose.ui.unit.c.g((int) (b1Var.l0() * f4.floatValue()), j2)), 0, 0, 0, 14);
        }
        long jB3 = jB2;
        Float f5 = this.f25488e;
        if (f5 != null) {
            jB3 = androidx.compose.ui.unit.b.b(jB3, 0, 0, Math.max(androidx.compose.ui.unit.b.j(jB3), androidx.compose.ui.unit.c.f((int) (b1Var.l0() * f5.floatValue()), j2)), 0, 11);
        }
        Float f6 = this.f25489f;
        if (f6 != null) {
            float fFloatValue = f6.floatValue();
            if (androidx.compose.ui.unit.b.g(jB3) && !androidx.compose.ui.unit.b.f(jB3)) {
                int iF2 = androidx.compose.ui.unit.c.f((int) (androidx.compose.ui.unit.b.i(jB3) / fFloatValue), j2);
                jB3 = androidx.compose.ui.unit.b.b(jB3, 0, 0, iF2, iF2, 3);
            } else if (!androidx.compose.ui.unit.b.f(jB3) || androidx.compose.ui.unit.b.g(jB3)) {
                jB3 = jB3;
            } else {
                int iG2 = androidx.compose.ui.unit.c.g((int) (androidx.compose.ui.unit.b.h(jB3) * fFloatValue), j2);
                jB3 = androidx.compose.ui.unit.b.b(jB3, iG2, iG2, 0, 0, 12);
            }
        }
        t1 t1VarR = y0Var.R(jB3);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new p1(t1VarR, 8));
    }

    public final int q(n0 n0Var, int i2, int i3) {
        Float f2 = this.b;
        if (f2 != null) {
            return (int) (n0Var.l0() * f2.floatValue());
        }
        Float f3 = this.f25489f;
        if (f3 != null && i3 != Integer.MAX_VALUE && i3 > 0) {
            return (int) (f3.floatValue() * i3);
        }
        Float f4 = this.f25487d;
        if (f4 == null) {
            return i2;
        }
        return Math.max(i2, (int) (n0Var.l0() * f4.floatValue()));
    }

    public final String toString() {
        return "ViewAlignedSizeModifier(widthDp=" + this.b + ", heightDp=" + this.f25486c + ", minWidthDp=" + this.f25487d + ", minHeightDp=" + this.f25488e + ", aspectRatio=" + this.f25489f + ")";
    }
}
