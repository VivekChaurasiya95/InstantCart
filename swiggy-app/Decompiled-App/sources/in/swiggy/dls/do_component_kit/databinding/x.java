package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class x extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ConstraintLayout w;
    public final RecyclerView x;
    public final View y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.card_container, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.features_recycler_view, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.gradient_view, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, B);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        RecyclerView recyclerView = (RecyclerView) objArrX[2];
        View view2 = (View) objArrX[3];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.w = constraintLayout;
        this.x = recyclerView;
        this.y = view2;
        this.z = frameLayout;
        this.A = -1L;
        frameLayout.setTag(null);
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
