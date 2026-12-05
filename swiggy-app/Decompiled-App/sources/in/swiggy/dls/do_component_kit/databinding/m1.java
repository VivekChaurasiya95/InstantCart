package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class m1 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final View w;
    public final RecyclerView x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.rv_categories, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.dimOverlay, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.sideMenuGradient, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        View view2 = (View) objArrX[2];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        View view3 = (View) objArrX[3];
        this.w = view2;
        this.x = recyclerView;
        this.y = view3;
        this.z = -1L;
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
