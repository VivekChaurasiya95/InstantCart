package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 extends androidx.databinding.z {
    public static final SparseIntArray G;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public long F;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.header, 1);
        sparseIntArray.put(in.swiggy.android.s.view1, 2);
        sparseIntArray.put(in.swiggy.android.s.view2, 3);
        sparseIntArray.put(in.swiggy.android.s.view3, 4);
        sparseIntArray.put(in.swiggy.android.s.view4, 5);
        sparseIntArray.put(in.swiggy.android.s.view5, 6);
        sparseIntArray.put(in.swiggy.android.s.view6, 7);
        sparseIntArray.put(in.swiggy.android.s.view7, 8);
        sparseIntArray.put(in.swiggy.android.s.view8, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, G);
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[4];
        View view6 = (View) objArrX[5];
        View view7 = (View) objArrX[6];
        View view8 = (View) objArrX[7];
        View view9 = (View) objArrX[8];
        View view10 = (View) objArrX[9];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = view10;
        this.F = -1L;
        ((NestedScrollView) objArrX[0]).setTag(null);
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
            this.F = 0L;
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
            this.F = 1L;
        }
        C();
    }
}
