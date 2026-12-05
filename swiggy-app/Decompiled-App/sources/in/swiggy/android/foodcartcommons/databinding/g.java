package in.swiggy.android.foodcartcommons.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.feature.landing.viewmodel.k0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final androidx.work.impl.model.z z;
    public final f w;
    public k0 x;
    public long y;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        z = zVar;
        zVar.Q(0, new String[]{"layout_mro_expanded_crouton"}, new int[]{1}, new int[]{in.swiggy.android.foodcartcommons.d.layout_mro_expanded_crouton});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, z, null);
        f fVar = (f) objArrX[1];
        this.w = fVar;
        this.y = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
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
                this.y |= 1;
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
            this.y |= 2;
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
        if (225 != i2) {
            return false;
        }
        this.x = (k0) obj;
        synchronized (this) {
            this.y |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        k0 k0Var = this.x;
        long j3 = 14 & j2;
        if (j3 == 0) {
            z2 = false;
        } else {
            ObservableBoolean observableBoolean = k0Var != null ? k0Var.f49390h : null;
            R(1, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            } else {
                z2 = false;
            }
        }
        if (j3 != 0) {
            this.w.Z(z2);
        }
        if ((j2 & 12) != 0) {
            this.w.a0(k0Var);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.y != 0) {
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
            this.y = 8L;
        }
        this.w.t();
        C();
    }
}
