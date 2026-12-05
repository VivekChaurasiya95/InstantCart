package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final ConstraintLayout C;
    public final View D;
    public in.swiggy.android.discovery.pageviewmodels.k E;
    public final ShimmerFrameLayout F;
    public long G;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.offer_top_shimmer, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.offer_top_shimmer_2, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.offer_top_shimmer_3, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_text, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_divider, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.offer_item_shimmer_1, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.offer_item_shimmer_2, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.offer_item_shimmer_3, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, H);
        View view2 = (View) objArrX[7];
        View view3 = (View) objArrX[8];
        View view4 = (View) objArrX[9];
        View view5 = (View) objArrX[2];
        View view6 = (View) objArrX[3];
        View view7 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view8 = (View) objArrX[6];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = constraintLayout;
        this.D = view8;
        this.G = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.F = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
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
                this.G |= 1;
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
            this.G |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.G |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        boolean zV4;
        boolean z2;
        in.swiggy.android.discovery.usecases.o oVarK4;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.E;
        long j4 = j2 & 15;
        if (j4 != 0) {
            if (kVar != null) {
                oVarK4 = kVar.k4();
                j3 = 0;
            } else {
                j3 = 0;
                oVarK4 = null;
            }
            zV4 = ((j2 & 12) == j3 || oVarK4 == null) ? false : oVarK4.v4();
            ObservableBoolean observableBoolean = oVarK4 != null ? oVarK4.Z : null;
            R(1, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j4 != 0) {
                j2 = z ? j2 | 32 : j2 | 16;
            }
        } else {
            j3 = 0;
            z = false;
            zV4 = false;
        }
        if ((j2 & 32) == j3) {
            z2 = false;
        } else {
            in.swiggy.android.discovery.usecases.o0 o0VarT4 = kVar != null ? kVar.t4() : null;
            ObservableBoolean observableBoolean2 = o0VarT4 != null ? o0VarT4.v4 : null;
            R(0, observableBoolean2);
            if (observableBoolean2 != null) {
                z2 = observableBoolean2.b;
            } else {
                z2 = false;
            }
        }
        long j5 = 15 & j2;
        if (j5 == j3 || !z) {
            z2 = false;
        }
        if (j5 != j3) {
            com.facebook.appevents.c.z0(this.F, z2);
        }
        if ((j2 & 12) != j3) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.F, zV4);
        }
        if ((j2 & 8) != j3) {
            kotlin.jvm.internal.u.f(this.C, true, false);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 8L;
        }
        C();
    }
}
