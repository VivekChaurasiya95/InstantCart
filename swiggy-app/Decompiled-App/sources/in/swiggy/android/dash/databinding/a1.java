package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class a1 extends androidx.databinding.z {
    public static final SparseIntArray z;
    public final DlsTextView w;
    public String x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.root_layout, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, z);
        CardView cardView = (CardView) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = dlsTextView;
        this.y = -1L;
        cardView.setTag(null);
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
        if (199 != i2) {
            return false;
        }
        Z((String) obj);
        return true;
    }

    public final void Z(String str) {
        this.x = str;
        synchronized (this) {
            this.y |= 1;
        }
        c(199);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        String str = this.x;
        if ((j2 & 3) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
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
