package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import in.swiggy.android.commonsui.view.SwiggyFontTextView;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends o0 {
    public static final SparseIntArray C;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.dialog_container, 1);
        sparseIntArray.put(in.swiggy.android.dash.h.dialog_header_image, 2);
        sparseIntArray.put(in.swiggy.android.dash.h.description, 3);
        sparseIntArray.put(in.swiggy.android.dash.h.button_neutral, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, C);
        SwiggyFontTextView swiggyFontTextView = (SwiggyFontTextView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        super(gVar, view, swiggyFontTextView, dlsTextView, (ImageView) objArrX[2], (FrameLayout) objArrX[0]);
        this.B = -1L;
        this.z.setTag(null);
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
