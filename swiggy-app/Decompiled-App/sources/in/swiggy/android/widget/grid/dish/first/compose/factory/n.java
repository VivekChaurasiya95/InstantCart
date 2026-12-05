package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.widget.grid.dish.first.compose.t0;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t0 f71999a;
    public GridDishFirstCartTransitionTracker$PendingTransition b;

    public n(t0 t0Var) {
        this.f71999a = t0Var;
    }

    public final void a(int i2, int i3) {
        boolean z = false;
        boolean z2 = i2 > 0 && i3 <= 0;
        GridDishFirstCartTransitionTracker$PendingTransition gridDishFirstCartTransitionTracker$PendingTransition = this.b;
        int i4 = gridDishFirstCartTransitionTracker$PendingTransition == null ? -1 : m.f71998a[gridDishFirstCartTransitionTracker$PendingTransition.ordinal()];
        if (i4 == -1) {
            z = z2;
        } else if (i4 != 1) {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            z = z2;
        } else if (i2 <= 0 && i3 > 0) {
            z = true;
        }
        if (z) {
            this.f71999a.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
        }
        if (i2 != i3) {
            this.b = null;
        }
    }
}
