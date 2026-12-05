package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends i1 {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_now_on_one_title, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_now_on_one_description, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.now_on_one_icon, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, C);
        super(gVar, view, (ConstraintLayout) objArrX[0], (DlsTextView) objArrX[2], (DlsTextView) objArrX[1], (AppCompatImageView) objArrX[3]);
        this.B = -1L;
        this.w.setTag(null);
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
