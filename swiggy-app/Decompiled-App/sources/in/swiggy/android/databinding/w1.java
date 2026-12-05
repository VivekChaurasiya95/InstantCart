package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public String w;
    public final DlsTextView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.progress_layout, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        this.y = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.x = dlsTextView;
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (152 != i2) {
            return false;
        }
        this.w = (String) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(152);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        String str = this.w;
        if ((j2 & 3) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
