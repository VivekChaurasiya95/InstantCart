package in.swiggy.android.imPdp.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends z {
    public long A;
    public String w;
    public int x;
    public final CardView y;
    public final DlsTextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        this.A = -1L;
        CardView cardView = (CardView) objArrX[0];
        this.y = cardView;
        cardView.setTag(null);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.z = dlsTextView;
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
        if (21 == i2) {
            Z(((Integer) obj).intValue());
            return true;
        }
        if (47 != i2) {
            return false;
        }
        a0((String) obj);
        return true;
    }

    public final void Z(int i2) {
        this.x = i2;
        synchronized (this) {
            this.A |= 1;
        }
        c(21);
        C();
    }

    public final void a0(String str) {
        this.w = str;
        synchronized (this) {
            this.A |= 2;
        }
        c(47);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        int i2 = this.x;
        String str = this.w;
        long j3 = 5 & j2;
        long j4 = j2 & 6;
        if (j3 != 0) {
            this.y.setCardBackgroundColor(i2);
        }
        if (j4 != 0) {
            com.bumptech.glide.d.y0(this.z, str);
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
