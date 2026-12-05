package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class i0 extends b2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m0 f11476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m0 f11477e;

    public static View k(d1 d1Var, n0 n0Var) {
        int iH = d1Var.H();
        View view = null;
        if (iH == 0) {
            return null;
        }
        int iN = (n0Var.n() / 2) + n0Var.m();
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < iH; i3++) {
            View viewG = d1Var.G(i3);
            int iAbs = Math.abs(((n0Var.e(viewG) / 2) + n0Var.g(viewG)) - iN);
            if (iAbs < i2) {
                view = viewG;
                i2 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.b2
    public int[] c(d1 d1Var, View view) {
        int[] iArr = new int[2];
        if (d1Var.p()) {
            n0 n0VarL = l(d1Var);
            iArr[0] = ((n0VarL.e(view) / 2) + n0VarL.g(view)) - ((n0VarL.n() / 2) + n0VarL.m());
        } else {
            iArr[0] = 0;
        }
        if (!d1Var.q()) {
            iArr[1] = 0;
            return iArr;
        }
        n0 n0VarM = m(d1Var);
        iArr[1] = ((n0VarM.e(view) / 2) + n0VarM.g(view)) - ((n0VarM.n() / 2) + n0VarM.m());
        return iArr;
    }

    @Override // androidx.recyclerview.widget.b2
    public View g(d1 d1Var) {
        if (d1Var.q()) {
            return k(d1Var, m(d1Var));
        }
        if (d1Var.p()) {
            return k(d1Var, l(d1Var));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.b2
    public final int h(d1 d1Var, int i2, int i3) {
        int iQ;
        View viewG;
        int iS;
        int i4;
        PointF pointFA;
        int iJ;
        int iJ2;
        if ((d1Var instanceof q1) && (iQ = d1Var.Q()) != 0 && (viewG = g(d1Var)) != null && (iS = ((e1) viewG.getLayoutParams()).f11439a.s()) != -1 && (pointFA = ((q1) d1Var).a((i4 = iQ - 1))) != null) {
            if (d1Var.p()) {
                iJ = j(d1Var, l(d1Var), i2, 0);
                if (pointFA.x < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    iJ = -iJ;
                }
            } else {
                iJ = 0;
            }
            if (d1Var.q()) {
                iJ2 = j(d1Var, m(d1Var), 0, i3);
                if (pointFA.y < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    iJ2 = -iJ2;
                }
            } else {
                iJ2 = 0;
            }
            if (d1Var.q()) {
                iJ = iJ2;
            }
            if (iJ != 0) {
                int i5 = iS + iJ;
                int i6 = i5 >= 0 ? i5 : 0;
                return i6 >= iQ ? i4 : i6;
            }
        }
        return -1;
    }

    public final int j(d1 d1Var, n0 n0Var, int i2, int i3) {
        int[] iArrD = d(i2, i3);
        int iH = d1Var.H();
        float f2 = 1.0f;
        if (iH != 0) {
            View view = null;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            View view2 = null;
            for (int i6 = 0; i6 < iH; i6++) {
                View viewG = d1Var.G(i6);
                int iS = d1.S(viewG);
                if (iS != -1) {
                    if (iS < i5) {
                        view = viewG;
                        i5 = iS;
                    }
                    if (iS > i4) {
                        view2 = viewG;
                        i4 = iS;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(n0Var.d(view), n0Var.d(view2)) - Math.min(n0Var.g(view), n0Var.g(view2));
                if (iMax != 0) {
                    f2 = (iMax * 1.0f) / ((i4 - i5) + 1);
                }
            }
        }
        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        return Math.round((Math.abs(iArrD[0]) > Math.abs(iArrD[1]) ? iArrD[0] : iArrD[1]) / f2);
    }

    public final n0 l(d1 d1Var) {
        m0 m0Var = this.f11477e;
        if (m0Var == null || ((d1) m0Var.b) != d1Var) {
            this.f11477e = new m0(d1Var, 0);
        }
        return this.f11477e;
    }

    public final n0 m(d1 d1Var) {
        m0 m0Var = this.f11476d;
        if (m0Var == null || ((d1) m0Var.b) != d1Var) {
            this.f11476d = new m0(d1Var, 1);
        }
        return this.f11476d;
    }
}
