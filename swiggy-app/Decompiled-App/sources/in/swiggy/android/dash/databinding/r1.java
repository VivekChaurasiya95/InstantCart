package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 extends androidx.databinding.z {
    public static final SparseIntArray y;
    public final DlsTextView w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.price, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, y);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.x = -1L;
        dlsTextView.setTag(null);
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
        if (225 != i2) {
            return false;
        }
        if (obj != null) {
            defpackage.e.c();
            return false;
        }
        synchronized (this) {
            this.x |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.x;
            this.x = 0L;
        }
        if ((j2 & 3) != 0) {
            com.bumptech.glide.d.y0(this.w, null);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 2L;
        }
        C();
    }
}
