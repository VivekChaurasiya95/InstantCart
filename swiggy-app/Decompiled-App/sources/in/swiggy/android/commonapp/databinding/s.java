package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends androidx.databinding.z {
    public final View w;
    public final DLSLottieAnimationView x;
    public in.swiggy.android.feature.landing.viewmodel.k0 y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        View view2 = (View) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = view2;
        this.x = dLSLottieAnimationView;
        this.z = -1L;
        view2.setTag(null);
        dLSLottieAnimationView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.feature.landing.viewmodel.k0) obj;
        synchronized (this) {
            this.z |= 4;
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
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.y;
        boolean z = false;
        String str = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) != 0) {
                ObservableBoolean observableBoolean = k0Var != null ? k0Var.K2 : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField = k0Var != null ? k0Var.L2 : null;
                R(1, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                }
            }
        }
        String str2 = str;
        if ((13 & j2) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.x, z);
        }
        if ((j2 & 14) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.x, str2, 0, 0, null, null, null, null, null, null, null, null);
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
            this.z = 8L;
        }
        C();
    }
}
