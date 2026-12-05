package in.swiggy.android.menupage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 extends androidx.databinding.z {
    public static final SparseIntArray V;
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
    public final View M;
    public final View N;
    public final ConstraintLayout O;
    public final View P;
    public final View Q;
    public final View R;
    public final View S;
    public final View T;
    public long U;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_shimmer_layout, 2);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card, 3);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_name, 4);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_cuisine, 5);
        sparseIntArray.put(in.swiggy.android.menupage.i.one_logo_iv, 6);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_outlet, 7);
        sparseIntArray.put(in.swiggy.android.menupage.i.restaurant_card_address, 8);
        sparseIntArray.put(in.swiggy.android.menupage.i.offer_widget, 9);
        sparseIntArray.put(in.swiggy.android.menupage.i.filter1, 10);
        sparseIntArray.put(in.swiggy.android.menupage.i.filter2, 11);
        sparseIntArray.put(in.swiggy.android.menupage.i.category_title, 12);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_one, 13);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_two, 14);
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_title_one, 15);
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_subtitle_one, 16);
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_title_two, 17);
        sparseIntArray.put(in.swiggy.android.menupage.i.menu_subtitle_two, 18);
        sparseIntArray.put(in.swiggy.android.menupage.i.price_slashed_one, 19);
        sparseIntArray.put(in.swiggy.android.menupage.i.price_actual_one, 20);
        sparseIntArray.put(in.swiggy.android.menupage.i.add_btn_one, 21);
        sparseIntArray.put(in.swiggy.android.menupage.i.price_slashed_two, 22);
        sparseIntArray.put(in.swiggy.android.menupage.i.price_actual_two, 23);
        sparseIntArray.put(in.swiggy.android.menupage.i.add_btn_two, 24);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_three, 25);
        sparseIntArray.put(in.swiggy.android.menupage.i.dish_four, 26);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 27, null, V);
        View view2 = (View) objArrX[21];
        View view3 = (View) objArrX[24];
        View view4 = (View) objArrX[12];
        View view5 = (View) objArrX[26];
        View view6 = (View) objArrX[13];
        View view7 = (View) objArrX[25];
        View view8 = (View) objArrX[14];
        View view9 = (View) objArrX[10];
        View view10 = (View) objArrX[11];
        View view11 = (View) objArrX[16];
        View view12 = (View) objArrX[18];
        View view13 = (View) objArrX[15];
        View view14 = (View) objArrX[17];
        View view15 = (View) objArrX[9];
        View view16 = (View) objArrX[20];
        View view17 = (View) objArrX[23];
        View view18 = (View) objArrX[19];
        View view19 = (View) objArrX[22];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        View view20 = (View) objArrX[3];
        View view21 = (View) objArrX[8];
        View view22 = (View) objArrX[5];
        View view23 = (View) objArrX[4];
        View view24 = (View) objArrX[7];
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
        this.H = view13;
        this.I = view14;
        this.J = view15;
        this.K = view16;
        this.L = view17;
        this.M = view18;
        this.N = view19;
        this.O = constraintLayout;
        this.P = view20;
        this.Q = view21;
        this.R = view22;
        this.S = view23;
        this.T = view24;
        this.U = -1L;
        constraintLayout.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.U;
            this.U = 0L;
        }
        if ((j2 & 2) != 0) {
            kotlin.jvm.internal.u.h(this.O, true, false, false);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.U != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.U = 2L;
        }
        C();
    }
}
