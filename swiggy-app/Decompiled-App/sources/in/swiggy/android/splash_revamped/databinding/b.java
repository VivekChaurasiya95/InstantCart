package in.swiggy.android.splash_revamped.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.impl.model.z;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends a {
    public static final z E;
    public static final SparseIntArray F;
    public long D;

    static {
        z zVar = new z(6);
        E = zVar;
        zVar.Q(0, new String[]{"home_shimmer_discovery_without_address_bar_and_search"}, new int[]{2}, new int[]{in.swiggy.android.splash_revamped.d.home_shimmer_discovery_without_address_bar_and_search});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.aggregated_shimmer, 1);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.addressBarItem, 3);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.aggregated_top_nav_shimmer_strip, 4);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.splash_text_loader_viewstub, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, E, F);
        super(gVar, view, (AddressSelectorItem) objArrX[3], (ConstraintLayout) objArrX[0], (View) objArrX[1], new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]), (f) objArrX[2], new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]));
        this.D = -1L;
        this.x.setTag(null);
        this.z.f6555e = this;
        f fVar = this.A;
        if (fVar != null) {
            fVar.f10148k = this;
        }
        this.B.f6555e = this;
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
            this.D |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.A.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.D = 0L;
        }
        this.A.h();
        androidx.databinding.z zVar = (androidx.databinding.z) this.z.b;
        if (zVar != null) {
            zVar.h();
        }
        androidx.databinding.z zVar2 = (androidx.databinding.z) this.B.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.A.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        this.A.t();
        C();
    }
}
