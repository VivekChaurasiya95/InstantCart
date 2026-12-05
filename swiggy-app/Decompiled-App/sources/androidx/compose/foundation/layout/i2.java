package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class i2 implements androidx.compose.ui.layout.z0, e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3583a;
    public final androidx.compose.ui.f b;

    public i2(g gVar, androidx.compose.ui.f fVar) {
        this.f3583a = gVar;
        this.b = fVar;
    }

    @Override // androidx.compose.foundation.layout.e2
    public final void c(int i2, int[] iArr, int[] iArr2, androidx.compose.ui.layout.b1 b1Var) {
        this.f3583a.z(b1Var, i2, iArr, b1Var.getLayoutDirection(), iArr2);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final long e(int i2, int i3, int i4, boolean z) {
        return !z ? androidx.compose.ui.unit.c.a(i2, i3, 0, i4) : com.facebook.appevents.f.r(i2, i3, 0, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return Intrinsics.e(this.f3583a, i2Var.f3583a) && Intrinsics.e(this.b, i2Var.b);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final androidx.compose.ui.layout.a1 f(androidx.compose.ui.layout.t1[] t1VarArr, androidx.compose.ui.layout.b1 b1Var, int i2, int[] iArr, int i3, int i4, int[] iArr2, int i5, int i6, int i7) {
        return b1Var.c0(i3, i4, kotlin.collections.p0.c(), new h2(t1VarArr, this, i4, i2, iArr));
    }

    @Override // androidx.compose.foundation.layout.e2
    public final int g(androidx.compose.ui.layout.t1 t1Var) {
        return t1Var.f7711a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3583a.hashCode() * 31);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final int i(androidx.compose.ui.layout.t1 t1Var) {
        return t1Var.b;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return z2.d(i2, wVar.S(this.f3583a.e()), list);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return z2.e(i2, wVar.S(this.f3583a.e()), list);
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        return k.i(this, androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.h(j2), b1Var.S(this.f3583a.e()), b1Var, list, new androidx.compose.ui.layout.t1[list.size()], 0, list.size(), null, 0);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return z2.f(i2, wVar.S(this.f3583a.e()), list);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return z2.g(i2, wVar.S(this.f3583a.e()), list);
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f3583a + ", verticalAlignment=" + this.b + ')';
    }
}
