package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final View A;
    public long B;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.pl_image, 1);
        sparseIntArray.put(in.swiggy.android.mxn.k.pl_text1, 2);
        sparseIntArray.put(in.swiggy.android.mxn.k.pl_text2, 3);
        sparseIntArray.put(in.swiggy.android.mxn.k.pl_text3, 4);
        sparseIntArray.put(in.swiggy.android.mxn.k.pl_text4, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, C);
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[4];
        View view6 = (View) objArrX[5];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = -1L;
        ((ShimmerFrameLayout) objArrX[0]).setTag(null);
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
            this.B = 0L;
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
