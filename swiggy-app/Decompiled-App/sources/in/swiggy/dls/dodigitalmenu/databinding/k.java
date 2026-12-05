package in.swiggy.dls.dodigitalmenu.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends z {
    public static final SparseIntArray E;
    public final View A;
    public final View B;
    public final View C;
    public long D;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.imageView, 1);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view7, 2);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view8, 3);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view9, 4);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view1, 5);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view2, 6);
        sparseIntArray.put(in.swiggy.dls.dodigitalmenu.c.view3, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, E);
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[5];
        View view4 = (View) objArrX[6];
        View view5 = (View) objArrX[7];
        View view6 = (View) objArrX[2];
        View view7 = (View) objArrX[3];
        View view8 = (View) objArrX[4];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
            this.D = 0L;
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
