package in.swiggy.android.widget.rxcards.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends z {
    public static final SparseIntArray C;
    public TextColor A;
    public long B;
    public final View w;
    public final DlsTextView x;
    public String y;
    public TextStyleV2 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.divider, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, C);
        View view2 = (View) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[1];
        this.w = view2;
        this.x = dlsTextView;
        this.B = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
        if (204 == i2) {
            Z((String) obj);
            return true;
        }
        if (208 == i2) {
            a0((TextColor) obj);
            return true;
        }
        if (209 != i2) {
            return false;
        }
        c0((TextStyleV2) obj);
        return true;
    }

    public final void Z(String str) {
        this.y = str;
        synchronized (this) {
            this.B |= 1;
        }
        c(MlKitException.CODE_SCANNER_TASK_IN_PROGRESS);
        C();
    }

    public final void a0(TextColor textColor) {
        this.A = textColor;
        synchronized (this) {
            this.B |= 2;
        }
        c(208);
        C();
    }

    public final void c0(TextStyleV2 textStyleV2) {
        this.z = textStyleV2;
        synchronized (this) {
            this.B |= 4;
        }
        c(209);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        String str = this.y;
        TextColor textColor = this.A;
        TextStyleV2 textStyleV2 = this.z;
        long j3 = 9 & j2;
        long j4 = 10 & j2;
        if ((j2 & 12) != 0) {
            in.swiggy.android.dodineoutwidgets.di.a.P(this.x, textStyleV2);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.e0(this.x, textColor);
        }
        if (j3 != 0) {
            com.bumptech.glide.d.y0(this.x, str);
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
            this.B = 8L;
        }
        C();
    }
}
