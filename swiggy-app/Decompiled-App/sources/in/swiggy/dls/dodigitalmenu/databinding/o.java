package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends z {
    public static final SparseIntArray E;
    public final View A;
    public final View B;
    public final View C;
    public long D;
    public final ShimmerFrameLayout w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.titleView, 1);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view1, 2);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.titleView4, 3);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view3, 4);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view5, 5);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view6, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, E);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[3];
        View view4 = (View) objArrX[2];
        View view5 = (View) objArrX[4];
        View view6 = (View) objArrX[5];
        View view7 = (View) objArrX[6];
        this.w = shimmerFrameLayout;
        this.x = view2;
        this.y = view3;
        this.z = view4;
        this.A = view5;
        this.B = view6;
        this.C = view7;
        this.D = -1L;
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
        long j2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        if ((j2 & 1) != 0) {
            in.swiggy.android.dodigitalmenu.bindings.d.c(this.w, Boolean.TRUE);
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
            this.D = 1L;
        }
        C();
    }
}
