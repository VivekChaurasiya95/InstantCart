package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.icon.DlsIcon;

/* JADX INFO: loaded from: classes4.dex */
public final class k4 extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsIcon w;
    public final View x;
    public boolean y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.title, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_header_h1, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        View view2 = (View) objArrX[3];
        this.w = dlsIcon;
        this.x = view2;
        this.z = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsIcon.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (171 != i2) {
            return false;
        }
        Z(((Boolean) obj).booleanValue());
        return true;
    }

    public final void Z(boolean z) {
        this.y = z;
        synchronized (this) {
            this.z |= 1;
        }
        c(171);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        boolean z = this.y;
        if ((j2 & 3) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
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
