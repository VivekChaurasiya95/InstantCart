package in.swiggy.android.mxn.databinding;

import android.util.SparseIntArray;
import android.view.View;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class k2 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.mxn.instamart.shoppingList.shimmer.a A;
    public final ShimmerFrameLayout B;
    public long C;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.image, 1);
        sparseIntArray.put(in.swiggy.android.mxn.k.title, 2);
        sparseIntArray.put(in.swiggy.android.mxn.k.subtitle, 3);
        sparseIntArray.put(in.swiggy.android.mxn.k.button, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        View view2 = (View) objArrX[4];
        View view3 = (View) objArrX[1];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.C = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[0];
        this.B = shimmerFrameLayout;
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
        this.A = (in.swiggy.android.mxn.instamart.shoppingList.shimmer.a) obj;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mxn.instamart.shoppingList.shimmer.a aVar = this.A;
        long j3 = j2 & 3;
        boolean z = (j3 == 0 || aVar == null) ? false : aVar.f59991a;
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.W(this.B, z);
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
            this.C = 2L;
        }
        C();
    }
}
