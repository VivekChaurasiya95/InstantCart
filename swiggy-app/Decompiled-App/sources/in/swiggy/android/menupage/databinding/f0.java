package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends androidx.databinding.z {
    public static final SparseIntArray x;
    public long w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        x = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.pure_veg_icon, 1);
        sparseIntArray.put(in.swiggy.android.menupage.i.veg_icon, 2);
        sparseIntArray.put(in.swiggy.android.menupage.i.egg_icon, 3);
        sparseIntArray.put(in.swiggy.android.menupage.i.non_veg_icon, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.chip_text, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, x);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = -1L;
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
        if (225 != i2) {
            return false;
        }
        if (obj == null) {
            return true;
        }
        defpackage.e.c();
        return false;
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
            this.w = 2L;
        }
        C();
    }
}
