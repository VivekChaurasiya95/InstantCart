package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends z {
    public static final SparseIntArray J;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public long I;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_image_card, 1);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_theme_label, 2);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_theme_chip_1, 3);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_theme_chip_2, 4);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_theme_chip_3, 5);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_mobile_label, 6);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_mobile_field, 7);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_message_label, 8);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_message_line_1, 9);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_message_line_2, 10);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_message_chip_1, 11);
        sparseIntArray.put(in.swiggy.android.imPdp.m.shimmer_message_chip_2, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, null, J);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[11];
        View view4 = (View) objArrX[12];
        View view5 = (View) objArrX[8];
        View view6 = (View) objArrX[9];
        View view7 = (View) objArrX[10];
        View view8 = (View) objArrX[7];
        View view9 = (View) objArrX[6];
        View view10 = (View) objArrX[3];
        View view11 = (View) objArrX[4];
        View view12 = (View) objArrX[5];
        View view13 = (View) objArrX[2];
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
        this.I = -1L;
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
            this.I = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 1L;
        }
        C();
    }
}
