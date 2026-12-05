package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_tooltip_kit.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends l {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(q0.background_iv, 1);
        sparseIntArray.put(q0.logo, 2);
        sparseIntArray.put(q0.tooltip_text, 3);
        sparseIntArray.put(q0.cta, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 5, null, D);
        super(view, (AppCompatImageView) objArrX[1], (AppCompatImageView) objArrX[2], (ConstraintLayout) objArrX[0], gVar, (DlsTextView) objArrX[4], (DlsTextView) objArrX[3]);
        this.C = -1L;
        this.z.setTag(null);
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
