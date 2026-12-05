package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.view.dietindicator.VegClassifierImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 extends e1 {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.veg_classifier_icon, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.dish_item_name, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, B);
        super(gVar, view, (DlsTextView) objArrX[2], (LinearLayout) objArrX[0], (VegClassifierImageView) objArrX[1]);
        this.A = -1L;
        this.x.setTag(null);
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
        synchronized (this) {
            this.A = 0L;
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
            this.A = 1L;
        }
        C();
    }
}
