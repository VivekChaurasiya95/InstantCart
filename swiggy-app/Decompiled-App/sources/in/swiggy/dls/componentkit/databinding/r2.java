package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class r2 extends q2 {
    public static final SparseIntArray z;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.tooltip_text, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, z);
        super(gVar, view, (LinearLayout) objArrX[0], (DlsTextView) objArrX[1]);
        this.y = -1L;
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
            this.y = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 1L;
        }
        C();
    }
}
