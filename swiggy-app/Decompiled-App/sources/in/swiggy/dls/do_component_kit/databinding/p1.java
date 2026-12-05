package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class p1 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final CardContainer w;
    public final LinearLayout x;
    public final AppCompatImageView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.card_container, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.purchase_tnc_textView, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.purchase_tnc_image, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.containerLayout, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        CardContainer cardContainer = (CardContainer) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = cardContainer;
        this.x = linearLayout;
        this.y = appCompatImageView;
        this.z = dlsTextView;
        this.A = -1L;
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
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 1L;
        }
        C();
    }
}
