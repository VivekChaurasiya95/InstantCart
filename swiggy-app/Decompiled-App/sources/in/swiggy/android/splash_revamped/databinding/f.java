package in.swiggy.android.splash_revamped.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.view.VisibilityControlledShimmerFrameLayout;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends z {
    public static final SparseIntArray M;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public int I;
    public Boolean J;
    public final VisibilityControlledShimmerFrameLayout K;
    public long L;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_containerr, 1);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.linear_easy_access, 2);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view, 3);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view2, 4);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view3, 5);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view4, 6);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.linear_easy_access2, 7);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view5, 8);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view6, 9);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view7, 10);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view8, 11);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.linear_layout, 12);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view9, 13);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view10, 14);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view11, 15);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.shimmer_facets_bg_view12, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 17, null, M);
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[14];
        View view4 = (View) objArrX[15];
        View view5 = (View) objArrX[16];
        View view6 = (View) objArrX[4];
        View view7 = (View) objArrX[5];
        View view8 = (View) objArrX[6];
        View view9 = (View) objArrX[8];
        View view10 = (View) objArrX[9];
        View view11 = (View) objArrX[10];
        View view12 = (View) objArrX[11];
        View view13 = (View) objArrX[13];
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
        this.L = -1L;
        VisibilityControlledShimmerFrameLayout visibilityControlledShimmerFrameLayout = (VisibilityControlledShimmerFrameLayout) objArrX[0];
        this.K = visibilityControlledShimmerFrameLayout;
        visibilityControlledShimmerFrameLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (96 == i2) {
            this.J = (Boolean) obj;
            synchronized (this) {
                this.L |= 1;
            }
            c(96);
            C();
            return true;
        }
        if (115 != i2) {
            return false;
        }
        this.I = ((Integer) obj).intValue();
        synchronized (this) {
            this.L |= 2;
        }
        c(115);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0043 A[PHI: r0
  0x0043: PHI (r0v3 long) = (r0v2 long), (r0v8 long) binds: [B:16:0x002d, B:23:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        int i2;
        synchronized (this) {
            j2 = this.L;
            this.L = 0L;
        }
        Boolean bool = this.J;
        int i3 = this.I;
        long j3 = j2 & 5;
        int i4 = 0;
        if (j3 != 0) {
            z = bool != null;
            if (j3 != 0) {
                j2 = z ? j2 | 64 : j2 | 32;
            }
        } else {
            z = false;
        }
        long j4 = j2 & 64;
        if (j4 != 0) {
            boolean zG = z.G(bool);
            if (j4 != 0) {
                j2 |= zG ? 16L : 8L;
            }
            if (zG) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 0;
        }
        long j5 = 5 & j2;
        if (j5 != 0) {
            i4 = z ? i2 : 8;
        }
        if ((j2 & 6) != 0) {
            m.j0(this.K, i3);
        }
        if (j5 != 0) {
            m.d(this.K, i4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.L != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.L = 4L;
        }
        C();
    }
}
