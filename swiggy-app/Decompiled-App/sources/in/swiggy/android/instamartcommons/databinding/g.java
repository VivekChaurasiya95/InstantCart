package in.swiggy.android.instamartcommons.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray C;
    public final in.swiggy.android.imshoppinglist.shoppingListV2.popup.g A;
    public long B;
    public final DlsTextView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public in.swiggy.android.instamartcommons.imReels.fragment.k z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.error_icon, 2);
        sparseIntArray.put(in.swiggy.android.instamartcommons.d.error_message, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 4, null, C);
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = dlsTextView;
        this.x = appCompatImageView;
        this.y = dlsTextView2;
        this.B = -1L;
        dlsTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        K(view);
        this.A = new in.swiggy.android.imshoppinglist.shoppingListV2.popup.g(this, 7);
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
        Z((in.swiggy.android.instamartcommons.imReels.fragment.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.instamartcommons.imReels.fragment.k kVar) {
        this.z = kVar;
        synchronized (this) {
            this.B |= 1;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        if ((j2 & 2) != 0) {
            com.facebook.appevents.c.o0(this.w, this.A);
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
            this.B = 2L;
        }
        C();
    }
}
