package in.swiggy.android.docamerapaybill.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.g;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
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
        sparseIntArray.put(in.swiggy.android.docamerapaybill.c.guideline, 6);
        sparseIntArray.put(in.swiggy.android.docamerapaybill.c.coupon_code_v2_layout, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, C);
        this.B = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        View view2 = (View) objArrX[1];
        this.w = view2;
        view2.setTag(null);
        View view3 = (View) objArrX[2];
        this.x = view3;
        view3.setTag(null);
        View view4 = (View) objArrX[3];
        this.y = view4;
        view4.setTag(null);
        View view5 = (View) objArrX[4];
        this.z = view5;
        view5.setTag(null);
        View view6 = (View) objArrX[5];
        this.A = view6;
        view6.setTag(null);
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
        int i2;
        int i3;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        long j3 = j2 & 1;
        if (j3 != 0) {
            i2 = in.swiggy.android.dls.f.colorBackgroundSecondary;
            i3 = in.swiggy.android.dls.f.colorBackgroundPrimary;
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.c0(this.w, i3);
            com.facebook.appevents.c.c0(this.x, i2);
            com.facebook.appevents.c.c0(this.y, i2);
            com.facebook.appevents.c.c0(this.z, i2);
            com.facebook.appevents.c.c0(this.A, i2);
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
            this.B = 1L;
        }
        C();
    }
}
