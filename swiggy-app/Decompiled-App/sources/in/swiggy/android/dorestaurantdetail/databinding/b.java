package in.swiggy.android.dorestaurantdetail.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.f;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray B;
    public long A;
    public final View w;
    public final View x;
    public final View y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dorestaurantdetail.b.rdp_shimmer_linear, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, B);
        View view2 = (View) objArrX[1];
        View view3 = (View) objArrX[2];
        View view4 = (View) objArrX[3];
        View view5 = (View) objArrX[4];
        this.w = view2;
        this.x = view3;
        this.y = view4;
        this.z = view5;
        this.A = -1L;
        ((NestedScrollView) objArrX[0]).setTag(null);
        view2.setTag(null);
        view3.setTag(null);
        view4.setTag(null);
        view5.setTag(null);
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
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        long j3 = j2 & 1;
        int i2 = j3 != 0 ? f.colorBackgroundSecondary : 0;
        if (j3 != 0) {
            com.facebook.appevents.c.c0(this.w, i2);
            com.facebook.appevents.c.c0(this.x, i2);
            com.facebook.appevents.c.c0(this.y, i2);
            com.facebook.appevents.c.c0(this.z, i2);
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
            this.A = 1L;
        }
        C();
    }
}
