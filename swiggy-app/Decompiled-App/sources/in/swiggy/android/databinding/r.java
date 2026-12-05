package in.swiggy.android.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.view.VisibilityControlledShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends androidx.databinding.z {
    public static final androidx.work.impl.model.z A;
    public final in.swiggy.android.commonapp.databinding.h0 w;
    public final LinearLayoutCompat x;
    public in.swiggy.android.feature.collection.viewmodel.c y;
    public long z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        A = zVar;
        zVar.Q(1, new String[]{"common_shimmer_dineout"}, new int[]{3}, new int[]{in.swiggy.android.commonapp.i.common_shimmer_dineout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, A, null);
        in.swiggy.android.commonapp.databinding.h0 h0Var = (in.swiggy.android.commonapp.databinding.h0) objArrX[3];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[2];
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) objArrX[1];
        VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayout = (VisibilityControlledShimmerFrameLayout) objArrX[0];
        this.w = h0Var;
        this.x = linearLayoutCompat;
        this.z = -1L;
        if (h0Var != null) {
            h0Var.f10148k = this;
        }
        linearLayoutCompat.setTag(null);
        linearLayoutCompat2.setTag(null);
        visibilityControlledShimmerFrameLayout.setTag(null);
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
            this.z |= 1;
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
        this.y = (in.swiggy.android.feature.collection.viewmodel.c) obj;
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
        boolean z;
        float f2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.feature.collection.viewmodel.c cVar = this.y;
        long j3 = j2 & 6;
        if (j3 == 0 || cVar == null) {
            z = false;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            z = cVar.b;
            f2 = cVar.f50377a;
        }
        if (j3 != 0) {
            this.w.Z(cVar);
            kotlin.jvm.internal.m.j0(this.x, f2);
            com.facebook.appevents.c.z0(this.x, z);
        }
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.z != 0) {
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
            this.z = 4L;
        }
        this.w.t();
        C();
    }
}
