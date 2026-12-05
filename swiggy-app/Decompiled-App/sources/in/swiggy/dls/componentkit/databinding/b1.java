package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 extends a1 {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_more_outlets_divider, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_more_outlets_text, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.list_item_more_outlets_icon, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b1(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        super(gVar, view, relativeLayout, view2, (DlsTextView) objArrX[2]);
        this.A = -1L;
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
