package in.swiggy.android.referral.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public final ImageView B;
    public final DlsTextView C;
    public long D;
    public final DlsIcon w;
    public final View x;
    public final DlsTextView y;
    public final CardView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.referral.e.errorBottomBackground, 1);
        sparseIntArray.put(in.swiggy.android.referral.e.errorBackButton, 2);
        sparseIntArray.put(in.swiggy.android.referral.e.errorImage, 3);
        sparseIntArray.put(in.swiggy.android.referral.e.errorTitle, 4);
        sparseIntArray.put(in.swiggy.android.referral.e.errorDescription, 5);
        sparseIntArray.put(in.swiggy.android.referral.e.errorButtonContainer, 6);
        sparseIntArray.put(in.swiggy.android.referral.e.errorButton, 7);
        sparseIntArray.put(in.swiggy.android.referral.e.halfGuideline, 8);
        sparseIntArray.put(in.swiggy.android.referral.e.titleGuideline, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, null, E);
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        View view2 = (View) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[7];
        CardView cardView = (CardView) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[5];
        ImageView imageView = (ImageView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        this.w = dlsIcon;
        this.x = view2;
        this.y = dlsTextView;
        this.z = cardView;
        this.A = dlsTextView2;
        this.B = imageView;
        this.C = dlsTextView3;
        this.D = -1L;
        ((ConstraintLayout) objArrX[0]).setTag(null);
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
            this.D = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 1L;
        }
        C();
    }
}
