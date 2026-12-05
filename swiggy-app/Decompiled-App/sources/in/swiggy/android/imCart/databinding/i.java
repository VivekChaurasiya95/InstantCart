package in.swiggy.android.imCart.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.z;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.imCart.m0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends h {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(m0.dialog_container, 1);
        sparseIntArray.put(m0.title, 2);
        sparseIntArray.put(m0.description, 3);
        sparseIntArray.put(m0.id_clear_cart, 4);
        sparseIntArray.put(m0.id_go_back, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 6, null, B);
        NormalButton normalButton = (NormalButton) objArrX[4];
        NormalButton normalButton2 = (NormalButton) objArrX[5];
        MaterialCardView materialCardView = (MaterialCardView) objArrX[0];
        super(gVar, view, normalButton, normalButton2, materialCardView);
        this.A = -1L;
        this.y.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.A = 0L;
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
            this.A = 1L;
        }
        C();
    }
}
