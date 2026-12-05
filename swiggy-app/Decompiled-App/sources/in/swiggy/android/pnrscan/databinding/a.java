package in.swiggy.android.pnrscan.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.pnrscan.y;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final SparseIntArray A;
    public final LinearLayout w;
    public final LinearLayout x;
    public final LinearLayout y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(y.pnrScanTitle, 1);
        sparseIntArray.put(y.pnrScanSubtitle, 2);
        sparseIntArray.put(y.btnCaptureImage, 3);
        sparseIntArray.put(y.btnSelectImage, 4);
        sparseIntArray.put(y.btnUploadPdf, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, null, A);
        LinearLayout linearLayout = (LinearLayout) objArrX[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[4];
        LinearLayout linearLayout3 = (LinearLayout) objArrX[5];
        this.w = linearLayout;
        this.x = linearLayout2;
        this.y = linearLayout3;
        this.z = -1L;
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
            this.z = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 1L;
        }
        C();
    }
}
