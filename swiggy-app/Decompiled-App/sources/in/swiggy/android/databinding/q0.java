package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes6.dex */
public final class q0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public in.swiggy.android.feature.collection.viewmodel.c A;
    public long B;
    public final in.swiggy.android.commonapp.databinding.h0 w;
    public final View x;
    public final View y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        C = zVar;
        zVar.Q(1, new String[]{"common_shimmer_dineout"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.common_shimmer_dineout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.masthead_shimmer, 3);
        sparseIntArray.put(in.swiggy.android.s.linear_horizontal_shimmer, 4);
        sparseIntArray.put(in.swiggy.android.s.view3, 5);
        sparseIntArray.put(in.swiggy.android.s.linear_horizontal2, 6);
        sparseIntArray.put(in.swiggy.android.s.linear_horizontal3, 7);
        sparseIntArray.put(in.swiggy.android.s.view4, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, C, D);
        in.swiggy.android.commonapp.databinding.h0 h0Var = (in.swiggy.android.commonapp.databinding.h0) objArrX[2];
        View view2 = (View) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view3 = (View) objArrX[5];
        View view4 = (View) objArrX[8];
        this.w = h0Var;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.B = -1L;
        if (h0Var != null) {
            h0Var.f10148k = this;
        }
        ((LinearLayout) objArrX[0]).setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.collection.viewmodel.c) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.viewmodel.c cVar) {
        this.A = cVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.c cVar = this.A;
        if ((j2 & 6) != 0) {
            this.w.Z(cVar);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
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
            this.B = 4L;
        }
        this.w.t();
        C();
    }
}
