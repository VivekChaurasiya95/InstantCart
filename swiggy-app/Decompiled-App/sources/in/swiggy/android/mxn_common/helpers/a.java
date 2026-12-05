package in.swiggy.android.mxn_common.helpers;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.b2;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.m0;
import androidx.recyclerview.widget.n0;
import androidx.recyclerview.widget.q1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f60159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m0 f60160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m0 f60161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d1 f60162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d1 f60163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f60164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f60165j;

    public a(Context context, int i2) {
        context.getClass();
        this.f60159d = 1;
        this.f60164i = context;
        this.f60165j = i2;
    }

    @Override // androidx.recyclerview.widget.b2
    public final int[] c(d1 d1Var, View view) {
        d1Var.getClass();
        view.getClass();
        int[] iArr = new int[2];
        if (d1Var.p()) {
            n0 n0VarJ = j(d1Var);
            iArr[0] = n0VarJ.g(view) - ((d1) ((m0) n0VarJ).b).getPaddingLeft();
        } else {
            iArr[0] = 0;
        }
        if (!d1Var.q()) {
            iArr[1] = 0;
            return iArr;
        }
        n0 n0VarK = k(d1Var);
        iArr[1] = n0VarK.g(view) - ((d1) ((m0) n0VarK).b).getPaddingTop();
        return iArr;
    }

    @Override // androidx.recyclerview.widget.b2
    public final h0 f(d1 d1Var) {
        if (d1Var instanceof q1) {
            return new in.swiggy.android.mxn.bindingadapters.c(this, d1Var, this.f60164i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.b2
    public final View g(d1 d1Var) {
        if (d1Var instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) d1Var;
            if (linearLayoutManager.c1() >= linearLayoutManager.Q() - 1) {
                return null;
            }
        }
        if (d1Var.q()) {
            return b.a(d1Var, k(d1Var));
        }
        if (d1Var.p()) {
            return b.a(d1Var, j(d1Var));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.b2
    public final int h(d1 d1Var, int i2, int i3) {
        int iS;
        int i4;
        PointF pointFA;
        int iQ = d1Var.Q();
        if (iQ != 0) {
            boolean zP = d1Var.p();
            n0 n0VarJ = zP ? j(d1Var) : k(d1Var);
            int iH = d1Var.H();
            View view = null;
            if (iH != 0) {
                int iM = n0VarJ.m();
                int i5 = Integer.MAX_VALUE;
                for (int i6 = 0; i6 < iH; i6++) {
                    View viewG = d1Var.G(i6);
                    int iG = n0VarJ.g(viewG);
                    int iAbs = Math.abs(iG - iM);
                    if (iG < iM && iAbs < i5) {
                        view = viewG;
                        i5 = iAbs;
                    }
                }
            }
            if (view == null || (iS = ((e1) view.getLayoutParams()).f11439a.s()) == -1) {
                i4 = -1;
            } else {
                boolean z = !zP ? i3 <= 0 : i2 <= 0;
                boolean z2 = (d1Var instanceof q1) && (pointFA = ((q1) d1Var).a(iQ + (-1))) != null && (pointFA.x < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || pointFA.y < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (z) {
                    int i7 = this.f60159d;
                    iS = z2 ? iS - i7 : iS + i7;
                }
                i4 = iS >= 0 ? iS : 0;
                if (i4 >= iQ) {
                    i4 = iQ - 1;
                }
            }
        } else {
            i4 = -1;
        }
        if (d1Var.p()) {
            if (i2 <= 0) {
                return i4;
            }
        } else if (i3 <= 0) {
            return i4;
        }
        return i4 == -1 ? i4 : (i4 + this.f60165j) - 1;
    }

    public final n0 j(d1 d1Var) {
        if (this.f60161f == null || this.f60163h != d1Var) {
            this.f60161f = new m0(d1Var, 0);
            this.f60163h = d1Var;
        }
        m0 m0Var = this.f60161f;
        m0Var.getClass();
        return m0Var;
    }

    public final n0 k(d1 d1Var) {
        if (this.f60160e == null || this.f60162g != d1Var) {
            this.f60160e = new m0(d1Var, 1);
            this.f60162g = d1Var;
        }
        m0 m0Var = this.f60160e;
        m0Var.getClass();
        return m0Var;
    }
}
