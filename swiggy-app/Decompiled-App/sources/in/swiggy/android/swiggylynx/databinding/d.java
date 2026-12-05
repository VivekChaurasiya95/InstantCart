package in.swiggy.android.swiggylynx.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.button.TextButton;
import in.swiggy.android.swiggylynx.e;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends c {
    public static final SparseIntArray B;
    public long A;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(e.dialog_container, 2);
        sparseIntArray.put(e.title, 3);
        sparseIntArray.put(e.closeIcon, 4);
        sparseIntArray.put(e.subTitleCircle1, 5);
        sparseIntArray.put(e.subTitle1, 6);
        sparseIntArray.put(e.subTitleCircle2, 7);
        sparseIntArray.put(e.subTitle2, 8);
        sparseIntArray.put(e.buttonNegative, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 10, null, B);
        TextButton textButton = (TextButton) objArrX[9];
        NormalButton normalButton = (NormalButton) objArrX[1];
        ImageView imageView = (ImageView) objArrX[4];
        super(gVar, view, textButton, normalButton, imageView);
        this.A = -1L;
        this.x.setTag(null);
        ((CardView) objArrX[0]).setTag(null);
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
            this.x.setButtonSize(NormalButtonSize.Large);
            this.x.setButtonType(ButtonType.Primary);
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
