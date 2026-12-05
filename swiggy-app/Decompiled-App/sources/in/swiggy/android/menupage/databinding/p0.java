package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public long G;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.search_shimmer, 1);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_icon, 2);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_name, 3);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_price, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_info, 5);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_image, 6);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_icon2, 7);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_name2, 8);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_price2, 9);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_info2, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_image2, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 12, null, H);
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[7];
        View view4 = (View) objArrX[6];
        View view5 = (View) objArrX[11];
        View view6 = (View) objArrX[5];
        View view7 = (View) objArrX[10];
        View view8 = (View) objArrX[3];
        View view9 = (View) objArrX[8];
        View view10 = (View) objArrX[4];
        View view11 = (View) objArrX[9];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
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
        this.G = -1L;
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
        if (225 != i2) {
            return false;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.G = 0L;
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
            this.G = 2L;
        }
        C();
    }
}
