package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class x6 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final ShimmerFrameLayout A;
    public long B;
    public final View w;
    public final View x;
    public final View y;
    public Boolean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item1, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item2, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view39, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view19, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view29, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view49, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, C);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[2];
        View view2 = (View) objArrX[7];
        View view3 = (View) objArrX[8];
        Object obj = objArrX[5];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj);
        }
        View view4 = (View) objArrX[9];
        Object obj2 = objArrX[3];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj2);
        }
        Object obj3 = objArrX[4];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj3);
        }
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.B = -1L;
        ((ScrollView) objArrX[0]).setTag(null);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        this.A = shimmerFrameLayout;
        shimmerFrameLayout.setTag(null);
        Object obj4 = objArrX[6];
        if (obj4 != null) {
            in.swiggy.android.clusterwidget.databinding.a.f((View) obj4);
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
        this.z = bool;
        synchronized (this) {
            this.B |= 1;
        }
        c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        long j3 = j2 & 3;
        boolean zG = j3 != 0 ? androidx.databinding.z.G(this.z) : false;
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.A, zG);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.B = 2L;
        }
        C();
    }
}
