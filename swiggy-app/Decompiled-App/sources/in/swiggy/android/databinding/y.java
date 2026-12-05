package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.view.VisibilityControlledShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public long E;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.rdp_shimmer_linear, 1);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer1, 2);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer2, 3);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer3, 4);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer4, 5);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer5, 6);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer6, 7);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer7, 8);
        sparseIntArray.put(in.swiggy.android.s.view_shimmer8, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, F);
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[3];
        View view4 = (View) objArrX[4];
        View view5 = (View) objArrX[5];
        View view6 = (View) objArrX[6];
        View view7 = (View) objArrX[7];
        View view8 = (View) objArrX[8];
        View view9 = (View) objArrX[9];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = -1L;
        ((VisibilityControlledShimmerFrameLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.E = 0L;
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
            this.E = 1L;
        }
        C();
    }
}
