package in.swiggy.android.dogallery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final SparseIntArray J;
    public final View A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final View G;
    public final View H;
    public long I;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dogallery.e.gallery_shimmer_linear, 1);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer1, 2);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer12, 3);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer2, 4);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer3, 5);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer4, 6);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer5, 7);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer6, 8);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer7, 9);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer8, 10);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer9, 11);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer10, 12);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_shimmer11, 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 14, null, J);
        View view2 = (View) objArrX[2];
        View view3 = (View) objArrX[12];
        View view4 = (View) objArrX[13];
        View view5 = (View) objArrX[3];
        View view6 = (View) objArrX[4];
        View view7 = (View) objArrX[5];
        View view8 = (View) objArrX[6];
        View view9 = (View) objArrX[7];
        View view10 = (View) objArrX[8];
        View view11 = (View) objArrX[9];
        View view12 = (View) objArrX[10];
        View view13 = (View) objArrX[11];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = view8;
        this.D = view9;
        this.E = view10;
        this.F = view11;
        this.G = view12;
        this.H = view13;
        this.I = -1L;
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
            this.I = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 1L;
        }
        C();
    }
}
