package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class r1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final ConstraintLayout w;
    public final RecyclerView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.rv_popup, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.w = constraintLayout;
        this.x = recyclerView;
        this.y = -1L;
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
            this.y = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 1L;
        }
        C();
    }
}
