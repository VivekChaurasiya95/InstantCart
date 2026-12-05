package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes.dex */
public abstract class b2 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f11389a;
    public Scroller b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2 f11390c = new a2(this);

    @Override // androidx.recyclerview.widget.g1
    public final boolean a(int i2, int i3) {
        r1 r1VarE;
        int iH;
        d1 layoutManager = this.f11389a.getLayoutManager();
        if (layoutManager == null || this.f11389a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f11389a.getMinFlingVelocity();
        if ((Math.abs(i3) <= minFlingVelocity && Math.abs(i2) <= minFlingVelocity) || !(layoutManager instanceof q1) || (r1VarE = e(layoutManager)) == null || (iH = h(layoutManager, i2, i3)) == -1) {
            return false;
        }
        r1VarE.k(iH);
        layoutManager.O0(r1VarE);
        return true;
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f11389a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        a2 a2Var = this.f11390c;
        if (recyclerView2 != null) {
            recyclerView2.p0(a2Var);
            this.f11389a.setOnFlingListener(null);
        }
        this.f11389a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                defpackage.e.f("An instance of OnFlingListener already set.");
                return;
            }
            this.f11389a.l(a2Var);
            this.f11389a.setOnFlingListener(this);
            this.b = new Scroller(this.f11389a.getContext(), new DecelerateInterpolator());
            i();
        }
    }

    public abstract int[] c(d1 d1Var, View view);

    public int[] d(int i2, int i3) {
        this.b.fling(0, 0, i2, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return new int[]{this.b.getFinalX(), this.b.getFinalY()};
    }

    public r1 e(d1 d1Var) {
        return f(d1Var);
    }

    public h0 f(d1 d1Var) {
        if (d1Var instanceof q1) {
            return new o0(this, this.f11389a.getContext(), 1);
        }
        return null;
    }

    public abstract View g(d1 d1Var);

    public abstract int h(d1 d1Var, int i2, int i3);

    public final void i() {
        d1 layoutManager;
        View viewG;
        RecyclerView recyclerView = this.f11389a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewG = g(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewG);
        int i2 = iArrC[0];
        if (i2 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f11389a.x0(i2, iArrC[1], null);
    }
}
