package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class h5 extends androidx.databinding.z {
    public long A;
    public final SwiggyTextView w;
    public final SwiggyTextView x;
    public in.swiggy.android.mvvm.viewmodels.address.k y;
    public f5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[1];
        this.w = swiggyTextView;
        this.x = swiggyTextView2;
        this.A = -1L;
        constraintLayout.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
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
                this.A |= 1;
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
            this.A |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.mvvm.viewmodels.address.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.mvvm.viewmodels.address.k kVar) {
        this.y = kVar;
        synchronized (this) {
            this.A |= 4;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.address.k kVar = this.y;
        boolean z = false;
        f5 f5Var = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = kVar != null ? kVar.w : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableBoolean observableBoolean = kVar != null ? kVar.v : null;
                j3 = 0;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                }
            } else {
                j3 = 0;
            }
            if ((j2 & 12) != j3 && kVar != null) {
                f5 f5Var2 = this.z;
                if (f5Var2 == null) {
                    f5Var2 = new f5(5);
                    this.z = f5Var2;
                }
                f5Var = f5Var2;
                f5Var.b = kVar;
            }
        } else {
            j3 = 0;
            str = null;
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0(this.w, f5Var);
        }
        if ((j2 & 14) != j3) {
            com.facebook.appevents.c.z0(this.w, z);
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.x, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 8L;
        }
        C();
    }
}
