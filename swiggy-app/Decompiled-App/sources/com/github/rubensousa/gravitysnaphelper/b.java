package com.github.rubensousa.gravitysnaphelper;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i0;
import androidx.recyclerview.widget.m0;
import androidx.recyclerview.widget.n0;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.q1;
import androidx.recyclerview.widget.r1;
import com.google.gson.internal.c;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends i0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f16516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16517g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m0 f16521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m0 f16522l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SwiggyCommonRecyclerView f16523m;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f16518h = 100.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16519i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f16520j = -1.0f;
    public final a n = new a(this);

    public b(int i2) {
        if (i2 == 8388611 || i2 == 8388613 || i2 == 80 || i2 == 48 || i2 == 17) {
            this.f16516f = i2;
        } else {
            c.t("Invalid gravity value. Use START | END | BOTTOM | TOP | CENTER constants");
            throw null;
        }
    }

    public static int o(View view, n0 n0Var) {
        int iD = n0Var.d(view);
        return iD >= n0Var.h() - ((n0Var.h() - n0Var.i()) / 2) ? n0Var.d(view) - n0Var.h() : iD - n0Var.i();
    }

    @Override // androidx.recyclerview.widget.b2
    public final void b(RecyclerView recyclerView) {
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.f16523m;
        a aVar = this.n;
        if (swiggyCommonRecyclerView != null) {
            swiggyCommonRecyclerView.p0(aVar);
        }
        recyclerView.setOnFlingListener(null);
        int i2 = this.f16516f;
        if (i2 == 8388611 || i2 == 8388613) {
            this.f16517g = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        }
        recyclerView.l(aVar);
        this.f16523m = (SwiggyCommonRecyclerView) recyclerView;
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.i0, androidx.recyclerview.widget.b2
    public final int[] c(d1 d1Var, View view) {
        int i2 = this.f16516f;
        if (i2 == 17) {
            return super.c(d1Var, view);
        }
        int[] iArr = new int[2];
        if (d1Var instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) d1Var;
            if (linearLayoutManager.p()) {
                boolean z = this.f16517g;
                if (!(z && i2 == 8388613) && (z || i2 != 8388611)) {
                    iArr[0] = o(view, p(linearLayoutManager));
                    return iArr;
                }
                n0 n0VarP = p(linearLayoutManager);
                int iG = n0VarP.g(view);
                if (iG >= n0VarP.m() / 2) {
                    iG -= n0VarP.m();
                }
                iArr[0] = iG;
                return iArr;
            }
            if (linearLayoutManager.q()) {
                if (i2 == 48) {
                    n0 n0VarQ = q(linearLayoutManager);
                    int iG2 = n0VarQ.g(view);
                    if (iG2 >= n0VarQ.m() / 2) {
                        iG2 -= n0VarQ.m();
                    }
                    iArr[1] = iG2;
                    return iArr;
                }
                iArr[1] = o(view, q(linearLayoutManager));
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    @Override // androidx.recyclerview.widget.b2
    public final int[] d(int i2, int i3) {
        int i4;
        int width;
        if (this.f16523m != null && (this.f16521k != null || this.f16522l != null)) {
            float f2 = this.f16520j;
            int i5 = this.f16519i;
            if (i5 != -1 || f2 != -1.0f) {
                Scroller scroller = new Scroller(this.f16523m.getContext(), new DecelerateInterpolator());
                if (f2 != -1.0f) {
                    if (this.f16521k != null) {
                        width = this.f16523m.getHeight();
                    } else if (this.f16522l != null) {
                        width = this.f16523m.getWidth();
                    } else {
                        i4 = Integer.MAX_VALUE;
                    }
                    i5 = (int) (width * f2);
                    i4 = i5;
                } else if (i5 != -1) {
                    i4 = i5;
                } else {
                    i4 = Integer.MAX_VALUE;
                }
                int i6 = -i4;
                scroller.fling(0, 0, i2, i3, i6, i4, i6, i4);
                return new int[]{scroller.getFinalX(), scroller.getFinalY()};
            }
        }
        return super.d(i2, i3);
    }

    @Override // androidx.recyclerview.widget.b2
    public final r1 e(d1 d1Var) {
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        if (!(d1Var instanceof q1) || (swiggyCommonRecyclerView = this.f16523m) == null) {
            return null;
        }
        return new o0(this, swiggyCommonRecyclerView.getContext(), 2);
    }

    @Override // androidx.recyclerview.widget.i0, androidx.recyclerview.widget.b2
    public final View g(d1 d1Var) {
        View viewN;
        int i2 = this.f16516f;
        if (i2 == 17) {
            viewN = d1Var.p() ? n(d1Var, p(d1Var), 17, true) : n(d1Var, q(d1Var), 17, true);
        } else if (i2 == 48) {
            viewN = n(d1Var, q(d1Var), 8388611, true);
        } else if (i2 == 80) {
            viewN = n(d1Var, q(d1Var), 8388613, true);
        } else if (i2 != 8388611) {
            viewN = i2 != 8388613 ? null : n(d1Var, p(d1Var), 8388613, true);
        } else {
            viewN = n(d1Var, p(d1Var), 8388611, true);
        }
        if (viewN != null) {
            this.f16523m.getClass();
            RecyclerView.Q(viewN);
        }
        return viewN;
    }

    public final View n(d1 d1Var, n0 n0Var, int i2, boolean z) {
        int iAbs;
        View view = null;
        if (d1Var.H() != 0 && (d1Var instanceof LinearLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) d1Var;
            boolean z2 = true;
            if (z) {
                boolean z3 = linearLayoutManager.t;
                int i3 = this.f16516f;
                if ((z3 || i3 != 8388611) && ((!z3 || i3 != 8388613) && ((z3 || i3 != 48) && (!z3 || i3 != 80))) ? !(i3 != 17 ? linearLayoutManager.Y0() != 0 : linearLayoutManager.Y0() != 0 && linearLayoutManager.c1() != linearLayoutManager.Q() - 1) : linearLayoutManager.c1() == linearLayoutManager.Q() - 1) {
                    return null;
                }
            }
            RecyclerView recyclerView = d1Var.b;
            int iH = (recyclerView == null || !recyclerView.f11353h) ? n0Var.h() / 2 : (n0Var.n() / 2) + n0Var.m();
            boolean z4 = (i2 == 8388611 && !this.f16517g) || (i2 == 8388613 && this.f16517g);
            if ((i2 != 8388611 || !this.f16517g) && (i2 != 8388613 || this.f16517g)) {
                z2 = false;
            }
            int i4 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < linearLayoutManager.H(); i5++) {
                View viewG = linearLayoutManager.G(i5);
                if (z4) {
                    iAbs = Math.abs(n0Var.g(viewG));
                } else if (z2) {
                    iAbs = Math.abs(n0Var.d(viewG) - n0Var.h());
                } else {
                    iAbs = Math.abs(((n0Var.e(viewG) / 2) + n0Var.g(viewG)) - iH);
                }
                if (iAbs < i4) {
                    view = viewG;
                    i4 = iAbs;
                }
            }
        }
        return view;
    }

    public final n0 p(d1 d1Var) {
        m0 m0Var = this.f16522l;
        if (m0Var == null || ((d1) m0Var.b) != d1Var) {
            this.f16522l = new m0(d1Var, 0);
        }
        return this.f16522l;
    }

    public final n0 q(d1 d1Var) {
        m0 m0Var = this.f16521k;
        if (m0Var == null || ((d1) m0Var.b) != d1Var) {
            this.f16521k = new m0(d1Var, 1);
        }
        return this.f16521k;
    }
}
