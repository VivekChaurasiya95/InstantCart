package in.swiggy.android.instamart_tooltip_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_tooltip_kit.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends h {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(q0.new_badge, 1);
        sparseIntArray.put(q0.title_text_view, 2);
        sparseIntArray.put(q0.description_text_view, 3);
        sparseIntArray.put(q0.trailing_image_view, 4);
        sparseIntArray.put(q0.close_icon, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, D);
        DlsIcon dlsIcon = (DlsIcon) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        super(gVar, view, dlsIcon, dlsTextView, (ConstraintLayout) objArrX[0], (DlsTextView) objArrX[2], (AppCompatImageView) objArrX[4]);
        this.C = -1L;
        this.y.setTag(null);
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
