package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final ShimmerFrameLayout A;
    public long B;
    public final View w;
    public final View x;
    public final View y;
    public in.swiggy.android.discovery.pageviewmodels.k z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_row_1, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_row_2, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_row_3, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view1, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view2, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.horizontal_line, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, C);
        View view2 = (View) objArrX[7];
        Object obj = objArrX[2];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj);
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj3);
        }
        View view3 = (View) objArrX[5];
        View view4 = (View) objArrX[6];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.B = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.A = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        ((ConstraintLayout) objArrX[1]).setTag(null);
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
                this.B |= 1;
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
            this.B |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.B |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.z;
        long j3 = j2 & 15;
        boolean z4 = false;
        if (j3 != 0) {
            in.swiggy.android.discovery.usecases.o oVarK4 = kVar != null ? kVar.k4() : null;
            boolean zV4 = ((j2 & 12) == 0 || oVarK4 == null) ? false : oVarK4.v4();
            ObservableBoolean observableBoolean = oVarK4 != null ? oVarK4.Z : null;
            R(1, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 = z ? j2 | 32 : j2 | 16;
            }
            z2 = zV4;
        } else {
            z = false;
            z2 = false;
        }
        if ((j2 & 32) == r4) {
            z3 = false;
        } else {
            in.swiggy.android.discovery.usecases.o0 o0VarT4 = kVar != null ? kVar.t4() : null;
            ObservableBoolean observableBoolean2 = o0VarT4 != null ? o0VarT4.A4 : null;
            R(0, observableBoolean2);
            if (observableBoolean2 != null) {
                z3 = observableBoolean2.b;
            } else {
                z3 = false;
            }
        }
        long j4 = 15 & j2;
        if (j4 != r4 && z) {
            z4 = z3;
        }
        if (j4 != r4) {
            com.facebook.appevents.c.z0(this.A, z4);
        }
        if ((j2 & 12) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.A, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 8L;
        }
        C();
    }
}
