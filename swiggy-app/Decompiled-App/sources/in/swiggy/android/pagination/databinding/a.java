package in.swiggy.android.pagination.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.pagination.c;
import in.swiggy.android.pagination.f;
import in.swiggy.android.pagination.viewmodels.g;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray z;
    public g w;
    public final CardView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(f.image, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, z);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.y = -1L;
        CardView cardView = (CardView) objArrX[1];
        this.x = cardView;
        cardView.setTag(null);
        constraintLayout.setTag(null);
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
        this.w = (g) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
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
        g gVar = this.w;
        long j3 = j2 & 3;
        c cVar = (j3 == 0 || gVar == null) ? null : gVar.f61633a;
        if (j3 != 0) {
            com.facebook.appevents.c.o0(this.x, cVar);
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
