package in.swiggy.android.mxn.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class y1 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final z1 w;
    public final a2 x;
    public in.swiggy.android.mxn.grid.viewmodels.oos.d y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(3);
        A = zVar;
        zVar.Q(0, new String[]{"oos_item_view_more_layout", "oos_item_view_less_layout"}, new int[]{1, 2}, new int[]{in.swiggy.android.mxn.l.oos_item_view_more_layout, in.swiggy.android.mxn.l.oos_item_view_less_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, A, null);
        z1 z1Var = (z1) objArrX[2];
        a2 a2Var = (a2) objArrX[1];
        this.w = z1Var;
        this.x = a2Var;
        this.z = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        if (z1Var != null) {
            z1Var.f10148k = this;
        }
        if (a2Var != null) {
            a2Var.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.mxn.grid.viewmodels.oos.d) obj;
        synchronized (this) {
            this.z |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mxn.grid.viewmodels.oos.d dVar = this.y;
        long j3 = 25 & j2;
        boolean z2 = false;
        if (j3 != 0) {
            ObservableBoolean observableBoolean = dVar != null ? dVar.n : null;
            R(0, observableBoolean);
            z2 = observableBoolean != null ? observableBoolean.b : false;
            z = !z2;
        } else {
            z = false;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
            com.facebook.appevents.c.z0(this.x.f10142e, z);
        }
        if ((j2 & 24) != 0) {
            this.w.Z(dVar);
            this.x.Z(dVar);
        }
        this.x.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 16L;
        }
        this.x.t();
        this.w.t();
        C();
    }
}
