package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends androidx.databinding.z {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.coupon_code_v2_card_constraints_shimmer, 1);
        sparseIntArray.put(in.swiggy.android.s.coupon_logo_shimmer, 2);
        sparseIntArray.put(in.swiggy.android.s.coupon_code_shimmer, 3);
        sparseIntArray.put(in.swiggy.android.s.apply_label_shimmer, 4);
        sparseIntArray.put(in.swiggy.android.s.coupon_title_shimmer, 5);
        sparseIntArray.put(in.swiggy.android.s.coupon_description_shimmer, 6);
        sparseIntArray.put(in.swiggy.android.s.plus_more_shimmer, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, x);
        CardView cardView = (CardView) objArrX[0];
        this.w = -1L;
        cardView.setTag(null);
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
