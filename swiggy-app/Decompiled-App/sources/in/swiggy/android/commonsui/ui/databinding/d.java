package in.swiggy.android.commonsui.ui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.z;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends c {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_parent_view, 1);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_image, 2);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_title, 3);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_text, 4);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.snackbar_action, 5);
        sparseIntArray.put(in.swiggy.android.commonsui.ui.j.offset_view, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        View view2 = (View) objArrX[6];
        CardView cardView = (CardView) objArrX[0];
        super(gVar, view, view2, cardView, (ImageView) objArrX[2], (LinearLayout) objArrX[1], (DlsTextView) objArrX[4], (DlsTextView) objArrX[3]);
        this.C = -1L;
        this.x.setTag(null);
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
            this.C = 0L;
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
            this.C = 1L;
        }
        C();
    }
}
