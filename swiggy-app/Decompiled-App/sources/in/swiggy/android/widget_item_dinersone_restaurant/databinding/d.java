package in.swiggy.android.widget_item_dinersone_restaurant.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget_item_dinersone_restaurant.w;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public final DlsTextView B;
    public long C;
    public final View w;
    public final DlsTextView x;
    public final CardContainer y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(w.root_container, 1);
        sparseIntArray.put(w.rx_image, 2);
        sparseIntArray.put(w.list_item_restaurant_gradient, 3);
        sparseIntArray.put(w.offer_title, 4);
        sparseIntArray.put(w.rx_title, 5);
        sparseIntArray.put(w.rx_locality, 6);
        sparseIntArray.put(w.arrow_icon, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, null, D);
        View view2 = (View) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        CardContainer cardContainer = (CardContainer) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[6];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[5];
        this.w = view2;
        this.x = dlsTextView;
        this.y = cardContainer;
        this.z = appCompatImageView;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.C = -1L;
        constraintLayout.setTag(null);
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
