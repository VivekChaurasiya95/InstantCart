package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: classes8.dex */
public final class w1 extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final ImageView A;
    public final MaterialCardView B;
    public long C;
    public final ImageView w;
    public final MaterialCardView x;
    public final ImageView y;
    public final MaterialCardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.icon3_layout, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.icon3, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.icon2_layout, 3);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.icon2, 4);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.icon1_layout, 5);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.icon1, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, D);
        ImageView imageView = (ImageView) objArrX[6];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[5];
        ImageView imageView2 = (ImageView) objArrX[4];
        MaterialCardView materialCardView2 = (MaterialCardView) objArrX[3];
        ImageView imageView3 = (ImageView) objArrX[2];
        MaterialCardView materialCardView3 = (MaterialCardView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = imageView;
        this.x = materialCardView;
        this.y = imageView2;
        this.z = materialCardView2;
        this.A = imageView3;
        this.B = materialCardView3;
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
        if (225 != i2) {
            return false;
        }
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
            this.C = 2L;
        }
        C();
    }
}
