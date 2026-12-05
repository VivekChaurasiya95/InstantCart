package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_tooltip_kit.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(q0.dinecash_title, 1);
        sparseIntArray.put(q0.description, 2);
        sparseIntArray.put(q0.dinecash_thumbnail_iv, 3);
        sparseIntArray.put(q0.dinecash_close_iv, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 5, null, D);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        super(view, (AppCompatImageView) objArrX[4], (AppCompatImageView) objArrX[3], (ConstraintLayout) objArrX[0], gVar, dlsTextView, (DlsTextView) objArrX[1]);
        this.C = -1L;
        this.A.setTag(null);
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
