package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 extends androidx.databinding.z {
    public static final SparseIntArray y;
    public final View w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.gradient_image_view, 1);
        sparseIntArray.put(in.swiggy.android.s.show_me_more_tv, 2);
        sparseIntArray.put(in.swiggy.android.s.next_bt, 3);
        sparseIntArray.put(in.swiggy.android.s.next_bt_linear_layout, 4);
        sparseIntArray.put(in.swiggy.android.s.next_tv, 5);
        sparseIntArray.put(in.swiggy.android.s.icon_iv, 6);
        sparseIntArray.put(in.swiggy.android.s.steps_tv, 7);
        sparseIntArray.put(in.swiggy.android.s.progress_linear_layout, 8);
        sparseIntArray.put(in.swiggy.android.s.progress, 9);
        sparseIntArray.put(in.swiggy.android.s.remaining_progress, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, y);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[10];
        this.w = view2;
        this.x = -1L;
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
            this.x = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}
