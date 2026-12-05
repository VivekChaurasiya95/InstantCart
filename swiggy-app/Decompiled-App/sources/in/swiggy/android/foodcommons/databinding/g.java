package in.swiggy.android.foodcommons.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.feature.landing.viewmodel.m;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z z;
    public m w;
    public final d x;
    public long y;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        z = zVar;
        zVar.Q(0, new String[]{"empty_results_state"}, new int[]{1}, new int[]{in.swiggy.android.foodcommons.f.empty_results_state});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, z, null);
        this.y = -1L;
        d dVar = (d) objArrX[1];
        this.x = dVar;
        if (dVar != null) {
            dVar.f10148k = this;
        }
        ((FrameLayout) objArrX[0]).setTag(null);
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
            this.y |= 1;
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
        m mVar = (m) obj;
        R(0, mVar);
        this.w = mVar;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        m mVar = this.w;
        if ((j2 & 3) != 0) {
            this.x.Z(mVar);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.y != 0) {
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
            this.y = 2L;
        }
        this.x.t();
        C();
    }
}
