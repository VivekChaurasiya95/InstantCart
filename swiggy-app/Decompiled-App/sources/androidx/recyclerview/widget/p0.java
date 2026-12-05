package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class p0 extends b2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m0 f11530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m0 f11531e;

    public static int j(View view, n0 n0Var) {
        return ((n0Var.e(view) / 2) + n0Var.g(view)) - ((n0Var.n() / 2) + n0Var.m());
    }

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
    public final int[] c(d1 d1Var, View view) {
        int[] iArr = new int[2];
        if (d1Var.p()) {
            iArr[0] = j(view, l(d1Var));
        } else {
            iArr[0] = 0;
        }
        if (d1Var.q()) {
            iArr[1] = j(view, m(d1Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.b2
    public final r1 e(d1 d1Var) {
        if (d1Var instanceof q1) {
            return new o0(this, this.f11389a.getContext(), 0);
        }
        return null;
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
        PointF pointFA;
        int iQ = d1Var.Q();
        if (iQ != 0) {
            View view = null;
            n0 n0VarM = d1Var.q() ? m(d1Var) : d1Var.p() ? l(d1Var) : null;
            if (n0VarM != null) {
                int iH = d1Var.H();
                boolean z = false;
                int i4 = Integer.MAX_VALUE;
                int i5 = Integer.MIN_VALUE;
                View view2 = null;
                for (int i6 = 0; i6 < iH; i6++) {
                    View viewG = d1Var.G(i6);
                    if (viewG != null) {
                        int iJ = j(viewG, n0VarM);
                        if (iJ <= 0 && iJ > i5) {
                            view2 = viewG;
                            i5 = iJ;
                        }
                        if (iJ >= 0 && iJ < i4) {
                            view = viewG;
                            i4 = iJ;
                        }
                    }
                }
                boolean z2 = !d1Var.p() ? i3 <= 0 : i2 <= 0;
                if (z2 && view != null) {
                    return ((e1) view.getLayoutParams()).a();
                }
                if (!z2 && view2 != null) {
                    return ((e1) view2.getLayoutParams()).a();
                }
                if (z2) {
                    view = view2;
                }
                if (view != null) {
                    int iA = ((e1) view.getLayoutParams()).a();
                    int iQ2 = d1Var.Q();
                    if ((d1Var instanceof q1) && (pointFA = ((q1) d1Var).a(iQ2 - 1)) != null && (pointFA.x < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointFA.y < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                        z = true;
                    }
                    int i7 = iA + (z == z2 ? -1 : 1);
                    if (i7 >= 0 && i7 < iQ) {
                        return i7;
                    }
                }
            }
        }
        return -1;
    }

    public final n0 l(d1 d1Var) {
        m0 m0Var = this.f11531e;
        if (m0Var == null || ((d1) m0Var.b) != d1Var) {
            this.f11531e = new m0(d1Var, 0);
        }
        return this.f11531e;
    }

    public final n0 m(d1 d1Var) {
        m0 m0Var = this.f11530d;
        if (m0Var == null || ((d1) m0Var.b) != d1Var) {
            this.f11530d = new m0(d1Var, 1);
        }
        return this.f11530d;
    }
}
