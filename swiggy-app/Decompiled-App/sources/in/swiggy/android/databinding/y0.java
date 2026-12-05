package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 extends androidx.databinding.z {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.iv_empty_section_content_illustration, 1);
        sparseIntArray.put(in.swiggy.android.s.tv_empty_section_content_description, 2);
        sparseIntArray.put(in.swiggy.android.s.button_container, 3);
        sparseIntArray.put(in.swiggy.android.s.action_button, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, x);
        this.w = -1L;
        ((CardView) objArrX[0]).setTag(null);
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
            this.w = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.w = 1L;
        }
        C();
    }
}
