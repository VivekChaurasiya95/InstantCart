package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final SparseIntArray T;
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
    public final View O;
    public final View P;
    public in.swiggy.android.discovery.loader.a Q;
    public final ShimmerFrameLayout R;
    public long S;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.shimmer_text, 2);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_1_view_1, 3);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_1_view_2, 4);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_1_view_3, 5);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_1_view_4, 6);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_2_view_1, 7);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_2_view_2, 8);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_2_view_3, 9);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_2_view_4, 10);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.mxn_view_1, 11);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.mxn_view_2, 12);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_3_view_1, 13);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_3_view_2, 14);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_3_view_3, 15);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_3_view_4, 16);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_4_view_1, 17);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_4_view_2, 18);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_4_view_3, 19);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.bottom_group_4_view_4, 20);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.mxn_view_3, 21);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.mxn_view_4, 22);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 23, null, T);
        View view2 = (View) objArrX[3];
        View view3 = (View) objArrX[4];
        View view4 = (View) objArrX[5];
        View view5 = (View) objArrX[6];
        View view6 = (View) objArrX[7];
        View view7 = (View) objArrX[8];
        View view8 = (View) objArrX[9];
        View view9 = (View) objArrX[10];
        View view10 = (View) objArrX[13];
        View view11 = (View) objArrX[14];
        View view12 = (View) objArrX[15];
        View view13 = (View) objArrX[16];
        View view14 = (View) objArrX[17];
        View view15 = (View) objArrX[18];
        View view16 = (View) objArrX[19];
        View view17 = (View) objArrX[20];
        View view18 = (View) objArrX[11];
        View view19 = (View) objArrX[12];
        View view20 = (View) objArrX[21];
        View view21 = (View) objArrX[22];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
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
        this.O = view20;
        this.P = view21;
        this.S = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.R = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        constraintLayout.setTag(null);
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
        this.Q = (in.swiggy.android.discovery.loader.a) obj;
        synchronized (this) {
            this.S |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.S;
            this.S = 0L;
        }
        in.swiggy.android.discovery.loader.a aVar = this.Q;
        long j3 = j2 & 3;
        boolean zBooleanValue = (j3 == 0 || aVar == null) ? false : ((Boolean) aVar.b.getF87262a()).booleanValue();
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.R, zBooleanValue);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.S != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.S = 2L;
        }
        C();
    }
}
