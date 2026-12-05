package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class t1 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final MaterialCardView A;
    public long B;
    public final View w;
    public final DlsTextView x;
    public final DLSLottieAnimationView y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.root_card_container, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.constraint_layout, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.pay_modal_offer_item_recycler_view, 3);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.lottie, 4);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.divider, 5);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.extra_info, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, C);
        View view2 = (View) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[1];
        this.w = view2;
        this.x = dlsTextView;
        this.y = dLSLottieAnimationView;
        this.z = recyclerView;
        this.A = materialCardView;
        this.B = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
