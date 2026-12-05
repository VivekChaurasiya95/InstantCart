package in.swiggy.android.pnrscan.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.pnrscan.y;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public String B;
    public long C;
    public final NormalButton w;
    public final NormalButton x;
    public final ImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(y.tvErrorTitle, 4);
        sparseIntArray.put(y.tvErrorSubtitle, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, D);
        NormalButton normalButton = (NormalButton) objArrX[2];
        NormalButton normalButton2 = (NormalButton) objArrX[3];
        ImageView imageView = (ImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        this.w = normalButton;
        this.x = normalButton2;
        this.y = imageView;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.C = -1L;
        normalButton.setTag(null);
        normalButton2.setTag(null);
        imageView.setTag(null);
        ((LinearLayout) objArrX[0]).setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (55 != i2) {
            return false;
        }
        Z((String) obj);
        return true;
    }

    public final void Z(String str) {
        this.B = str;
        synchronized (this) {
            this.C |= 1;
        }
        c(55);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        String str = this.B;
        long j3 = 3 & j2;
        if ((j2 & 2) != 0) {
            NormalButton normalButton = this.w;
            NormalButtonSize normalButtonSize = NormalButtonSize.Medium;
            normalButton.setButtonSize(normalButtonSize);
            this.w.setButtonType(ButtonType.Secondary);
            this.x.setButtonSize(normalButtonSize);
            this.x.setButtonType(ButtonType.Primary);
        }
        if (j3 != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.y, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        C();
    }
}
