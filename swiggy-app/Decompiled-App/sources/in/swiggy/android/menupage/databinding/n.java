package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public final DlsTextView x;
    public in.swiggy.android.menupage.subpages.couponcard.viewmodels.a y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.tnc_icon, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.z = -1L;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
        this.y = (in.swiggy.android.menupage.subpages.couponcard.viewmodels.a) obj;
        synchronized (this) {
            this.z |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.menupage.subpages.couponcard.viewmodels.a aVar = this.y;
        String str2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.b : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = aVar != null ? aVar.f56571c : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str2 = (String) observableField2.e();
                }
            }
        } else {
            str = null;
        }
        if ((14 & j2) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & 13) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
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
