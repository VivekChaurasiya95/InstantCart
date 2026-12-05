package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class q6 extends androidx.databinding.z {
    public static final SparseIntArray K;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public int G;
    public boolean H;
    public boolean I;
    public long J;
    public final ShimmerFrameLayout w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.linear_root, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_1, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_3, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_31, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_32, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_4, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_5, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_6, 10);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_srdbd_item_7, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, K);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        View view2 = (View) objArrX[4];
        View view3 = (View) objArrX[1];
        View view4 = (View) objArrX[6];
        View view5 = (View) objArrX[7];
        View view6 = (View) objArrX[8];
        View view7 = (View) objArrX[9];
        View view8 = (View) objArrX[10];
        View view9 = (View) objArrX[11];
        View view10 = (View) objArrX[2];
        this.w = shimmerFrameLayout;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.A = view5;
        this.B = view6;
        this.C = view7;
        this.D = view8;
        this.E = view9;
        this.F = view10;
        this.J = -1L;
        shimmerFrameLayout.setTag(null);
        view3.setTag(null);
        view10.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (178 == i2) {
            a0(((Integer) obj).intValue());
            return true;
        }
        if (24 == i2) {
            Z(((Boolean) obj).booleanValue());
            return true;
        }
        if (187 != i2) {
            return false;
        }
        c0(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.I = z;
        synchronized (this) {
            this.J |= 2;
        }
        c(24);
        C();
    }

    public final void a0(int i2) {
        this.G = i2;
        synchronized (this) {
            this.J |= 1;
        }
        c(178);
        C();
    }

    public final void c0(boolean z) {
        this.H = z;
        synchronized (this) {
            this.J |= 4;
        }
        c(187);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        int i2 = this.G;
        boolean z = this.I;
        boolean z2 = this.H;
        long j3 = 9 & j2;
        long j4 = 10 & j2;
        long j5 = j2 & 12;
        if (j3 != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if (j5 != 0) {
            com.facebook.appevents.c.z0(this.y, z2);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.z0(this.F, z);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 8L;
        }
        C();
    }
}
