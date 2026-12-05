package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends androidx.databinding.z {
    public static final androidx.work.impl.model.z z;
    public final in.swiggy.android.foodcartcommons.databinding.a w;
    public in.swiggy.android.mvvm.home.viewmodel.w x;
    public long y;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        z = zVar;
        zVar.Q(0, new String[]{"food_cart_crouton_wrapper"}, new int[]{1}, new int[]{in.swiggy.android.foodcartcommons.d.food_cart_crouton_wrapper});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, z, null);
        in.swiggy.android.foodcartcommons.databinding.a aVar = (in.swiggy.android.foodcartcommons.databinding.a) objArrX[1];
        this.w = aVar;
        this.y = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        ((FrameLayout) objArrX[0]).setTag(null);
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
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 16;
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
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(2, wVar);
        this.x = wVar;
        synchronized (this) {
            this.y |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.android.feature.landing.viewmodel.k0 k0VarV5;
        int i2;
        boolean z2;
        boolean z3;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = this.x;
        boolean z4 = false;
        if ((62 & j2) != 0) {
            k0VarV5 = wVar != null ? wVar.v5() : null;
            long j4 = j2 & 38;
            if (j4 != 0) {
                ObservableBoolean observableBoolean = k0VarV5 != null ? k0VarV5.L : null;
                j3 = 0;
                R(1, observableBoolean);
                boolean z5 = observableBoolean != null ? observableBoolean.b : false;
                if (j4 != 0) {
                    j2 |= z5 ? 512L : 256L;
                }
                i2 = z5 ? -1 : -2;
            } else {
                j3 = 0;
                i2 = 0;
            }
            long j5 = j2 & 60;
            if (j5 != j3) {
                ObservableBoolean observableBoolean2 = k0VarV5 != null ? k0VarV5.k2 : null;
                R(4, observableBoolean2);
                z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j5 != j3) {
                    j2 = z2 ? j2 | 128 : j2 | 64;
                }
            } else {
                z2 = false;
            }
        } else {
            j3 = 0;
            k0VarV5 = null;
            i2 = 0;
            z2 = false;
        }
        if ((128 & j2) == j3) {
            z3 = false;
        } else {
            ObservableBoolean observableBoolean3 = k0VarV5 != null ? k0VarV5.f49390h : null;
            R(3, observableBoolean3);
            if (observableBoolean3 != null) {
                z3 = observableBoolean3.b;
            } else {
                z3 = false;
            }
        }
        long j6 = j2 & 60;
        if (j6 != j3 && z2) {
            z4 = z3;
        }
        if ((j2 & 38) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.w.f10142e, i2);
        }
        if (j6 != j3) {
            com.facebook.appevents.c.z0(this.w.f10142e, z4);
        }
        if ((j2 & 36) != j3) {
            this.w.Z(k0VarV5);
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
            this.y = 32L;
        }
        this.w.t();
        C();
    }
}
