package in.swiggy.dls.componentkit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final ImageView w;
    public final ImageView x;
    public final View y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.componentkit.g.rx_image, 1);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.rx_image_reversed, 2);
        sparseIntArray.put(in.swiggy.dls.componentkit.g.rx_image_reversed_blur, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, null, A);
        ImageView imageView = (ImageView) objArrX[1];
        ImageView imageView2 = (ImageView) objArrX[2];
        View view2 = (View) objArrX[3];
        this.w = imageView;
        this.x = imageView2;
        this.y = view2;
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
