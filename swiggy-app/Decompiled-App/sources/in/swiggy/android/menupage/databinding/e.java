package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends androidx.databinding.z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public in.swiggy.android.feature.search.facets.u A;
    public long B;
    public final View w;
    public final LinearLayoutCompat x;
    public final in.swiggy.android.widgets.primaryfilters.databinding.c y;
    public final ShimmerFrameLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(17);
        C = zVar;
        zVar.Q(1, new String[]{"shimmer_primary_facet"}, new int[]{16}, new int[]{in.swiggy.android.widgets.primaryfilters.e.shimmer_primary_facet});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.dummy_shimmer_layout, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, C, D);
        View view2 = (View) objArrX[3];
        Object obj = objArrX[9];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj);
        }
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrX[2];
        LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) objArrX[1];
        in.swiggy.android.widgets.primaryfilters.databinding.c cVar = (in.swiggy.android.widgets.primaryfilters.databinding.c) objArrX[16];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.w = view2;
        this.x = linearLayoutCompat;
        this.y = cVar;
        this.z = shimmerFrameLayout;
        this.B = -1L;
        view2.setTag(null);
        linearLayoutCompat.setTag(null);
        linearLayoutCompat2.setTag(null);
        Object obj2 = objArrX[10];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj2);
        }
        Object obj3 = objArrX[11];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj3);
        }
        Object obj4 = objArrX[12];
        if (obj4 != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj4);
        }
        Object obj5 = objArrX[13];
        if (obj5 != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj5);
        }
        Object obj6 = objArrX[14];
        if (obj6 != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj6);
        }
        Object obj7 = objArrX[15];
        if (obj7 != null) {
            in.swiggy.android.clusterwidget.databinding.a.b((View) obj7);
        }
        Object obj8 = objArrX[4];
        if (obj8 != null) {
        }
        Object obj9 = objArrX[5];
        if (obj9 != null) {
        }
        Object obj10 = objArrX[6];
        if (obj10 != null) {
        }
        Object obj11 = objArrX[7];
        if (obj11 != null) {
        }
        Object obj12 = objArrX[8];
        if (obj12 != null) {
        }
        if (cVar != null) {
            cVar.f10148k = this;
        }
        shimmerFrameLayout.setTag(null);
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
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.feature.search.facets.u) obj;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float f2;
        float f3;
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.feature.search.facets.u uVar = this.A;
        long j3 = j2 & 6;
        boolean z4 = false;
        if (j3 != 0) {
            if (uVar != null) {
                z = uVar.b;
                f2 = uVar.f50381f;
                z2 = uVar.f50378c;
                f3 = uVar.f50377a;
            } else {
                f2 = 0.0f;
                f3 = 0.0f;
                z = false;
                z2 = false;
            }
            if (j3 != 0) {
                j2 = z2 ? j2 | 16 : j2 | 8;
            }
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
            z = false;
            z2 = false;
        }
        if ((j2 & 16) != 0) {
            z3 = !(uVar != null ? uVar.f50379d : false);
        } else {
            z3 = false;
        }
        long j4 = 6 & j2;
        if (j4 != 0 && z2) {
            z4 = z3;
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            kotlin.jvm.internal.m.j0(this.x, f3);
            com.facebook.appevents.c.z0(this.x, z);
            kotlin.jvm.internal.m.j0(this.y.f10142e, f2);
            com.facebook.appevents.c.z0(this.y.f10142e, z4);
            this.y.Z(Boolean.valueOf(z4));
        }
        if ((j2 & 4) != 0) {
            ShimmerFrameLayout shimmerFrameLayout = this.z;
            shimmerFrameLayout.getClass();
            ViewParent parent = shimmerFrameLayout.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 4L;
        }
        this.y.t();
        C();
    }
}
