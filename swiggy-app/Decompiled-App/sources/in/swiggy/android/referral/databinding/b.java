package in.swiggy.android.referral.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.referral.xml.views.ReferralErrorView;
import in.swiggy.android.referral.xml.views.ReferralShimmerView;
import in.swiggy.android.referral.xml.views.ReferralTopBarView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.referral.e.shimmerContainer, 2);
        sparseIntArray.put(in.swiggy.android.referral.e.stickyToolbar, 3);
        sparseIntArray.put(in.swiggy.android.referral.e.errorContainer, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 5, null, D);
        super(gVar, view, (ReferralErrorView) objArrX[4], (RecyclerView) objArrX[1], (FrameLayout) objArrX[0], (ReferralShimmerView) objArrX[2], (ReferralTopBarView) objArrX[3]);
        this.C = -1L;
        this.x.setTag(null);
        this.y.setTag(null);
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
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (156 != i2) {
            return false;
        }
        a0((in.swiggy.android.referral.xml.models.d) obj);
        return true;
    }

    @Override // in.swiggy.android.referral.databinding.a
    public final void a0(in.swiggy.android.referral.xml.models.d dVar) {
        this.B = dVar;
        synchronized (this) {
            this.C |= 2;
        }
        c(156);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        ObservableArrayList observableArrayList;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.referral.xml.models.d dVar = this.B;
        long j3 = 4 & j2;
        in.swiggy.android.feature.rating.sampling.ui.e eVar = null;
        HashMap map = j3 != 0 ? in.swiggy.android.referral.xml.adapter.b.f62681a : null;
        long j4 = 7 & j2;
        if (j4 != 0) {
            in.swiggy.android.feature.rating.sampling.ui.e eVar2 = ((j2 & 6) == 0 || dVar == null) ? null : dVar.b;
            ObservableArrayList observableArrayList2 = dVar != null ? dVar.f62690a : null;
            T(0, observableArrayList2);
            observableArrayList = observableArrayList2;
            eVar = eVar2;
        } else {
            observableArrayList = null;
        }
        if (j3 != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.x, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.x, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 6) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.x, eVar);
        }
        if (j4 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.x, observableArrayList);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 4L;
        }
        C();
    }
}
