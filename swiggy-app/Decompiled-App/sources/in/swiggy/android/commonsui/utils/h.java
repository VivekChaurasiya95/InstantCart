package in.swiggy.android.commonsui.utils;

import android.view.View;
import android.widget.Scroller;
import androidx.appcompat.app.t0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b2;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.m0;
import androidx.recyclerview.widget.n0;
import androidx.recyclerview.widget.o0;
import androidx.recyclerview.widget.q1;
import androidx.recyclerview.widget.r1;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends b2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final g f32602m = new g(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RecyclerView f32604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32608i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Scroller f32609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n0 f32610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t0 f32611l;

    public h(int i2) {
        this.f32603d = i2;
    }

    @Override // androidx.recyclerview.widget.b2
    public final void b(RecyclerView recyclerView) {
        m0 m0Var;
        if (recyclerView != null) {
            this.f32604e = recyclerView;
            d1 layoutManager = recyclerView.getLayoutManager();
            layoutManager.getClass();
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.p()) {
                m0Var = new m0(linearLayoutManager, 0);
            } else {
                if (!linearLayoutManager.q()) {
                    defpackage.e.f("RecyclerView must be scrollable");
                    return;
                }
                m0Var = new m0(linearLayoutManager, 1);
            }
            this.f32610k = m0Var;
            RecyclerView recyclerView2 = this.f32604e;
            if (recyclerView2 == null) {
                Intrinsics.l("recyclerView");
                throw null;
            }
            this.f32609j = new Scroller(recyclerView2.getContext(), f32602m);
            j(linearLayoutManager);
        }
        if (recyclerView != null) {
            recyclerView.setOnFlingListener(null);
        }
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.b2
    public final int[] c(d1 d1Var, View view) {
        d1Var.getClass();
        view.getClass();
        int[] iArr = new int[2];
        k(d1Var);
        if (d1Var.p()) {
            t0 t0Var = this.f32611l;
            t0Var.getClass();
            iArr[0] = t0Var.m(view);
        }
        if (d1Var.q()) {
            t0 t0Var2 = this.f32611l;
            t0Var2.getClass();
            iArr[1] = t0Var2.m(view);
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.b2
    public final r1 e(d1 d1Var) {
        if (!(d1Var instanceof q1)) {
            return null;
        }
        RecyclerView recyclerView = this.f32604e;
        if (recyclerView != null) {
            return new o0(this, recyclerView.getContext(), 3);
        }
        Intrinsics.l("recyclerView");
        throw null;
    }

    @Override // androidx.recyclerview.widget.b2
    public final View g(d1 d1Var) {
        int iL;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) d1Var;
        k(linearLayoutManager);
        int iB1 = linearLayoutManager.b1();
        if (iB1 == -1) {
            iL = -1;
        } else {
            j(linearLayoutManager);
            if (iB1 >= this.f32608i) {
                iL = linearLayoutManager.Y0();
                if (iL == -1 || iL % this.f32605f != 0) {
                    iL = l(this.f32605f + iB1);
                }
            } else {
                iL = l(iB1);
                if (linearLayoutManager.C(iL) == null) {
                    t0 t0Var = this.f32611l;
                    t0Var.getClass();
                    int[] iArrD = t0Var.d(iL, linearLayoutManager);
                    RecyclerView recyclerView = this.f32604e;
                    if (recyclerView == null) {
                        Intrinsics.l("recyclerView");
                        throw null;
                    }
                    recyclerView.x0(iArrD[0], iArrD[1], f32602m);
                }
            }
            this.f32608i = iB1;
        }
        View viewC = iL != -1 ? linearLayoutManager.C(iL) : null;
        if (viewC == null) {
            LogInstrumentation.d("BlockSnapHelper", "<<<<findSnapView is returning null!");
        }
        LogInstrumentation.d("BlockSnapHelper", "<<<<findSnapView snapos=" + iL);
        return viewC;
    }

    @Override // androidx.recyclerview.widget.b2
    public final int h(d1 d1Var, int i2, int i3) {
        int height;
        k(d1Var);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) d1Var;
        j(d1Var);
        boolean zP = linearLayoutManager.p();
        RecyclerView recyclerView = this.f32604e;
        if (zP) {
            if (recyclerView == null) {
                Intrinsics.l("recyclerView");
                throw null;
            }
            height = recyclerView.getWidth();
        } else {
            if (recyclerView == null) {
                Intrinsics.l("recyclerView");
                throw null;
            }
            height = recyclerView.getHeight();
        }
        float f2 = height * 0.5f;
        Scroller scroller = this.f32609j;
        if (scroller == null) {
            Intrinsics.l("scroller");
            throw null;
        }
        int i4 = (int) f2;
        int i5 = -i4;
        scroller.fling(0, 0, i2, i3, i5, i4, i5, i4);
        if (i2 != 0) {
            t0 t0Var = this.f32611l;
            t0Var.getClass();
            Scroller scroller2 = this.f32609j;
            if (scroller2 != null) {
                return t0Var.k(linearLayoutManager, scroller2.getFinalX(), this.f32607h);
            }
            Intrinsics.l("scroller");
            throw null;
        }
        if (i3 == 0) {
            return -1;
        }
        t0 t0Var2 = this.f32611l;
        t0Var2.getClass();
        Scroller scroller3 = this.f32609j;
        if (scroller3 != null) {
            return t0Var2.k(linearLayoutManager, scroller3.getFinalY(), this.f32607h);
        }
        Intrinsics.l("scroller");
        throw null;
    }

    public final void j(d1 d1Var) {
        View viewG;
        if (this.f32607h == 0 && (viewG = d1Var.G(0)) != null) {
            boolean zP = d1Var.p();
            int i2 = this.f32603d;
            if (zP) {
                int width = viewG.getWidth();
                Integer numValueOf = Integer.valueOf(width);
                if (width <= 0) {
                    numValueOf = null;
                }
                this.f32607h = numValueOf != null ? numValueOf.intValue() : 1;
                GridLayoutManager gridLayoutManager = d1Var instanceof GridLayoutManager ? (GridLayoutManager) d1Var : null;
                int iC1 = gridLayoutManager != null ? gridLayoutManager.C1() : 1;
                RecyclerView recyclerView = this.f32604e;
                if (recyclerView == null) {
                    Intrinsics.l("recyclerView");
                    throw null;
                }
                this.f32605f = (recyclerView.getWidth() / this.f32607h) * iC1;
            } else if (d1Var.q()) {
                RecyclerView recyclerView2 = this.f32604e;
                if (recyclerView2 == null) {
                    Intrinsics.l("recyclerView");
                    throw null;
                }
                this.f32607h = (int) (recyclerView2.getHeight() * 0.7f);
                GridLayoutManager gridLayoutManager2 = d1Var instanceof GridLayoutManager ? (GridLayoutManager) d1Var : null;
                this.f32605f = (gridLayoutManager2 != null ? gridLayoutManager2.C1() : 1) * i2;
            }
            if (this.f32605f <= 0) {
                this.f32605f = 1;
            }
            this.f32606g = this.f32605f * i2;
        }
    }

    public final void k(d1 d1Var) {
        if (this.f32611l == null) {
            if (d1Var.p()) {
                this.f32611l = new t0(this);
            } else if (d1Var.q()) {
                this.f32611l = new t0(this, 0);
            }
        }
    }

    public final int l(int i2) {
        if (this.f32605f <= 0) {
            this.f32605f = 1;
        }
        return i2 - (i2 % this.f32605f);
    }
}
