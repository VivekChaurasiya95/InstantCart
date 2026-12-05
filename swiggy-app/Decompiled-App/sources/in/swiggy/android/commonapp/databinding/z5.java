package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class z5 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z y;
    public static final SparseIntArray z;
    public final in.swiggy.android.widgets.primaryfilters.databinding.c w;
    public long x;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        y = zVar;
        zVar.Q(1, new String[]{"shimmer_primary_facet"}, new int[]{2}, new int[]{in.swiggy.android.widgets.primaryfilters.e.shimmer_primary_facet});
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_container_1, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_container_2, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, y, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.x = -1L;
        ((LinearLayoutCompat) objArrX[1]).setTag(null);
        in.swiggy.android.widgets.primaryfilters.databinding.c cVar = (in.swiggy.android.widgets.primaryfilters.databinding.c) objArrX[2];
        this.w = cVar;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        if ((j2 & 1) != 0) {
            this.w.Z(Boolean.TRUE);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.w.p();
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
        this.w.t();
        C();
    }
}
