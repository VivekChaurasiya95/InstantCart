package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final DlsTextView x;
    public String y;
    public String z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.card, 3);
        sparseIntArray.put(in.swiggy.android.s.circular_progress_indicator, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.A = -1L;
        frameLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (188 == i2) {
            this.z = (String) obj;
            synchronized (this) {
                this.A |= 1;
            }
            c(188);
            C();
            return true;
        }
        if (121 != i2) {
            return false;
        }
        this.y = (String) obj;
        synchronized (this) {
            this.A |= 2;
        }
        c(121);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        String str = this.z;
        String str2 = this.y;
        long j3 = 5 & j2;
        if ((j2 & 6) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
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
