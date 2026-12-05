package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 implements e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3683a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g0 f3685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final w0 f3687f;

    public y0(g gVar, j jVar, float f2, g0 g0Var, float f3, w0 w0Var) {
        this.f3683a = gVar;
        this.b = jVar;
        this.f3684c = f2;
        this.f3685d = g0Var;
        this.f3686e = f3;
        this.f3687f = w0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r18v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.foundation.layout.q0] */
    public static int a(List list, int i2, int i3, int i4, w0 w0Var) {
        long jA;
        int i5 = 0;
        if (list.isEmpty()) {
            jA = androidx.collection.n.a(0, 0);
        } else {
            int i6 = Integer.MAX_VALUE;
            ?? q0Var = new q0(w0Var, androidx.compose.ui.unit.c.a(0, i2, 0, Integer.MAX_VALUE), i3, i4);
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) CollectionsKt.W(0, list);
            int iY = y0Var != null ? y0Var.y(i2) : 0;
            int iH = y0Var != null ? y0Var.H(iY) : 0;
            boolean z = true;
            if (list.size() <= 1) {
                z = false;
            }
            int i7 = 0;
            if (q0Var.b(z, 0, androidx.collection.n.a(i2, Integer.MAX_VALUE), y0Var == null ? null : new androidx.collection.n(androidx.collection.n.a(iH, iY)), 0, 0, 0, false, false).b) {
                androidx.collection.n nVarA = w0Var.a(0, 0, y0Var != null);
                jA = androidx.collection.n.a(nVarA != null ? (int) (nVarA.f2172a & 4294967295L) : 0, 0);
            } else {
                int size = list.size();
                int i8 = i2;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i9 < size) {
                    int i14 = i8 - iH;
                    int i15 = i9 + 1;
                    int iMax = Math.max(i13, iY);
                    androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) CollectionsKt.W(i15, list);
                    int iY2 = y0Var2 != null ? y0Var2.y(i2) : i5;
                    int iH2 = y0Var2 != null ? y0Var2.H(iY2) + i3 : i5;
                    int i16 = i15 - i11;
                    ?? r18 = i9 + 2 < list.size() ? z : i5;
                    int i17 = i12;
                    int i18 = iY2;
                    int i19 = iH2;
                    androidx.camera.camera2.internal.compat.workaround.a aVarB = q0Var.b(r18, i16, androidx.collection.n.a(i14, i6), y0Var2 == null ? null : new androidx.collection.n(androidx.collection.n.a(iH2, iY2)), i17, i7, iMax, false, false);
                    if (aVarB.f1032a) {
                        int i20 = iMax + i4 + i7;
                        p0 p0VarA = q0Var.a(aVarB, y0Var2 != null, i17, i20, i14, i16);
                        int i21 = i19 - i3;
                        i12 = i17 + 1;
                        if (aVarB.b) {
                            if (p0VarA != null) {
                                long j2 = p0VarA.f3616a;
                                if (!p0VarA.b) {
                                    i20 += ((int) (j2 & 4294967295L)) + i4;
                                }
                            }
                            i7 = i20;
                            i10 = i15;
                            break;
                        }
                        i11 = i15;
                        i7 = i20;
                        iH = i21;
                        i13 = 0;
                        i8 = i2;
                    } else {
                        iH = i19;
                        i8 = i14;
                        i12 = i17;
                        i13 = iMax;
                    }
                    i9 = i15;
                    i10 = i9;
                    iY = i18;
                    i6 = Integer.MAX_VALUE;
                    i5 = 0;
                    z = true;
                }
                jA = androidx.collection.n.a(i7 - i4, i10);
            }
        }
        return (int) (jA >> 32);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final void c(int i2, int[] iArr, int[] iArr2, androidx.compose.ui.layout.b1 b1Var) {
        this.f3683a.z(b1Var, i2, iArr, b1Var.getLayoutDirection(), iArr2);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final long e(int i2, int i3, int i4, boolean z) {
        i2 i2Var = g2.f3570a;
        return !z ? androidx.compose.ui.unit.c.a(i2, i3, 0, i4) : com.facebook.appevents.f.r(i2, i3, 0, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return this.f3683a.equals(y0Var.f3683a) && this.b.equals(y0Var.b) && androidx.compose.ui.unit.g.c(this.f3684c, y0Var.f3684c) && this.f3685d.equals(y0Var.f3685d) && androidx.compose.ui.unit.g.c(this.f3686e, y0Var.f3686e) && Intrinsics.e(this.f3687f, y0Var.f3687f);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final androidx.compose.ui.layout.a1 f(final androidx.compose.ui.layout.t1[] t1VarArr, androidx.compose.ui.layout.b1 b1Var, final int i2, final int[] iArr, int i3, final int i4, final int[] iArr2, final int i5, final int i6, final int i7) {
        final LayoutDirection layoutDirection = LayoutDirection.Ltr;
        return b1Var.c0(i3, i4, kotlin.collections.p0.c(), new Function1() { // from class: androidx.compose.foundation.layout.x0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                k kVar;
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                int[] iArr3 = iArr2;
                int i8 = iArr3 != null ? iArr3[i5] : 0;
                int i9 = i6;
                for (int i10 = i9; i10 < i7; i10++) {
                    androidx.compose.ui.layout.t1 t1Var = t1VarArr[i10];
                    t1Var.getClass();
                    Object objM = t1Var.m();
                    f2 f2Var = objM instanceof f2 ? (f2) objM : null;
                    if (f2Var == null || (kVar = f2Var.f3568c) == null) {
                        kVar = this.f3685d;
                    }
                    s1Var.f(t1Var, iArr[i10 - i9], kVar.e(i4, t1Var.k0(), layoutDirection, t1Var, i2) + i8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.foundation.layout.e2
    public final int g(androidx.compose.ui.layout.t1 t1Var) {
        return t1Var.m0();
    }

    public final int hashCode() {
        return this.f3687f.hashCode() + androidx.camera.camera2.internal.l.b(Integer.MAX_VALUE, androidx.camera.camera2.internal.l.b(Integer.MAX_VALUE, androidx.appcompat.widget.a1.c(this.f3686e, (this.f3685d.hashCode() + androidx.appcompat.widget.a1.c(this.f3684c, (this.b.hashCode() + ((this.f3683a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final int i(androidx.compose.ui.layout.t1 t1Var) {
        return t1Var.k0();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f3683a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + ((Object) androidx.compose.ui.unit.g.d(this.f3684c)) + ", crossAxisAlignment=" + this.f3685d + ", crossAxisArrangementSpacing=" + ((Object) androidx.compose.ui.unit.g.d(this.f3686e)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f3687f + ')';
    }
}
