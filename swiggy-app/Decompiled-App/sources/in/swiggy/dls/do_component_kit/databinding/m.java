package in.swiggy.dls.do_component_kit.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final AppCompatImageView A;
    public final CardContainer B;
    public final View C;
    public long D;
    public final LinearLayout w;
    public final DlsTextView x;
    public final DlsTextView y;
    public final LinearLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_icon_layout, 1);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_icon, 2);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.header_text, 3);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.offer_container, 4);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.separator, 5);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.footer_container, 6);
        sparseIntArray.put(in.swiggy.dls.do_component_kit.f.footer_text, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(androidx.databinding.g gVar, View[] viewArr) {
        Object[] objArrY = androidx.databinding.z.y(gVar, viewArr, 8, null, E);
        View view = viewArr[0];
        LinearLayout linearLayout = (LinearLayout) objArrY[6];
        DlsTextView dlsTextView = (DlsTextView) objArrY[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrY[3];
        LinearLayout linearLayout2 = (LinearLayout) objArrY[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrY[2];
        CardContainer cardContainer = (CardContainer) objArrY[0];
        View view2 = (View) objArrY[5];
        super(0, view, gVar);
        this.w = linearLayout;
        this.x = dlsTextView;
        this.y = dlsTextView2;
        this.z = linearLayout2;
        this.A = appCompatImageView;
        this.B = cardContainer;
        this.C = view2;
        this.D = -1L;
        cardContainer.setTag(null);
        L(viewArr);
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
