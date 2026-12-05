package in.swiggy.android.commonapp.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class n6 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final ConstraintLayout w;
    public final g4 x;
    public in.swiggy.android.feature.search.v y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(2);
        A = zVar;
        zVar.Q(0, new String[]{"item_search_query_im"}, new int[]{1}, new int[]{in.swiggy.android.commonapp.i.item_search_query_im});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, A, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        g4 g4Var = (g4) objArrX[1];
        this.w = constraintLayout;
        this.x = g4Var;
        this.z = -1L;
        constraintLayout.setTag(null);
        if (g4Var != null) {
            g4Var.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.search.v vVar = (in.swiggy.android.feature.search.v) obj;
        R(1, vVar);
        this.y = vVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.feature.search.v vVar = this.y;
        long j3 = j2 & 6;
        in.swiggy.android.searchpagecommons.o oVarD5 = (j3 == 0 || vVar == null) ? null : vVar.d5();
        if (j3 != 0) {
            this.x.Z(oVarD5);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        this.x.t();
        C();
    }
}
