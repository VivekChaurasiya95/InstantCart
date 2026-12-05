package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class l1 extends androidx.databinding.z {
    public static final SparseIntArray y;
    public final ImageView w;
    public long x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        y = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.bubble_close_title, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.close_bubble, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, y);
        ImageView imageView = (ImageView) objArrX[2];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        this.w = imageView;
        this.x = -1L;
        relativeLayout.setTag(null);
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
            this.x = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.x != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.x = 1L;
        }
        C();
    }
}
