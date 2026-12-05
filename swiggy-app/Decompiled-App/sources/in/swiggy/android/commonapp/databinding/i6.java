package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class i6 extends androidx.databinding.z {
    public static final SparseIntArray L;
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
    public long K;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_container0, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_1, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h0, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h1, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h2, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_2, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h44, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h5, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h6, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_3, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h00, 11);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h11, 12);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h22, 13);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_4, 14);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h000, 15);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h111, 16);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h222, 17);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_footer_container, 18);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_footer_h0, 19);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_footer_h1, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 21, null, L);
        View view2 = (View) objArrX[19];
        View view3 = (View) objArrX[20];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[11];
        View view6 = (View) objArrX[15];
        View view7 = (View) objArrX[4];
        View view8 = (View) objArrX[12];
        View view9 = (View) objArrX[16];
        View view10 = (View) objArrX[5];
        View view11 = (View) objArrX[13];
        View view12 = (View) objArrX[17];
        View view13 = (View) objArrX[7];
        View view14 = (View) objArrX[8];
        View view15 = (View) objArrX[9];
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
        this.K = -1L;
        ((ShimmerFrameLayout) objArrX[0]).setTag(null);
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
            this.K = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 1L;
        }
        C();
    }
}
