package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class v6 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final ScrollView A;
    public final ShimmerFrameLayout B;
    public long C;
    public final ShimmerFrameLayout w;
    public Boolean x;
    public Boolean y;
    public Boolean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item1, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item2, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item3, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item4, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_container, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, D);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[1];
        Object obj = objArrX[4];
        if (obj != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj);
        }
        Object obj2 = objArrX[5];
        if (obj2 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj2);
        }
        Object obj3 = objArrX[6];
        if (obj3 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj3);
        }
        Object obj4 = objArrX[7];
        if (obj4 != null) {
            in.swiggy.android.clusterwidget.databinding.a.e((View) obj4);
        }
        this.w = shimmerFrameLayout;
        this.C = -1L;
        ScrollView scrollView = (ScrollView) objArrX[0];
        this.A = scrollView;
        scrollView.setTag(null);
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[2];
        this.B = shimmerFrameLayout2;
        shimmerFrameLayout2.setTag(null);
        ((ConstraintLayout) objArrX[3]).setTag(null);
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
        if (105 == i2) {
            a0((Boolean) obj);
            return true;
        }
        if (77 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (223 != i2) {
            return false;
        }
        c0((Boolean) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.y = bool;
        synchronized (this) {
            this.C |= 2;
        }
        c(77);
        C();
    }

    public final void a0(Boolean bool) {
        this.z = bool;
        synchronized (this) {
            this.C |= 1;
        }
        c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        C();
    }

    public final void c0(Boolean bool) {
        this.x = bool;
        synchronized (this) {
            this.C |= 4;
        }
        c(223);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        Boolean bool = this.z;
        Boolean bool2 = this.y;
        Boolean bool3 = this.x;
        long j3 = 9 & j2;
        boolean zG = j3 != 0 ? androidx.databinding.z.G(bool) : false;
        long j4 = 10 & j2;
        if ((j2 & 12) != 0) {
            kotlin.jvm.internal.m.e(this.A, bool3);
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.B, zG);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.w, zG);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.e(this.w, bool2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 8L;
        }
        C();
    }
}
