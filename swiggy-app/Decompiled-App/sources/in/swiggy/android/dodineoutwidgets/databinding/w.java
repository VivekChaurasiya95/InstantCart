package in.swiggy.android.dodineoutwidgets.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends v {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.strip_logo, 1);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.strip_separator, 2);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.strip_icon, 3);
        sparseIntArray.put(in.swiggy.android.dodineoutwidgets.d.strip_text, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        super(gVar, view, (AppCompatImageView) objArrX[3], (AppCompatImageView) objArrX[1], (View) objArrX[2], (DlsTextView) objArrX[4]);
        this.B = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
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
            this.B = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 1L;
        }
        C();
    }
}
