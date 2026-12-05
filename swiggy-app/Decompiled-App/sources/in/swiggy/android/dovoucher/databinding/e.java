package in.swiggy.android.dovoucher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final SparseIntArray D;
    public final View A;
    public final View B;
    public long C;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dovoucher.b.image_container, 1);
        sparseIntArray.put(in.swiggy.android.dovoucher.b.veg_classifier_icon, 2);
        sparseIntArray.put(in.swiggy.android.dovoucher.b.item_name, 3);
        sparseIntArray.put(in.swiggy.android.dovoucher.b.price, 4);
        sparseIntArray.put(in.swiggy.android.dovoucher.b.description, 5);
        sparseIntArray.put(in.swiggy.android.dovoucher.b.tnc, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        View view2 = (View) objArrX[5];
        View view3 = (View) objArrX[1];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view6 = (View) objArrX[6];
        View view7 = (View) objArrX[2];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = view6;
        this.B = view7;
        this.C = -1L;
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.C = 0L;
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
            this.C = 1L;
        }
        C();
    }
}
