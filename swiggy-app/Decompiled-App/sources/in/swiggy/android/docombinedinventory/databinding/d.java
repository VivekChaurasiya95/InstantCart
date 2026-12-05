package in.swiggy.android.docombinedinventory.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.dls.do_component_kit.databinding.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public final View A;
    public long B;
    public final d0 w;
    public final View x;
    public final View y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        C = zVar;
        zVar.Q(0, new String[]{"dls_ck_inventory_slot_group_shimmer_v2"}, new int[]{1}, new int[]{in.swiggy.dls.do_component_kit.g.dls_ck_inventory_slot_group_shimmer_v2});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.view_shimmer1, 2);
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.view_shimmer2, 3);
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.view_shimmer3, 4);
        sparseIntArray.put(in.swiggy.android.docombinedinventory.b.view_shimmer4, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, C, D);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        d0 d0Var = (d0) objArrX[1];
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[3];
        View view4 = (View) objArrX[4];
        View view5 = (View) objArrX[5];
        this.w = d0Var;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.A = view5;
        this.B = -1L;
        linearLayout.setTag(null);
        if (d0Var != null) {
            d0Var.f10148k = this;
        }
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.B = 0L;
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
            this.B = 2L;
        }
        this.w.t();
        C();
    }
}
