package in.swiggy.android.imPdp.databinding;

import android.view.View;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends z {
    public final MaterialTextView A;
    public long B;
    public String w;
    public int x;
    public int y;
    public final MaterialCardView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 2, null, null);
        this.B = -1L;
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.z = materialCardView;
        materialCardView.setTag(null);
        MaterialTextView materialTextView = (MaterialTextView) objArrX[1];
        this.A = materialTextView;
        materialTextView.setTag(null);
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
        if (104 == i2) {
            ((Boolean) obj).booleanValue();
            return true;
        }
        if (31 == i2) {
            a0(((Integer) obj).intValue());
            return true;
        }
        if (199 != i2) {
            return false;
        }
        c0((String) obj);
        return true;
    }

    public final void Z(int i2) {
        this.y = i2;
        synchronized (this) {
            this.B |= 1;
        }
        c(21);
        C();
    }

    public final void a0(int i2) {
        this.x = i2;
        synchronized (this) {
            this.B |= 4;
        }
        c(31);
        C();
    }

    public final void c0(String str) {
        this.w = str;
        synchronized (this) {
            this.B |= 8;
        }
        c(199);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        int i2 = this.y;
        int i3 = this.x;
        String str = this.w;
        long j3 = 17 & j2;
        long j4 = 20 & j2;
        long j5 = j2 & 24;
        if (j3 != 0) {
            this.z.setCardBackgroundColor(i2);
        }
        if (j5 != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if (j4 != 0) {
            this.A.setTextColor(i3);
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
            this.B = 16L;
        }
        C();
    }
}
