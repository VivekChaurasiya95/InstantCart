package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class n4 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final DlsTextView x;
    public final NormalButton y;
    public final NormalButton z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.dialog_title, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.dialog_message, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        NormalButton normalButton = (NormalButton) objArrX[2];
        NormalButton normalButton2 = (NormalButton) objArrX[1];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = normalButton;
        this.z = normalButton2;
        this.A = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
        normalButton.setTag(null);
        normalButton2.setTag(null);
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
        long j2;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        if ((j2 & 1) != 0) {
            this.y.setButtonType(ButtonType.Primary);
            this.z.setButtonType(ButtonType.Secondary);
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
