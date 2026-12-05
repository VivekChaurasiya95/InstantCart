package in.swiggy.android.filters.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public final DlsIcon x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.filters.f.top_chevron, 1);
        sparseIntArray.put(in.swiggy.android.filters.f.view1, 2);
        sparseIntArray.put(in.swiggy.android.filters.f.tool_tip_text, 3);
        sparseIntArray.put(in.swiggy.android.filters.f.tooltip_cross_icon, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, null, A);
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsIcon dlsIcon = (DlsIcon) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsIcon;
        this.y = view2;
        this.z = -1L;
        constraintLayout.setTag(null);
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
            this.z = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 1L;
        }
        C();
    }
}
