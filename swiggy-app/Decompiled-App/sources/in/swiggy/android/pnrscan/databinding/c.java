package in.swiggy.android.pnrscan.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.pnrscan.y;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public static final SparseIntArray z;
    public final ImageView w;
    public final DLSLottieAnimationView x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(y.btnLoaderBack, 1);
        sparseIntArray.put(y.loaderLottie, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, z);
        ImageView imageView = (ImageView) objArrX[1];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = imageView;
        this.x = dLSLottieAnimationView;
        this.y = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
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
            this.y = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 1L;
        }
        C();
    }
}
