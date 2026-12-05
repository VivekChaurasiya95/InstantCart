package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public Boolean G;
    public long H;
    public final ShimmerFrameLayout w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.layout1, 2);
        sparseIntArray.put(in.swiggy.android.menupage.i.view1, 3);
        sparseIntArray.put(in.swiggy.android.menupage.i.layout2, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.view2, 5);
        sparseIntArray.put(in.swiggy.android.menupage.i.view3, 6);
        sparseIntArray.put(in.swiggy.android.menupage.i.view4, 7);
        sparseIntArray.put(in.swiggy.android.menupage.i.view5, 8);
        sparseIntArray.put(in.swiggy.android.menupage.i.view6, 9);
        sparseIntArray.put(in.swiggy.android.menupage.i.view7, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.view8, 11);
        sparseIntArray.put(in.swiggy.android.menupage.i.view9, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, I);
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[5];
        View view4 = (View) objArrX[6];
        View view5 = (View) objArrX[7];
        View view6 = (View) objArrX[8];
        View view7 = (View) objArrX[9];
        View view8 = (View) objArrX[10];
        View view9 = (View) objArrX[11];
        View view10 = (View) objArrX[12];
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
        this.H = -1L;
        relativeLayout.setTag(null);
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
        if (101 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.H |= 1;
        }
        c(101);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.G;
        if ((j2 & 3) != 0) {
            kotlin.jvm.internal.m.e(this.w, bool);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 2L;
        }
        C();
    }
}
