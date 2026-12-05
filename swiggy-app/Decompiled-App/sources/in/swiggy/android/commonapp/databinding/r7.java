package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public final class r7 extends androidx.databinding.z {
    public final DLSLottieAnimationView w;
    public in.swiggy.android.mvvm.viewmodels.o x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = dLSLottieAnimationView;
        this.y = -1L;
        dLSLottieAnimationView.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mvvm.viewmodels.o) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.viewmodels.o oVar) {
        this.x = oVar;
        synchronized (this) {
            this.y |= 8;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        String str;
        int i3;
        String str2;
        ObservableField observableField;
        ObservableInt observableInt;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.o oVar = this.x;
        boolean z = false;
        if ((31 & j2) != 0) {
            if ((j2 & 27) != 0) {
                if (oVar != null) {
                    observableField = oVar.N;
                    observableInt = oVar.O;
                } else {
                    observableField = null;
                    observableInt = null;
                }
                R(0, observableField);
                R(1, observableInt);
                str2 = observableField != null ? (String) observableField.e() : null;
                i3 = observableInt != null ? observableInt.b : 0;
            } else {
                i3 = 0;
                str2 = null;
            }
            if ((j2 & 28) != 0) {
                ObservableBoolean observableBoolean = oVar != null ? oVar.M : null;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            }
            i2 = i3;
            str = str2;
        } else {
            i2 = 0;
            str = null;
        }
        if ((j2 & 28) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 27) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.w;
            in.swiggy.android.commonsui.bindingadapters.u.v(dLSLottieAnimationView, str, i2, 0, com.bumptech.glide.e.q(dLSLottieAnimationView.getContext(), in.swiggy.android.commonsui.ui.h.image_placeholder), null, null, null, null, null, null, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 16L;
        }
        C();
    }
}
