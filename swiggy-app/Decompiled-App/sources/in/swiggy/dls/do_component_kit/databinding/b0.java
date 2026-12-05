package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final in.swiggy.android.dls.databinding.e w;
    public final in.swiggy.android.dls.databinding.e x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.guest_dropdown_section, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.date_dropdown_section, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        Object obj = objArrX[2];
        in.swiggy.android.dls.databinding.e eVarA = obj != null ? in.swiggy.android.dls.databinding.e.a((View) obj) : null;
        Object obj2 = objArrX[1];
        in.swiggy.android.dls.databinding.e eVarA2 = obj2 != null ? in.swiggy.android.dls.databinding.e.a((View) obj2) : null;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = eVarA;
        this.x = eVarA2;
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
