package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final View A;
    public final View B;
    public in.swiggy.android.discovery.pageviewmodels.k C;
    public final ShimmerFrameLayout D;
    public long E;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item1, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item2, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item3, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item4, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item5, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item6, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view1, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view2, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view3, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view4, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.horizontal_line, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view6, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, F);
        View view2 = (View) objArrX[12];
        Object obj = objArrX[2];
        if (obj != null) {
            x.a((View) obj);
        }
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            x.a((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            x.a((View) obj3);
        }
        Object obj4 = objArrX[5];
        if (obj4 != null) {
            x.a((View) obj4);
        }
        Object obj5 = objArrX[6];
        if (obj5 != null) {
            x.a((View) obj5);
        }
        Object obj6 = objArrX[7];
        if (obj6 != null) {
            x.a((View) obj6);
        }
        View view3 = (View) objArrX[8];
        View view4 = (View) objArrX[9];
        View view5 = (View) objArrX[10];
        View view6 = (View) objArrX[11];
        View view7 = (View) objArrX[13];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.E = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.D = shimmerFrameLayout;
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
                this.E |= 1;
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
            this.E |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.E |= 4;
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
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.C;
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
            com.facebook.appevents.c.z0(this.D, z4);
        }
        if ((j2 & 12) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.D, z2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 8L;
        }
        C();
    }
}
