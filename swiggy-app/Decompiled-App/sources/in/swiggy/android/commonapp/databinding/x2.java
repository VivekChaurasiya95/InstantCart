package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import in.swiggy.android.view.VisibilityControlledShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class x2 extends androidx.databinding.z {
    public static final SparseIntArray N;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public final View I;
    public final View J;
    public final View K;
    public final View L;
    public long M;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_containerr, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h0, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h1, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_search_bar, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.linear_easy_access, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view2, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view3, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view4, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.linear_easy_access2, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view5, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view6, 13);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view7, 14);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view8, 15);
        sparseIntArray.put(in.swiggy.android.commonapp.h.linear_layout, 16);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view9, 17);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view10, 18);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view11, 19);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_facets_bg_view12, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 21, null, N);
        View view2 = (View) objArrX[4];
        View view3 = (View) objArrX[7];
        View view4 = (View) objArrX[18];
        View view5 = (View) objArrX[19];
        View view6 = (View) objArrX[20];
        View view7 = (View) objArrX[8];
        View view8 = (View) objArrX[9];
        View view9 = (View) objArrX[10];
        View view10 = (View) objArrX[12];
        View view11 = (View) objArrX[13];
        View view12 = (View) objArrX[14];
        View view13 = (View) objArrX[15];
        View view14 = (View) objArrX[17];
        View view15 = (View) objArrX[2];
        View view16 = (View) objArrX[3];
        View view17 = (View) objArrX[5];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = view10;
        this.F = view11;
        this.G = view12;
        this.H = view13;
        this.I = view14;
        this.J = view15;
        this.K = view16;
        this.L = view17;
        this.M = -1L;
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
            this.M = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.M = 1L;
        }
        C();
    }
}
