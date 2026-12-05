package in.swiggy.android.referral.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.z;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends z {
    public static final SparseIntArray A;
    public final FrameLayout w;
    public final ImageView x;
    public final LinearLayout y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.referral.e.riveLoader, 1);
        sparseIntArray.put(in.swiggy.android.referral.e.riveFallbackImage, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 3, null, A);
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        this.w = frameLayout;
        this.x = imageView;
        this.y = linearLayout;
        this.z = -1L;
        frameLayout.setTag(null);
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
