package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class a6 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public static final androidx.work.impl.model.z z;
    public final k4 w;
    public boolean x;
    public long y;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        z = zVar;
        zVar.Q(0, new String[]{"item_toolbar_shimmer"}, new int[]{2}, new int[]{in.swiggy.android.commonapp.i.item_toolbar_shimmer});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.quicks_list_shimmer, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_container_2, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, z, A);
        Object obj = objArrX[1];
        if (obj != null) {
            View view2 = (View) obj;
            int i2 = in.swiggy.android.commonapp.h.quicks_shimmer;
            View viewU = com.facebook.appevents.c.u(view2, i2);
            if (viewU != null) {
                y5.a(viewU);
                i2 = in.swiggy.android.commonapp.h.quicks_shimmer_2;
                View viewU2 = com.facebook.appevents.c.u(view2, i2);
                if (viewU2 != null) {
                    y5.a(viewU2);
                    i2 = in.swiggy.android.commonapp.h.quicks_shimmer_3;
                    View viewU3 = com.facebook.appevents.c.u(view2, i2);
                    if (viewU3 != null) {
                        y5.a(viewU3);
                        i2 = in.swiggy.android.commonapp.h.spacer_view;
                        if (com.facebook.appevents.c.u(view2, i2) != null) {
                        }
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(view2.getResources().getResourceName(i2)));
            throw null;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        k4 k4Var = (k4) objArrX[2];
        this.w = k4Var;
        this.y = -1L;
        constraintLayout.setTag(null);
        if (k4Var != null) {
            k4Var.f10148k = this;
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
            this.y |= 1;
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
        if (171 != i2) {
            return false;
        }
        Z(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z2) {
        this.x = z2;
        synchronized (this) {
            this.y |= 2;
        }
        c(171);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        boolean z2 = this.x;
        if ((j2 & 6) != 0) {
            this.w.Z(z2);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.y != 0) {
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
            this.y = 4L;
        }
        this.w.t();
        C();
    }
}
