package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class v4 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final ConstraintLayout w;
    public in.swiggy.android.feature.collection.k0 x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.cl_container, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.iv_empty_list, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.empty_resto_title, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.empty_resto_subtitle, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[0];
        this.w = constraintLayout;
        this.y = -1L;
        constraintLayout.setTag(null);
        constraintLayout2.setTag(null);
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
            this.y |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.feature.collection.k0) obj);
        return true;
    }

    public final void Z(in.swiggy.android.feature.collection.k0 k0Var) {
        R(0, k0Var);
        this.x = k0Var;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.feature.collection.k0 k0Var = this.x;
        long j3 = j2 & 3;
        in.swiggy.android.feature.collection.v vVar = (j3 == 0 || k0Var == null) ? null : new in.swiggy.android.feature.collection.v(k0Var, 10);
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, vVar);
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
            this.y = 2L;
        }
        C();
    }
}
