package androidx.compose.foundation.layout;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements androidx.compose.ui.layout.z0, e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3538a;
    public final androidx.compose.ui.e b;

    public a0(j jVar, androidx.compose.ui.e eVar) {
        this.f3538a = jVar;
        this.b = eVar;
    }

    @Override // androidx.compose.foundation.layout.e2
    public final void c(int i2, int[] iArr, int[] iArr2, androidx.compose.ui.layout.b1 b1Var) {
        this.f3538a.a(b1Var, i2, iArr, iArr2);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final long e(int i2, int i3, int i4, boolean z) {
        return !z ? androidx.compose.ui.unit.c.a(0, i4, i2, i3) : com.facebook.appevents.f.q(0, i4, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f3538a.equals(a0Var.f3538a) && this.b.equals(a0Var.b);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final androidx.compose.ui.layout.a1 f(androidx.compose.ui.layout.t1[] t1VarArr, androidx.compose.ui.layout.b1 b1Var, int i2, int[] iArr, int i3, int i4, int[] iArr2, int i5, int i6, int i7) {
        return b1Var.c0(i4, i3, kotlin.collections.p0.c(), new in.swiggy.android.menu.common.components.compose.e(t1VarArr, this, i4, i2, b1Var, iArr));
    }

    @Override // androidx.compose.foundation.layout.e2
    public final int g(androidx.compose.ui.layout.t1 t1Var) {
        return t1Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.f6936a) + (this.f3538a.hashCode() * 31);
    }

    @Override // androidx.compose.foundation.layout.e2
    public final int i(androidx.compose.ui.layout.t1 t1Var) {
        return t1Var.f7711a;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        int iS = wVar.S(this.f3538a.e());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i4);
            float fD = n1.d(n1.c(y0Var));
            int iB = y0Var.b(i2);
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i3 += iB;
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iB / fD));
            }
        }
        return ((list.size() - 1) * iS) + Math.round(iMax * f2) + i3;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        int iS = wVar.S(this.f3538a.e());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iS, i2);
        List list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i3);
            float fD = n1.d(n1.c(y0Var));
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int iMin2 = Math.min(y0Var.b(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, y0Var.O(iMin2));
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
            }
        }
        int iRound = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f2);
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(i4);
            float fD2 = n1.d(n1.c(y0Var2));
            if (fD2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                iMax = Math.max(iMax, y0Var2.O(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(androidx.compose.ui.layout.b1 b1Var, List list, long j2) {
        return k.i(this, androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.h(j2), androidx.compose.ui.unit.b.i(j2), b1Var.S(this.f3538a.e()), b1Var, list, new androidx.compose.ui.layout.t1[list.size()], 0, list.size(), null, 0);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        int iS = wVar.S(this.f3538a.e());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i3 = 0;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i4);
            float fD = n1.d(n1.c(y0Var));
            int iY = y0Var.y(i2);
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i3 += iY;
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
                iMax = Math.max(iMax, Math.round(iY / fD));
            }
        }
        return ((list.size() - 1) * iS) + Math.round(iMax * f2) + i3;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        int iS = wVar.S(this.f3538a.e());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iS, i2);
        List list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(i3);
            float fD = n1.d(n1.c(y0Var));
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                int iMin2 = Math.min(y0Var.b(Integer.MAX_VALUE), i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i2 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, y0Var.H(iMin2));
            } else if (fD > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 += fD;
            }
        }
        int iRound = f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i2 - iMin, 0) / f2);
        int size2 = list2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(i4);
            float fD2 = n1.d(n1.c(y0Var2));
            if (fD2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                iMax = Math.max(iMax, y0Var2.H(iRound != Integer.MAX_VALUE ? Math.round(iRound * fD2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f3538a + ", horizontalAlignment=" + this.b + ')';
    }
}
