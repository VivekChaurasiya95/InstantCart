package in.swiggy.android.imPdp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends z {
    public static final SparseIntArray G;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public Boolean E;
    public long F;
    public final ShimmerFrameLayout w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imPdp.m.view1, 1);
        sparseIntArray.put(in.swiggy.android.imPdp.m.view2, 2);
        sparseIntArray.put(in.swiggy.android.imPdp.m.view3, 3);
        sparseIntArray.put(in.swiggy.android.imPdp.m.view4, 4);
        sparseIntArray.put(in.swiggy.android.imPdp.m.view5, 5);
        sparseIntArray.put(in.swiggy.android.imPdp.m.view6, 6);
        sparseIntArray.put(in.swiggy.android.imPdp.m.view7, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, G);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[4];
        View view6 = (View) objArrX[5];
        View view7 = (View) objArrX[6];
        View view8 = (View) objArrX[7];
        this.w = shimmerFrameLayout;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.A = view5;
        this.B = view6;
        this.C = view7;
        this.D = view8;
        this.F = -1L;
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
        if (105 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.F |= 1;
        }
        c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        long j3 = j2 & 3;
        boolean zG = j3 != 0 ? z.G(this.E) : false;
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.w, zG);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.F != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.F = 2L;
        }
        C();
    }
}
