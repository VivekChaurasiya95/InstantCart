package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class u6 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public Boolean A;
    public Boolean B;
    public final ScrollView C;
    public long D;
    public final ShimmerFrameLayout w;
    public final ShimmerFrameLayout x;
    public final View y;
    public Boolean z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item1, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item2, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item3, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view_item4, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_container, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.view2, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, E);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[2];
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) objArrX[1];
        View view2 = (View) objArrX[9];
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
        this.x = shimmerFrameLayout2;
        this.y = view2;
        this.D = -1L;
        shimmerFrameLayout.setTag(null);
        ScrollView scrollView = (ScrollView) objArrX[0];
        this.C = scrollView;
        scrollView.setTag(null);
        ((ConstraintLayout) objArrX[3]).setTag(null);
        shimmerFrameLayout2.setTag(null);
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
        this.A = bool;
        synchronized (this) {
            this.D |= 2;
        }
        c(77);
        C();
    }

    public final void a0(Boolean bool) {
        this.B = bool;
        synchronized (this) {
            this.D |= 1;
        }
        c(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE);
        C();
    }

    public final void c0(Boolean bool) {
        this.z = bool;
        synchronized (this) {
            this.D |= 4;
        }
        c(223);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        Boolean bool = this.B;
        Boolean bool2 = this.A;
        Boolean bool3 = this.z;
        long j3 = 9 & j2;
        boolean zG = j3 != 0 ? androidx.databinding.z.G(bool) : false;
        long j4 = 10 & j2;
        long j5 = j2 & 12;
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.w, zG);
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.x, zG);
        }
        if (j5 != 0) {
            kotlin.jvm.internal.m.e(this.C, bool3);
        }
        if (j4 != 0) {
            kotlin.jvm.internal.m.e(this.x, bool2);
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
            this.D = 8L;
        }
        C();
    }
}
