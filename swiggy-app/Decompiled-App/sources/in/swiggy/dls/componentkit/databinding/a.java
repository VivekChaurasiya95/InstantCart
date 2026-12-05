package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends androidx.databinding.z {
    public final MaterialTextView w;
    public String x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        MaterialTextView materialTextView = (MaterialTextView) objArrX[1];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        this.w = materialTextView;
        this.y = -1L;
        materialTextView.setTag(null);
        materialCardView.setTag(null);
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
        long j3 = 2 & j2;
        int i2 = j3 != 0 ? in.swiggy.android.dls.f.textAppearanceBody3Bold : 0;
        if ((j2 & 3) != 0) {
            com.bumptech.glide.d.y0(this.w, str);
        }
        if (j3 != 0) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.y(this.w, i2);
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
