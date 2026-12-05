package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class q extends androidx.databinding.z {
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
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_items_container, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item_1, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view1, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view2, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item_2, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view3, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view4, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item_3, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view5, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view6, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_item_4, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view7, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view8, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 14, null, F);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[4];
        View view4 = (View) objArrX[6];
        View view5 = (View) objArrX[7];
        View view6 = (View) objArrX[9];
        View view7 = (View) objArrX[10];
        View view8 = (View) objArrX[12];
        View view9 = (View) objArrX[13];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = -1L;
        shimmerFrameLayout.setTag(null);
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
