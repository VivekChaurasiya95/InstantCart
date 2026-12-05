package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout w;
    public final DLSLottieAnimationView x;
    public final DlsTextView y;
    public in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.tv_desc_one, 4);
        sparseIntArray.put(in.swiggy.android.nux.f.tv_desc_two, 5);
        sparseIntArray.put(in.swiggy.android.nux.f.tv_desc_three, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[3];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = constraintLayout;
        this.x = dLSLottieAnimationView;
        this.y = dlsTextView;
        this.A = -1L;
        constraintLayout.setTag(null);
        dLSLottieAnimationView.setTag(null);
        constraintLayout2.setTag(null);
        dlsTextView.setTag(null);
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
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar) {
        this.z = bVar;
        synchronized (this) {
            this.A |= 16;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        int iF;
        String str;
        String str2;
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.a aVar;
        ObservableField observableField;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar = this.z;
        int iF2 = 0;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                ObservableField observableField3 = bVar != null ? bVar.o : null;
                R(0, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF = 0;
            }
            if ((j2 & 54) != 0) {
                j3 = 0;
                if (bVar != null) {
                    observableField = bVar.f60690j;
                    observableField2 = bVar.f60689i;
                } else {
                    observableField = null;
                    observableField2 = null;
                }
                j4 = 56;
                R(1, observableField);
                R(2, observableField2);
                str = observableField != null ? (String) observableField.e() : null;
                str2 = observableField2 != null ? (String) observableField2.e() : null;
            } else {
                j3 = 0;
                j4 = 56;
                str = null;
                str2 = null;
            }
            aVar = ((j2 & 48) == j3 || bVar == null) ? null : new in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.a(bVar);
            if ((j2 & j4) != j3) {
                ObservableField observableField4 = bVar != null ? bVar.p : null;
                R(3, observableField4);
                iF2 = androidx.databinding.z.F(observableField4 != null ? (Integer) observableField4.e() : null);
            }
        } else {
            j3 = 0;
            j4 = 56;
            iF = 0;
            str = null;
            str2 = null;
            aVar = null;
        }
        if ((j2 & j4) != j3) {
            kotlin.jvm.internal.m.d(this.w, iF2);
        }
        if ((j2 & 48) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.u(this.x, aVar);
        }
        if ((j2 & 54) != j3) {
            in.swiggy.android.commonsui.bindingadapters.u.w(str, this.x, str2);
        }
        if ((j2 & 49) != j3) {
            kotlin.jvm.internal.m.d(this.y, iF);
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
            this.A = 32L;
        }
        C();
    }
}
