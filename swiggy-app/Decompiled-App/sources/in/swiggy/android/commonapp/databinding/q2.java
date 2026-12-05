package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class q2 extends p2 {
    public static final androidx.work.impl.model.z A;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        A = zVar;
        zVar.Q(0, new String[]{"home_crouton_stack_light"}, new int[]{1}, new int[]{in.swiggy.android.commonapp.i.home_crouton_stack_light});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, A, null);
        super(gVar, view, (FrameLayout) objArrX[0], (r2) objArrX[1]);
        this.z = -1L;
        this.w.setTag(null);
        r2 r2Var = this.x;
        if (r2Var != null) {
            r2Var.f10148k = this;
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
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(0, wVar);
        this.y = wVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.y;
        if ((j2 & 5) != 0) {
            this.x.Z(wVar);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p();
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
        this.x.t();
        C();
    }
}
