package in.swiggy.android.imPdp.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends z {
    public String w;
    public final DlsTextView x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        this.y = -1L;
        ((CardView) objArrX[0]).setTag(null);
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
        if (20 != i2) {
            return false;
        }
        Z((String) obj);
        return true;
    }

    public final void Z(String str) {
        this.w = str;
        synchronized (this) {
            this.y |= 1;
        }
        c(20);
        C();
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
