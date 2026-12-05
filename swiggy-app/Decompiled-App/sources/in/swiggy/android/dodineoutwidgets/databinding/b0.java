package in.swiggy.android.dodineoutwidgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends a0 {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.tv_booking_slots_header, 3);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.booking_slots_header_separator, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 5, null, D);
        super(gVar, viewArr[0], (FrameLayout) objArrY[2], (ConstraintLayout) objArrY[0], (View) objArrY[4], (LinearLayout) objArrY[1], (DlsTextView) objArrY[3]);
        this.C = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.z.setTag(null);
        L(viewArr);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 1L;
        }
        C();
    }
}
