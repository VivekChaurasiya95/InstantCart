package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.view.SwiggyVegToggle;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final View w;
    public final SwiggyVegToggle x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.veg_toggle_button, 1);
        sparseIntArray.put(in.swiggy.android.menupage.i.line, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        View view2 = (View) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        SwiggyVegToggle swiggyVegToggle = (SwiggyVegToggle) objArrX[1];
        this.w = view2;
        this.x = swiggyVegToggle;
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
            this.y = 2L;
        }
        C();
    }
}
