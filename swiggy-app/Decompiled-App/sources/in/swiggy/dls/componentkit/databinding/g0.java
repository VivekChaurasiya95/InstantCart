package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 extends androidx.databinding.z {
    public static final SparseIntArray C;
    public final DlsTextView A;
    public long B;
    public final AppCompatImageView w;
    public final LinearLayout x;
    public final LinearLayout y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.offer_image, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.offer_text_linear_layout, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.text, 3);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.sub_text, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = linearLayout;
        this.y = linearLayout2;
        this.z = dlsTextView;
        this.A = dlsTextView2;
        this.B = -1L;
        linearLayout2.setTag(null);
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
