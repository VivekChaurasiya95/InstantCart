package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class y6 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final View A;
    public Boolean B;
    public final ShimmerFrameLayout C;
    public long D;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view39, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view499, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view9, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view19, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view199, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view49, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view4999, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, null, E);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view2 = (View) objArrX[7];
        View view3 = (View) objArrX[8];
        Object obj = objArrX[3];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj);
        }
        View view4 = (View) objArrX[9];
        Object obj2 = objArrX[4];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj2);
        }
        View view5 = (View) objArrX[10];
        View view6 = (View) objArrX[6];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.D = -1L;
        ((ScrollView) objArrX[0]).setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.C = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        Object obj3 = objArrX[5];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj3);
        }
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
        if (105 != i2) {
            return false;
        }
        Z((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.D |= 1;
        }
        c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        long j3 = j2 & 3;
        boolean zG = j3 != 0 ? androidx.databinding.z.G(this.B) : false;
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.C, zG);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 2L;
        }
        C();
    }
}
