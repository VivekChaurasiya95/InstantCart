package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends androidx.databinding.z {
    public static final SparseIntArray A;
    public final DlsTextView w;
    public final ConstraintLayout x;
    public final ImageView y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.chat_contanier, 1);
        sparseIntArray.put(in.swiggy.android.commonapp.h.circle_border, 2);
        sparseIntArray.put(in.swiggy.android.commonapp.h.delivery_boy_layout, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.delivery_boy_img, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.badge_count_container, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.info_icon_bsag, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.info_icon_bg, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.badge_count, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, A);
        DlsTextView dlsTextView = (DlsTextView) objArrX[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[5];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[4];
        this.w = dlsTextView;
        this.x = constraintLayout;
        this.y = imageView;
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
