package in.swiggy.android.dls.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.z;
import in.swiggy.android.dls.bottomhalfcards.TopRoundedCardView;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends c {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dls.k.parent_container, 1);
        sparseIntArray.put(in.swiggy.android.dls.k.close_halfcard, 2);
        sparseIntArray.put(in.swiggy.android.dls.k.cardview_container, 3);
        sparseIntArray.put(in.swiggy.android.dls.k.nestedScrollView, 4);
        sparseIntArray.put(in.swiggy.android.dls.k.bottom_sheet_content, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, C);
        super(gVar, view, (FrameLayout) objArrX[5], (TopRoundedCardView) objArrX[3], (ImageView) objArrX[2], (NestedScrollView) objArrX[4], (LinearLayout) objArrX[1]);
        this.B = -1L;
        ((CoordinatorLayout) objArrX[0]).setTag(null);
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
