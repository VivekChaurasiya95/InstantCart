package in.swiggy.android.referral.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends z {
    public static final SparseIntArray C;
    public final LinearLayout A;
    public long B;
    public final DlsIcon w;
    public final DlsIcon x;
    public final View y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.referral.e.topBarContainer, 1);
        sparseIntArray.put(in.swiggy.android.referral.e.backButton, 2);
        sparseIntArray.put(in.swiggy.android.referral.e.titleText, 3);
        sparseIntArray.put(in.swiggy.android.referral.e.infoButton, 4);
        sparseIntArray.put(in.swiggy.android.referral.e.stickyDivider, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, C);
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        DlsIcon dlsIcon2 = (DlsIcon) objArrX[4];
        View view2 = (View) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = dlsIcon;
        this.x = dlsIcon2;
        this.y = view2;
        this.z = dlsTextView;
        this.A = linearLayout;
        this.B = -1L;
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
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        synchronized (this) {
            this.B = 0L;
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
            this.B = 1L;
        }
        C();
    }
}
