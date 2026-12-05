package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z y;
    public final h0 w;
    public long x;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        y = zVar;
        zVar.Q(1, new String[]{"common_shimmer_dineout"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.common_shimmer_dineout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, y, null);
        h0 h0Var = (h0) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        this.w = h0Var;
        this.x = -1L;
        if (h0Var != null) {
            h0Var.f10148k = this;
        }
        ((ScrollView) objArrX[0]).setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.x = 0L;
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 2L;
        }
        this.w.t();
        C();
    }
}
