package in.swiggy.android.menupage.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final ConstraintLayout w;
    public in.swiggy.android.viewmodelfactoryutils.f x;
    public final in.swiggy.android.nux.databinding.d0 y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        A = zVar;
        zVar.Q(0, new String[]{"v3_error_layout"}, new int[]{1}, new int[]{in.swiggy.android.nux.g.v3_error_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, A, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = constraintLayout;
        this.z = -1L;
        in.swiggy.android.nux.databinding.d0 d0Var = (in.swiggy.android.nux.databinding.d0) objArrX[1];
        this.y = d0Var;
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
        constraintLayout.setTag(null);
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
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) obj;
        R(0, fVar);
        this.x = fVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.x;
        long j3 = 7 & j2;
        if (j3 == 0) {
            i2 = 0;
        } else {
            ObservableInt observableInt = fVar != null ? fVar.p : null;
            R(1, observableInt);
            if (observableInt != null) {
                i2 = observableInt.b;
            } else {
                i2 = 0;
            }
        }
        if ((5 & j2) != 0) {
            this.y.a0(fVar);
        }
        if ((j2 & 4) != 0) {
            this.y.Z(Boolean.TRUE);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.k0(this.w, i2);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        this.y.t();
        C();
    }
}
