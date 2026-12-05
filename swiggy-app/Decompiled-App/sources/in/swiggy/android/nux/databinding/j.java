package in.swiggy.android.nux.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final ImageView w;
    public final ConstraintLayout x;
    public in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e y;
    public i z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.nux.f.half_rect, 2);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_rect_card, 3);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_card, 4);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_child, 5);
        sparseIntArray.put(in.swiggy.android.nux.f.round_view, 6);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_view_one, 7);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_view_two, 8);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_view_three, 9);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_view_four, 10);
        sparseIntArray.put(in.swiggy.android.nux.f.shimmer_card3, 11);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_outer_view_one, 12);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_outer_view_two, 13);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_outer_view_three, 14);
        sparseIntArray.put(in.swiggy.android.nux.f.rect_outer_view_four, 15);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, null, B);
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.w = imageView;
        this.x = constraintLayout;
        this.A = -1L;
        imageView.setTag(null);
        constraintLayout.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.y = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        i iVar;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = this.y;
        long j3 = 7 & j2;
        int iF = 0;
        i iVar2 = null;
        if (j3 != 0) {
            if ((j2 & 6) == 0 || eVar == null) {
                iVar = null;
            } else {
                iVar = this.z;
                if (iVar == null) {
                    iVar = new i(0);
                    this.z = iVar;
                }
                iVar.b = eVar;
            }
            ObservableField observableField = eVar != null ? eVar.B : null;
            R(0, observableField);
            iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            iVar2 = iVar;
        }
        if ((j2 & 6) != 0) {
            com.facebook.appevents.c.o0(this.w, iVar2);
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.d(this.x, iF);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 4L;
        }
        C();
    }
}
