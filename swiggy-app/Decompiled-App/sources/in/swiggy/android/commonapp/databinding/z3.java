package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class z3 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final View A;
    public final View B;
    public final View C;
    public in.swiggy.android.discovery.pageviewmodels.k D;
    public final ShimmerFrameLayout E;
    public long F;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_back_btn, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_title, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_pass_hero_shimmer, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_pass_label_1, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_pass_content_1, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_pass_label_2, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.item_pass_content_2, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, G);
        View view2 = (View) objArrX[5];
        View view3 = (View) objArrX[7];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[4];
        View view6 = (View) objArrX[6];
        View view7 = (View) objArrX[1];
        View view8 = (View) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.F = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.E = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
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
                this.F |= 1;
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
            this.F |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.F |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        boolean z2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.D;
        long j3 = j2 & 15;
        boolean z3 = false;
        if (j3 != 0) {
            in.swiggy.android.discovery.usecases.o oVarK4 = kVar != null ? kVar.k4() : null;
            ObservableBoolean observableBoolean = oVarK4 != null ? oVarK4.Z : null;
            R(1, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            if (j3 != 0) {
                j2 = z ? j2 | 32 : j2 | 16;
            }
        } else {
            z = false;
        }
        if ((j2 & 32) == 0) {
            z2 = false;
        } else {
            in.swiggy.android.discovery.usecases.o0 o0VarT4 = kVar != null ? kVar.t4() : null;
            ObservableBoolean observableBoolean2 = o0VarT4 != null ? o0VarT4.w4 : null;
            R(0, observableBoolean2);
            if (observableBoolean2 != null) {
                z2 = observableBoolean2.b;
            } else {
                z2 = false;
            }
        }
        long j4 = j2 & 15;
        if (j4 != 0 && z) {
            z3 = z2;
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.E, z3);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 8L;
        }
        C();
    }
}
