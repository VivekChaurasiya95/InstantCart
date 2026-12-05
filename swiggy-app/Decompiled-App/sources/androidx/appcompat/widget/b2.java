package androidx.appcompat.widget;

import android.widget.AbsListView;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f638a;

    public b2(d2 d2Var) {
        this.f638a = d2Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i2, int i3, int i4) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i2) {
        d2 d2Var = this.f638a;
        z1 z1Var = d2Var.q;
        b0 b0Var = d2Var.y;
        if (i2 != 1 || b0Var.getInputMethodMode() == 2 || b0Var.getContentView() == null) {
            return;
        }
        d2Var.u.removeCallbacks(z1Var);
        z1Var.run();
    }
}
