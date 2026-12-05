package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends k {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_radio, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_text, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.booking_fees, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.secondary_sub_text, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.seats_left, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dot_separator, 7);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.view_menu, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, H);
        super(gVar, view, (DlsTextView) objArrX[4], (View) objArrX[7], (ConstraintLayout) objArrX[0], (RadioButton) objArrX[2], (DlsTextView) objArrX[3], (DlsTextView) objArrX[6], (DlsTextView) objArrX[5], (NormalButton) objArrX[1], (DlsTextView) objArrX[8]);
        this.G = -1L;
        this.y.setTag(null);
        this.D.setTag(null);
        K(view);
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
        long j2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        if ((j2 & 1) != 0) {
            this.D.setButtonType(ButtonType.Positive);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 1L;
        }
        C();
    }
}
