package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class e2 extends d2 {
    public static final SparseIntArray E;
    public long D;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.bg, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.start_icon, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.info, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.close, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.api_close, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.shimmer_view_container, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e2(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, E);
        super(gVar, view, (AppCompatImageView) objArrX[5], (ImageCard) objArrX[1], (DlsIcon) objArrX[4], (DlsTextView) objArrX[3], (ShimmerFrameLayout) objArrX[6], (AppCompatImageView) objArrX[2]);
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
