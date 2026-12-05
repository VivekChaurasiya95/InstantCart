package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends androidx.databinding.z {
    public static final SparseIntArray I;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public long H;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_shimmer_layout, 1);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_bg, 2);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card, 3);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_name, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_cuisine, 5);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_outlet, 6);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_address, 7);
        sparseIntArray.put(in.swiggy.android.menupage.i.offer_widget, 8);
        sparseIntArray.put(in.swiggy.android.menupage.i.filter1, 9);
        sparseIntArray.put(in.swiggy.android.menupage.i.filter2, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.divider, 11);
        sparseIntArray.put(in.swiggy.android.menupage.i.category_title, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 13, null, I);
        View view2 = (View) objArrX[12];
        View view3 = (View) objArrX[11];
        View view4 = (View) objArrX[9];
        View view5 = (View) objArrX[10];
        View view6 = (View) objArrX[8];
        View view7 = (View) objArrX[2];
        View view8 = (View) objArrX[3];
        View view9 = (View) objArrX[7];
        View view10 = (View) objArrX[5];
        View view11 = (View) objArrX[4];
        View view12 = (View) objArrX[6];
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
        this.G = view12;
        this.H = -1L;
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
            this.H = 0L;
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
