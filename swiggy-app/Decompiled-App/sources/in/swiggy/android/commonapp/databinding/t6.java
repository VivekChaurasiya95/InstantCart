package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class t6 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final View w;
    public final View x;
    public Boolean y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view15, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, A);
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[1];
        this.w = view2;
        this.x = view3;
        this.z = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        view3.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (110 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.y = bool;
        synchronized (this) {
            this.z |= 1;
        }
        c(110);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        Boolean bool = this.y;
        long j3 = j2 & 3;
        int i2 = 0;
        if (j3 != 0) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j3 != 0) {
                j2 |= zG ? 8L : 4L;
            }
            if (!zG) {
                i2 = 4;
            }
        }
        if ((j2 & 3) != 0) {
            kotlin.jvm.internal.m.d(this.x, i2);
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
            this.z = 2L;
        }
        C();
    }
}
