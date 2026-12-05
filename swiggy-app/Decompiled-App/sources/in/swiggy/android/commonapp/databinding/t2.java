package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class t2 extends androidx.databinding.z {
    public final DLSLottieAnimationView w;
    public final DLSLottieAnimationView x;
    public in.swiggy.android.discovery.viewmodels.w y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        DLSLottieAnimationView dLSLottieAnimationView2 = (DLSLottieAnimationView) objArrX[1];
        this.w = dLSLottieAnimationView;
        this.x = dLSLottieAnimationView2;
        this.z = -1L;
        dLSLottieAnimationView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dLSLottieAnimationView2.setTag(null);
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
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 8;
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
            this.z |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.viewmodels.w) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.viewmodels.w wVar) {
        this.y = wVar;
        synchronized (this) {
            this.z |= 32;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        int iF;
        int i2;
        int iF2;
        String str;
        boolean z2;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.z;
            j3 = 0;
            this.z = 0L;
        }
        in.swiggy.android.discovery.viewmodels.w wVar = this.y;
        boolean z3 = false;
        String str2 = null;
        if ((127 & j2) != 0) {
            if ((j2 & 99) != 0) {
                if (wVar != null) {
                    observableField2 = wVar.f43316d;
                    observableField = wVar.f43318f;
                } else {
                    observableField = null;
                    observableField2 = null;
                }
                R(0, observableField2);
                R(1, observableField);
                str = observableField2 != null ? (String) observableField2.e() : null;
                iF2 = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                j3 = 0;
                iF2 = 0;
                str = null;
            }
            if ((j2 & 100) != j3) {
                ObservableField observableField3 = wVar != null ? wVar.f43317e : null;
                j4 = 112;
                R(2, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                j4 = 112;
                iF = 0;
            }
            if ((j2 & 104) == j3) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = wVar != null ? wVar.f43320h : null;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j4) != j3) {
                ObservableBoolean observableBoolean2 = wVar != null ? wVar.f43319g : null;
                R(4, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                }
            }
            i2 = iF2;
            str2 = str;
            z = z3;
            z3 = z2;
        } else {
            j3 = 0;
            j4 = 112;
            z = false;
            iF = 0;
            i2 = 0;
        }
        if ((j2 & 104) != j3) {
            com.facebook.appevents.c.z0(this.w, z3);
        }
        if ((j2 & 100) != j3) {
            DLSLottieAnimationView dLSLottieAnimationView = this.w;
            int i3 = in.swiggy.android.n.f60174a;
            dLSLottieAnimationView.getClass();
            if (iF > 0) {
                dLSLottieAnimationView.setAnimation(iF);
            }
        }
        if ((98 & j2) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.w, null, i2, 0, null, "FullScreenAnimationViewModel", null, null, null, null, null, null);
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 99) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str2, i2, 0, null, "FullScreenAnimationViewModel", null, null, null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 64L;
        }
        C();
    }
}
