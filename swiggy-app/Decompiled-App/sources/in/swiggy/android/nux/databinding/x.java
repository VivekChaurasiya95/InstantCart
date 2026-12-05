package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final ImageView w;
    public in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b x;
    public k y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.card_box, 2);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_box, 3);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_lyt, 4);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_child, 5);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_one, 6);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_two, 7);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_three, 8);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_four, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 10, null, A);
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = imageView;
        this.z = -1L;
        imageView.setTag(null);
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
        Z((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar) {
        this.x = bVar;
        synchronized (this) {
            this.z |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        k kVar;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar = this.x;
        long j3 = j2 & 3;
        if (j3 == 0 || bVar == null) {
            kVar = null;
        } else {
            kVar = this.y;
            if (kVar == null) {
                kVar = new k(1);
                this.y = kVar;
            }
            kVar.b = bVar;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.w, kVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 2L;
        }
        C();
    }
}
