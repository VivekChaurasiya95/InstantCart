package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends s {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_free_del_icon, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_free_del_description, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_free_del_subtext, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public t(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        super(gVar, view, dlsTextView, (DlsTextView) objArrX[3], (RelativeLayout) objArrX[0]);
        this.A = -1L;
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
